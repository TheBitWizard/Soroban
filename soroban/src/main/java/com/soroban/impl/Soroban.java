package com.soroban.impl;

import com.soroban.abstractions.BaseSoroban;
import com.soroban.abstractions.BaseDigit;
import java.util.ArrayList;
import java.util.List;

public class Soroban implements BaseSoroban {

    private List<BaseDigit> digits = new ArrayList<BaseDigit>();

    public Soroban(int total_digits) {

        if (total_digits > 9) {
            throw new UnsupportedOperationException("This version of Soroban can only have up to 9 digits.");
        }

        for(int i = 0; i < total_digits; i++) {

            int digit_multiplier = (int) Math.pow(10, i);

            digits.add( new Digit(digit_multiplier) );
        }
    }

    @Override
    public void pushPiece(int digit_index, int stack_code) {

        BaseDigit digit = digits.remove(digit_index);
        digit.pushToStack(stack_code);
        digits.add(digit_index, digit);
    }

    @Override
    public void pullPiece(int digit_index, int stack_code) {

        BaseDigit digit = digits.remove(digit_index);
        digit.pullToStack(stack_code);
        digits.add(digit_index, digit);
    }

    @Override
    public int getValue() {
        int value = 0;

        for (BaseDigit digit : digits) {
            value += digit.getSum();
        }

        return value;
    }
}
