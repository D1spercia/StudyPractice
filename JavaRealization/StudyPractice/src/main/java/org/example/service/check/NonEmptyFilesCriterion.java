package org.example.service.check;

import java.util.List;

public class NonEmptyFilesCriterion extends BaseCheckCriterion {

    public NonEmptyFilesCriterion() {
        super("Отсутствие пустых файлов");
    }

    @Override
    public boolean check(List<FileInfo> files) {
        for (FileInfo file : files) {
            if (file.getSize() == 0) {
                return false;
            }
        }

        return true;
    }
}
