package org.example.service;

import org.example.interfaces.DatabaseRepository;
import org.example.model.*;
import org.example.service.check.*;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AssetCheckService {

    private final DatabaseRepository repository;

    private final List<CheckCriterion> criteria = new ArrayList<>();

    public AssetCheckService(DatabaseRepository repository) {
        this.repository = repository;

        criteria.add(new ModelFileCriterion());
        criteria.add(new TextureFileCriterion());
        criteria.add(new DocumentationCriterion());
        criteria.add(new NonEmptyFilesCriterion());
        criteria.add(new AllowedExtensionCriterion());
    }

    public String checkAsset(int orderId, String assetName,
                             Path folder) throws IOException {
        if (assetName == null || assetName.isBlank()) {
            throw new IllegalArgumentException("Название актива не может быть пустым");
        }

        if (!Files.isDirectory(folder)) {
            throw new IllegalArgumentException("Указанная папка не существует.");
        }

        Database db = repository.load();

        boolean orderExists = false;

        for (Order order : db.getOrders()) {
            if (order.getOrderId() == orderId) {
                orderExists = true;
            }
        }

        if (!orderExists) {
            throw new IllegalArgumentException("Заказ не найден");
        }

        List<FileInfo> foundFiles = new ArrayList<>();

        try (var paths = Files.list(folder)) {
            for (Path path : paths.toList()) {
                if (Files.isRegularFile(path)) {
                    String name = path.getFileName().toString();
                    int dot = name.lastIndexOf('.');
                    String extension = dot >= 0 ? name.substring(dot).toLowerCase() : "";

                    foundFiles.add(new FileInfo(
                            name,
                            extension,
                            Files.size(path)
                    ));
                }
            }
        }

        int assetId = 0;

        for (ThreeDAsset asset : db.getAssets()) {
            if (asset.getOrderId() == orderId
                    && asset.getAssetName().equals(assetName)
                    && asset.getDirectoryPath().equals(folder.toString())) {
                assetId = asset.getAssetId();
            }
        }

        if (assetId == 0) {
            assetId = 1;

            for (ThreeDAsset asset : db.getAssets()) {
                if (asset.getAssetId() >= assetId) {
                    assetId = asset.getAssetId() + 1;
                }
            }

            db.getAssets().add(new ThreeDAsset(
                    assetId,
                    orderId,
                    assetName,
                    folder.toString()
            ));
        }

        int checkId = 1;

        for (CheckRecord check : db.getChecks()) {
            if (check.getCheckId() >= checkId) {
                checkId = check.getCheckId() + 1;
            }
        }

        boolean allPassed = true;

        int nextResultId = db.getCheckResults().size() + 1;

        List<Boolean> results = new ArrayList<>();

        for (CheckCriterion criterion : criteria) {
            boolean passed = criterion.check(foundFiles);

            results.add(passed);

            if (!passed) {
                allPassed = false;
            }

            Criterion savedCriterion = null;

            for (Criterion item : db.getCriteria()) {
                if (item.getCriterionName().equals(criterion.getName())) {
                    savedCriterion = item;
                    break;
                }
            }

            if (savedCriterion == null) {
                int criterionId = 1;
                for (Criterion item : db.getCriteria()) {
                    if (item.getCriterionId() >= criterionId) {
                        criterionId = item.getCriterionId() + 1;
                    }
                }

                savedCriterion = new Criterion(
                        criterionId,
                        criterion.getName(),
                        criterion.getName()
                );

                db.getCriteria().add(savedCriterion);
            }

            db.getCheckResults().add(new CheckResult(
                    nextResultId++,
                    checkId,
                    savedCriterion.getCriterionId(),
                    passed,
                    passed ? "Критерий выполнен" : "Критерий не выполнен"
            ));
        }

        String status = allPassed ? "Успешно" : "Не пройдена";

        db.getChecks().add(new CheckRecord(
                checkId,
                assetId,
                LocalDateTime.now().withNano(0).toString(),
                status
        ));

        int fileId = 1;

        for (StoredFile file : db.getFiles()) {
            fileId++;
        }

        for (FileInfo file : foundFiles) {
            db.getFiles().add(new StoredFile(
                    fileId++,
                    checkId,
                    file.getName(),
                    file.getExtension(),
                    file.getSize()
            ));
        }

        repository.save(db);

        System.out.println("Результаты проверки: ");

        for (int i = 0; i < criteria.size(); i++) {
            System.out.println(
                    criteria.get(i).getName() + ": "
                    + (results.get(i) ? "выполнено" : "не выполнено")
            );
        }

        return status;
    }


}
