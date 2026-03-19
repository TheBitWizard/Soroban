package com.soroban.impl;

import com.soroban.abstractions.BasePiece;

public class Piece implements BasePiece {

    private boolean isFromUpperStack;

    public Piece(String stack_type) {

        if (stack_type.equals("upper")) {
            this.isFromUpperStack = true;

        } else if (stack_type.equals("lower")) {
            this.isFromUpperStack = false;

        } else {
            throw new IllegalArgumentException("Invalid stack type. Use \"upper\" or \"lower\".");
        }
    }

    @Override
    public int getValue() {

        if (isFromUpperStack) {

            return VALUE_UPPER_STACK;
        } else {
            
            return VALUE_LOWER_STACK;
        }
    }
}
