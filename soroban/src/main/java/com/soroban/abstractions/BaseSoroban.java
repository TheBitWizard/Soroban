package com.soroban.abstractions;

public interface BaseSoroban {
    public void pushPiece(int digit_index, int stack_code);
    public void pullPiece(int digit_index, int stack_code);
    public int getValue();
}
