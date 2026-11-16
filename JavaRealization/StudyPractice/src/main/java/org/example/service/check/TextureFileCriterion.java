package org.example.service.check;

import java.util.List;

public class TextureFileCriterion extends BaseCheckCriterion {

    public TextureFileCriterion() {
        super("Наличие текстур");
    }

    @Override
    public boolean check(List<FileInfo> files) {
        for (FileInfo file : files) {
            if (file.getExtension().equals(".png")
                    || file.getExtension().equals(".jpg")
                    || file.getExtension().equals(".tga")) {
                return true;
            }
        }

        return false;
    }
}
