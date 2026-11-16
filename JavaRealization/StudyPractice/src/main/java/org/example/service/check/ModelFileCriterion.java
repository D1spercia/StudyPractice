package org.example.service.check;

import java.util.List;

public class ModelFileCriterion extends BaseCheckCriterion {

    public ModelFileCriterion() {
        super("Наличие 3D-модели");
    }

    @Override
    public boolean check(List<FileInfo> files) {
        for (FileInfo file : files) {
            if (file.getExtension().equals(".fbx")
                || file.getExtension().equals(".obj")
                || file.getExtension().equals(".blend")) {
                return true;
            }
        }

        return false;
    }
}
