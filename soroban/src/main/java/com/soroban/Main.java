package com.soroban;

import com.soroban.impl.Soroban;

public class Main {
    public static void main(String[] args) {

        Soroban soroban = new Soroban();

        // Test adding what we know to be equal to 17 in the soroban, and then getting the value of the soroban.
        soroban.addUnitDigit("lower");    // Plus one
        soroban.addUnitDigit("lower");    // Plus one
        soroban.addUnitDigit("lower");    // Plus one
        soroban.addUnitDigit("lower");    // Plus one
        soroban.addUnitDigit("upper");    // Plus five

        soroban.addTenDigit("lower");    // Plus ten
        soroban.addTenDigit("lower");    // Plus ten
        soroban.addTenDigit("lower");    // Plus ten
        soroban.addTenDigit("upper");    // Plus fifty

        soroban.addHundredDigit("lower");    // Plus one hundred
        
        System.out.println(soroban.getValue());
    }
}