package com.shinnlove.springall.algorithm.leetcode.support;

public class VersionControl {
    public static int firstBadVersion = 1;
    protected boolean isBadVersion(int version) { return version >= firstBadVersion; }
}
