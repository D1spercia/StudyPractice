package org.example.service.check;

import java.util.List;

public class DocumentationCriterion extends BaseCheckCriterion {

    public DocumentationCriterion() {
        super("Наличие документации");
    }

    @Override
    public boolean check(List<FileInfo> files) {
        for (FileInfo file : files) {
            if (file.getExtension().equals(".txt")
                    || file.getExtension().equals(".pdf")) {
                return true;
            }
        }

        return false;
    }
}
