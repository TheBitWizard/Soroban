package com.soroban;

import com.soroban.impl.Soroban;
import com.soroban.standards.StandardStack;
import com.soroban.standards.StandardDigit;

public class Main {

    private class StdDigit extends StandardDigit {
        // This class is just a placeholder to allow us to reference the constants in StandardDigit without having to import it.
    }

    private class StdStack extends StandardStack {
        // This class is just a placeholder to allow us to reference the constants in StandardStack without having to import it.
    }

    public static void main(String[] args) {

        Soroban soroban = new Soroban(3);

        // Test adding what we know to be equal to 765 in the soroban, and then getting the value of the soroban.
        soroban.pushPiece(StdDigit.UNIT, StdStack.UPPER_CODE);    // Plus five

        soroban.pushPiece(StdDigit.TEN, StdStack.LOWER_CODE);    // Plus ten
        soroban.pushPiece(StdDigit.TEN, StdStack.UPPER_CODE);    // Plus fifty

        soroban.pushPiece(StdDigit.HUNDRED, StdStack.LOWER_CODE);    // Plus one hundred
        soroban.pushPiece(StdDigit.HUNDRED, StdStack.LOWER_CODE);    // Plus one hundred
        soroban.pushPiece(StdDigit.HUNDRED, StdStack.UPPER_CODE);    // Plus five hundred

        System.out.println(soroban.getValue());
    }
}