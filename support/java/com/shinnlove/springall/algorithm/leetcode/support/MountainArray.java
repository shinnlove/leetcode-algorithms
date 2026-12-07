package com.shinnlove.springall.algorithm.leetcode.support;
public class MountainArray {private final int[] data;public int calls;public MountainArray(int[] a){data=a.clone();}public int get(int i){if(++calls>100)throw new AssertionError("MountainArray exceeded 100 calls");return data[i];}public int length(){return data.length;}}
