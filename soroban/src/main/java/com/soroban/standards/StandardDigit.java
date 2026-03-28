package com.soroban.standards;

public abstract class StandardDigit {

    // These are the multipliers for each digit in the soroban, which correspond to the indices of the digits.
    public static final int UNIT_MULTIPLIER = 1;
    public static final int TEN_MULTIPLIER = 10;
    public static final int HUNDRED_MULTIPLIER = 100;
    public static final int THOUSAND_MULTIPLIER = 1000;
    public static final int TEN_THOUSAND_MULTIPLIER = 10000;
    public static final int HUNDRED_THOUSAND_MULTIPLIER = 100000;
    public static final int MILLION_MULTIPLIER = 1000000;
    public static final int TEN_MILLION_MULTIPLIER = 10000000;
    public static final int HUNDRED_MILLION_MULTIPLIER = 100000000;
    public static final int BILLION_MULTIPLIER = 1000000000;

    // These are the indices of the digits in the soroban, which correspond to the multipliers above.
    public static final int UNIT = 0;
    public static final int TEN = 1;
    public static final int HUNDRED = 2;
    public static final int THOUSAND = 3;
    public static final int TEN_THOUSAND = 4;
    public static final int HUNDRED_THOUSAND = 5;
    public static final int MILLION = 6;
    public static final int TEN_MILLION = 7;
    public static final int HUNDRED_MILLION = 8;
    public static final int BILLION = 9;
}
