package org.example.service.check;

public abstract class BaseCheckCriterion implements CheckCriterion {

    private final String name;

    protected BaseCheckCriterion(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
