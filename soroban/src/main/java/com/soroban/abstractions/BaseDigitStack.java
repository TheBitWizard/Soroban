package com.soroban.abstractions;

public interface BaseDigitStack {

    // This interface represents a stack of pieces in a soroban digit, which can be either the upper stack or the lower stack.

    // Auxiliary constants to help build the soroban structure
    final int MAX_PIECES_UPPER = 1; // A soroban has only one piece in the upper stack, which has a value of 5 when counted.
    final int MAX_PIECES_LOWER = 4; // A soroban has four pieces in the lower stack, which have a value of 1 each when counted.

    int getSumOfPieces();   // Sums the values of the pieces in the counting end and returns the total value of the stack. The value is afterwards summed to the value of the upper stack when calculating the total value of the digit.

    void stackUp();         // Moves a piece from the discounting end to the counting end, if possible, incrementing the value of the digit when counted by the method getSumOfPieces(). If the discounting end is empty, this method should do nothing.

    void stackDown();       // Moves a piece from the counting end to the discounting end, if possible, decrementing the value of the digit when counted by the method getSumOfPieces(). If the counting end is empty, this method should do nothing.
}
