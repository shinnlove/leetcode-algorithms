package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3718 · 缺失的最小倍数 / Smallest Missing Multiple of K · Easy
 * 配套笔记  ../LT_3718_数组与哈希_缺失的最小倍数.md
 * 手算样例 1（参数列表 → 参考结果）  [[8,2,3,4,6],2] → 10
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1583
 * https://leetcode.cn/problems/smallest-missing-multiple-of-k/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3718.Smallest%20Missing%20Multiple%20of%20K/README.md
 */
public class LT3718SmallestMissingMultipleOfK {
    public int missingMultiple(int[] nums, int k) {
        return new Method1.Solution().missingMultiple(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 先从 s[x] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 所求是最小的正倍数 $k,2k,\ldots$ 中未出现者。 $n$ 与 $k$ 都不超过 $100$，先把数组放入集合，再从小到大枚举倍数即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3718.Smallest%20Missing%20Multiple%20of%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int missingMultiple(int[] nums, int k) {
                boolean[] s = new boolean[101];
                for (int x : nums) {
                    s[x] = true;
                }
                for (int i = 1;; ++i) {
                    int x = k * i;
                    if (x >= s.length || !s[x]) {
                        return x;
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int missingMultiple(int[] nums, int k) {
                Set<Integer> set = new HashSet<>();
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 set 的变化（节选）  [8] → [2,8] → [2,3,8] → [2,3,4,8]。
                    set.add(x);
                }
                for (int x = k; ; x += k) {
                    if (!set.contains(x)) {
                        return x;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3718, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3718,\"name\":\"missingMultiple\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,2,3,4,6],2],\"expected\":10},{\"inputs\":[[1,4,7,10,15],5],\"expected\":5}]}";
}
