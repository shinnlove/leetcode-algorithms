package com.shinnlove.springall.algorithm.leetcode.matrix_16.simulation;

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
 * LeetCode 1672 · 最富有客户的资产总量 / Richest Customer Wealth · Easy
 * 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #531
 * https://leetcode.cn/problems/richest-customer-wealth/
 * 求和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1672.Richest%20Customer%20Wealth/README.md
 */
public class LT1672RichestCustomerWealth {
    public int maximumWealth(int[][] accounts) {
        return new Method1.Solution().maximumWealth(accounts);
    }

    /**
     * 解法 1 · 求和
     * 财富是一行之和，矩阵不超过 $50× 50$，对每行求和再取最大。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为网格的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1672.Richest%20Customer%20Wealth/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumWealth(int[][] accounts) {
                int ans = 0;
                for (var e : accounts) {
                    // int s = Arrays.stream(e).sum();
                    int s = 0;
                    for (int v : e) {
                        s += v;
                    }
                    ans = Math.max(ans, s);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1672, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1672,\"name\":\"maximumWealth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[3,2,1]]],\"expected\":6},{\"inputs\":[[[1,5],[7,3],[3,5]]],\"expected\":10},{\"inputs\":[[[2,8,7],[7,1,3],[1,9,5]]],\"expected\":17}]}";
}
