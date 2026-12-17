package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 3927 · 可整除替换后的数组最小元素和 / Minimize Array Sum Using Divisible Replacements · Medium
 * 配套笔记  ../LT_3927_贪心_可整除替换后的数组最小元素和.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,2]] → 7
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1632
 * https://leetcode.cn/problems/minimize-array-sum-using-divisible-replacements/
 * 按倍数筛最小可替代值
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-array-sum-using-divisible-replacements.cpp
 */
public class LT3927MinimizeArraySumUsingDivisibleReplacements {
    public long minArraySum(int[] nums) {
        return new Method1.Solution().minArraySum(nums);
    }

    /**
     * 解法 1 · 按倍数筛最小可替代值
     * 从小到大处理实际出现的除数。一个值第一次被覆盖时即得到最小的可用因子。累加时使用 long。
     * 时间 O(n + rlogr), r = max(nums)，空间 O(r)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-array-sum-using-divisible-replacements.cpp
     */
    public static class Method1 {
        public static class Solution {
            public long minArraySum(int[] nums){
                int max=Arrays.stream(nums).max().getAsInt();boolean[] exists=new boolean[max+1];int[] cheapest=new int[max+1];
                for(int v:nums) exists[v]=true;
                for(int d=1;d<=max;d++) if(exists[d] && cheapest[d]==0){
                    for(int v=d;v<=max;v+=d) if(cheapest[v]==0) cheapest[v]=d;
                }
                long ans=0;for(int v:nums) ans+=cheapest[v];return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3927, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3927,\"name\":\"minArraySum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,2]],\"expected\":7},{\"inputs\":[[4,2,8,3]],\"expected\":9},{\"inputs\":[[7,5,9]],\"expected\":21}]}";
}
