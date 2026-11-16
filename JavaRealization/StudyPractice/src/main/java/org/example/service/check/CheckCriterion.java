package org.example.service.check;

import java.util.List;

public interface CheckCriterion {

    String getName();

    boolean check(List<FileInfo> files);
}
