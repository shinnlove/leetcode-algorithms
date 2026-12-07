package com.shinnlove.springall.algorithm.leetcode.support;
public class Reader4 {public static String source=""; public static int cursor; public int read4(char[] dst){int count=0;while(count<4&&cursor<source.length())dst[count++]=source.charAt(cursor++);return count;}}
