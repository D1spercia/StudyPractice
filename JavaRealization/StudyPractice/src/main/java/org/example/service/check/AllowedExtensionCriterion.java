package org.example.service.check;

import java.util.List;
import java.util.Set;

public class AllowedExtensionCriterion extends BaseCheckCriterion {

    private final Set<String> allowed = Set.of(
            ".fbx",
            ".obj",
            ".blend",
            ".png",
            ".jpg",
            ".tga",
            ".txt",
            ".pdf"
    );

    public AllowedExtensionCriterion() {
        super("Допустимые расширения файлов");
    }

    @Override
    public boolean check(List<FileInfo> files) {
        for (FileInfo file : files) {
            if (!allowed.contains(file.getExtension())) {
                return false;
            }
        }

        return true;
    }

}
