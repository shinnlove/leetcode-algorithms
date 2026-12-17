package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3752 · 字典序最小和为目标值且绝对值是排列的数组 / Lexicographically Smallest Negated Permutation that Sums to Target · Medium
 * 配套笔记  ../LT_3752_双指针_字典序最小和为目标值且绝对值是排列的数组.md
 * 手算样例 1（参数列表 → 参考结果）  [3,0] → [-3,1,2]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1419
 * https://leetcode.cn/problems/lexicographically-smallest-negated-permutation-that-sums-to-target/
 * 从大到小确定负号
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-negated-permutation-that-sums-to-target.cpp
 */
public class LT3752LexicographicallySmallestNegatedPermutationThatSumsToTarget {
    public int[] lexSmallestNegatedPerm(int n,long target) {
        return new Method1.Solution().lexSmallestNegatedPerm(n, target);
    }

    /**
     * 解法 1 · 从大到小确定负号
     * 全取正数的和为 S。取负的数总和必须是 (S−target)/2。从 n 到 1 优先取能放入剩余和的最大数，最后按符号顺序输出。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-negated-permutation-that-sums-to-target.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int[] lexSmallestNegatedPerm(int n,long target){
                long total=(long)n*(n+1)/2,delta=total-target;
                if(Math.abs(target)>total || (delta&1L)!=0) return new int[0];
                long need=delta/2; int[] result=new int[n];int lo=0,hi=n-1;
                for(int x=n;x>0;x--){
                    if(x<=need){result[lo++]=-x; need-=x;}else result[hi--]=x;
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3752, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3752,\"name\":\"lexSmallestNegatedPerm\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,0],\"expected\":[-3,1,2]},{\"inputs\":[1,10000000000],\"expected\":[]}]}";
}
