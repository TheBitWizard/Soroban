package com.soroban.abstractions;

public interface BaseSoroban {
    public void addUnitDigit(String stack_type);
    public void addTenDigit(String stack_type);
    public void addHundredDigit(String stack_type);
    public int getValue();
}
