package com.soroban.standards;

public abstract class StandardStack {
    public static final int MAX_PIECES_UPPER = 1; // The upper stack of a soroban digit can only have one piece, which represents the value of 5 when counted in the method getSumOfPieces() of the class UpperDigitStack.

    public static final int MAX_PIECES_LOWER = 4; // The lower stack of a soroban digit can have up to four pieces, each representing the value of 1 when counted in the method getSumOfPieces() of the class LowerDigitStack.
}
