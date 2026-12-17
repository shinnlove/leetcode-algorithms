package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 1431 · 拥有最多糖果的孩子 / Kids With the Greatest Number of Candies · Easy
 * 配套笔记  ../LT_1431_数组与哈希_拥有最多糖果的孩子.md
 * 预先取全局最大值再逐项比较。
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5,1,3],3] → [true,true,true,false,true]
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #162
 * https://leetcode.cn/problems/kids-with-the-greatest-number-of-candies/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1431.Kids%20With%20the%20Greatest%20Number%20of%20Candies/README.md
 */
public class LT1431KidsWithTheGreatestNumberOfCandies {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        return new Method1.Solution().kidsWithCandies(candies, extraCandies);
    }

    /**
     * 解法 1 · 与全局最大值比较
     * $n≤ 100$，先求出当前最大值 $mx$，再判断每个孩子加上额外糖果后是否不小于 $mx$。不必模拟真正分配。
     * 时间 O(n)，辅助 O(1)，返回的 n 个布尔值占 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1431.Kids%20With%20the%20Greatest%20Number%20of%20Candies/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
                int mx = 0;
                for (int candy : candies) {
                    // 1. mx 是滚动维护的历史最大值。新候选 candy 不能改进时保留原值。
                    mx = Math.max(mx, candy);
                }
                List<Boolean> res = new ArrayList<>();
                for (int candy : candies) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  [true] → [true,true] → [true,true,true] → [true,true,true,false]。
                    res.add(candy + extraCandies >= mx);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1431, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1431,\"name\":\"kidsWithCandies\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5,1,3],3],\"expected\":[true,true,true,false,true]},{\"inputs\":[[4,2,1,1,2],1],\"expected\":[true,false,false,false,false]},{\"inputs\":[[12,1,12],10],\"expected\":[true,false,true]}]}";
}
