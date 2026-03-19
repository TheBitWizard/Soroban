package com.soroban.impl;

import com.soroban.abstractions.BaseDigit;
import com.soroban.abstractions.BaseDigitStack;
import com.soroban.standards.StandardDigit;

public class HundredDigit implements BaseDigit {
    
    // As in any natural repesentation of numbers, each digit of the soroban represents a decimal shift that composes the total value of a number expressed in the soroban.
    private final int DIGIT_MULTIPLIER = StandardDigit.HUNDRED_MULTIPLIER;

    private BaseDigitStack upper_stack;
    private BaseDigitStack lower_stack;

    public HundredDigit() {
        this.upper_stack = new UpperDigitStack();
        this.lower_stack = new LowerDigitStack();
    }

    @Override
    public int getMultiplier() {
        return DIGIT_MULTIPLIER;
    }

    @Override
    public int getSum() {
        return ( upper_stack.getSumOfPieces() + lower_stack.getSumOfPieces() ) * getMultiplier();
    }

    @Override
    public void addToUpperStack() {
        upper_stack.stackDown();
    }

    @Override
    public void addToLowerStack() {
        lower_stack.stackUp();
    }
}