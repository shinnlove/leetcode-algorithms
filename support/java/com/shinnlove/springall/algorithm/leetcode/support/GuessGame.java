package com.shinnlove.springall.algorithm.leetcode.support;

public class GuessGame {
    public static int secret = 1;
    protected int guess(int num) { return Integer.compare(secret,num); }
}
