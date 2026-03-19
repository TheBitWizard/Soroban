package com.soroban.impl;

import com.soroban.abstractions.BaseSoroban;

public class Soroban implements BaseSoroban {

    private UnitDigit unit_digit;
    private TenDigit ten_digit;
    private HundredDigit hundred_digit;

    public Soroban() {
        this.unit_digit = new UnitDigit();
        this.ten_digit = new TenDigit();
        this.hundred_digit = new HundredDigit();
    }

    @Override
    public void addUnitDigit(String stack_type) {
        if (stack_type.equals("upper")) {

            unit_digit.addToUpperStack();

        } else if (stack_type.equals("lower")) {

            unit_digit.addToLowerStack();
        }
    }

    @Override
    public void addTenDigit(String stack_type) {
        if (stack_type.equals("upper")) {

            ten_digit.addToUpperStack();

        } else if (stack_type.equals("lower")) {

            ten_digit.addToLowerStack();
        }
    }

    @Override
    public void addHundredDigit(String stack_type) {
        if (stack_type.equals("upper")) {

            hundred_digit.addToUpperStack();

        } else if (stack_type.equals("lower")) {

            hundred_digit.addToLowerStack();
        }
    }

    @Override
    public int getValue() {
        return unit_digit.getSum() + ten_digit.getSum() + hundred_digit.getSum();
    }
}
