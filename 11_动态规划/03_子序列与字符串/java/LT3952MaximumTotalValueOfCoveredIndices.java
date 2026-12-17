package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 3952 · 下标覆盖处的最大总和 / Maximum Total Value of Covered Indices · Medium
 * 配套笔记  ../LT_3952_动态规划_下标覆盖处的最大总和.md
 * 手算样例 1（参数列表 → 参考结果）  [[9,2,6,1],"0101"] → 15
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1727
 * https://leetcode.cn/problems/maximum-total-value-of-covered-indices/
 * 连续段贪心
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
 */
public class LT3952MaximumTotalValueOfCoveredIndices {
    public long maxTotal(int[] nums,String s) {
        return new Method1.Solution().maxTotal(nums, s);
    }

    /**
     * 解法 1 · 连续段贪心
     * 每一段连续的 1 连同左邻下标共同竞争位置。最优解仅损失其中最小值；首段没有左邻时用 0 表示空位。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
     */
    public static class Method1 {
        public static class Solution {
            public long maxTotal(int[] nums,String s){
                long ans=0;for(int i=0;i<nums.length;){
                    if(s.charAt(i)=='0'){i++;continue;}
                    int min=i>0?nums[i-1]:0;long sum=min;
                    while(i<nums.length && s.charAt(i)=='1'){sum+=nums[i];min=Math.min(min,nums[i++]);}
                    // 本轮对 ans 的贡献是 sum-min。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans+=sum-min;
                }return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3952, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3952,\"name\":\"maxTotal\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9,2,6,1],\"0101\"],\"expected\":15},{\"inputs\":[[5,1,4],\"001\"],\"expected\":4},{\"inputs\":[[9,3,5],\"011\"],\"expected\":14}]}";
}
