package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 398 · 随机数索引 / Random Pick Index · Medium
 * 配套笔记  ../LT_0398_数学与数论_随机数索引.md
 * 蓄水池抽样：扫描所有等于target的位置，第k次匹配以1/k概率替换答案；匹配位置无需提前建表，能以常量额外空间均匀选择。
 * 手算样例 1（参数列表 → 参考结果）  [["Solution","pick","pick","pick"],[[[1,2,3,3,3]],[3],[1],[3]]] → [null,4,0,2]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #691
 * https://leetcode.cn/problems/random-pick-index/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0398.Random%20Pick%20Index/README.md
 */
public class LT0398RandomPickIndex {
    /**
     * 解法 1 · 按目标出现位置取样
     * 在数组中等概率返回 $target$ 的一个下标。预处理下标列表需 $O(n)$ 空间。水塘抽样按流式处理。 扫到第 $n$ 个匹配时以 $1/n$ 替换答案下标。不存全部位置。
     * 若采用水塘抽样，每次查询 O(n)、一次扫描额外 O(1)；保存原始数组需要 O(n)。若预存下标，建表 O(n)，抽取期望 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0398.Random%20Pick%20Index/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private Random random = new Random();

            public Solution(int[] nums) {
                this.nums = nums;
            }

            public int pick(int target) {
                int n = 0, ans = 0;
                for (int i = 0; i < nums.length; ++i) {
                    if (nums[i] == target) {
                        ++n;
                        int x = 1 + random.nextInt(n);
                        if (x == n) {
                            ans = i;
                        }
                    }
                }
                return ans;
            }
        }

        /**
         * Your Solution object will be instantiated and called as such:
         * Solution obj = new Solution(nums);
         * int param_1 = obj.pick(target);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(398, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":398,\"name\":\"Solution\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Solution\",\"pick\",\"pick\",\"pick\"],[[[1,2,3,3,3]],[3],[1],[3]]],\"expected\":[null,4,0,2]}]}";
}
