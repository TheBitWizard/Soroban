package com.soroban.impl;

import com.soroban.abstractions.BaseDigit;
import com.soroban.abstractions.BaseDigitStack;
import com.soroban.standards.StandardStack;

public class Digit implements BaseDigit {
    
    private int digit_multiplier;       // Represents the multiplier of the digit, which is determined by its position in the soroban. For example, the tens digit has the index 1, as the hundreds digit has the index 2, and so on til  the 13st digit.

    private BaseDigitStack upper_stack; // Represents the stack of fives in the digit, and can only have one piece within.

    private BaseDigitStack lower_stack; // Represents the stack of ones in the digit, and can have up to four pieces within.

    public Digit(int digit_multiplier) {

        this.digit_multiplier = digit_multiplier;
        this.upper_stack = new UpperDigitStack();
        this.lower_stack = new LowerDigitStack();
    }

    public int getMultiplier() {
        return digit_multiplier;
    }

    @Override
    public int getSum() {
        return ( upper_stack.getSumOfPieces() + lower_stack.getSumOfPieces() ) * getMultiplier();
    }

    @Override
    public void pushToStack(int stack_code) {

        if (stack_code == StandardStack.UPPER_CODE) { upper_stack.stackDown(); }
        if (stack_code == StandardStack.LOWER_CODE) { lower_stack.stackUp(); }
    }

    @Override
    public void pullToStack(int stack_code) {
        
        if (stack_code == StandardStack.UPPER_CODE) { upper_stack.stackUp(); }
        if (stack_code == StandardStack.LOWER_CODE) { lower_stack.stackDown(); }
    }
}