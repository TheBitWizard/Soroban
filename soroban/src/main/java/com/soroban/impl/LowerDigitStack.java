package com.soroban.impl;

import java.util.ArrayDeque;
import java.util.Deque;

import com.soroban.abstractions.BaseDigitStack;
import com.soroban.abstractions.BasePiece;
import com.soroban.standards.StandardStack;
import com.soroban.standards.StandardPiece;

public class LowerDigitStack implements BaseDigitStack {

    // This class represents the lower stack of a soroban digit. The stack has two ends: the counting end, where pieces are counted towards the total value of the digit, and the discounting end, where pieces are not counted towards the total value of the digit. The methods in this interface allow for moving pieces between these two ends and calculating the total value of the pieces in the counting end.

    Deque<BasePiece> counting_end = new ArrayDeque<BasePiece>(); // All pieces placed here will be accounted when the method getSumOfPieces() is called.
    Deque<BasePiece> discounting_end = new ArrayDeque<BasePiece>(); // All pieces placed here will not be accounted when the method getSumOfPieces() is called.
    
    public LowerDigitStack() {
        for (int i = 0; i < StandardStack.MAX_PIECES_LOWER; i++) {
            discounting_end.push(new Piece("lower")); // Create a new UnitPiece with the state set to false, indicating it's from the lower stack
        }
    }

    @Override
    public int getSumOfPieces() {
        return counting_end.size() * StandardPiece.VALUE_LOWER_STACK;
    }

    // The methods overriden below are inverse of the methods in the upper stack class, since the initial position of pieces (discounting end) in lower stack is downwards instead of upwards as in the upper stack.

    // The stackUp method for the lower stack should move a piece from the discounting end to the counting end, if possible, incrementing the value of the digit when counted by the method getSumOfPieces(). If the discounting end is empty, this method should do nothing.
    @Override
    public void stackUp() {
        if (!discounting_end.isEmpty()) {
            counting_end.push(discounting_end.pop());
        }
        else {
            throw new IndexOutOfBoundsException("No more pieces to stack up in the lower stack.");
        }
    }

    // The stackDown method for the lower stack should move a piece from the counting end to the discounting end, if possible, decrementing the value of the digit when counted by the method getSumOfPieces(). If the counting end is empty, this method should do nothing.
    @Override
    public void stackDown() {
        if (!counting_end.isEmpty()) {
            discounting_end.push(counting_end.pop());
        }
        else {
            throw new IndexOutOfBoundsException("No more pieces to stack down in the lower stack.");
        }
    }

}
