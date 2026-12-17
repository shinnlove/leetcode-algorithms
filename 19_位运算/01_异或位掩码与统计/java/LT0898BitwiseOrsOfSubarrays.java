package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 898 · 子数组按位或操作 / Bitwise ORs of Subarrays · Medium
 * 配套笔记  ../LT_0898_位运算_子数组按位或操作.md
 * 手算样例 1（参数列表 → 参考结果）  [[0]] → 1
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #860
 * https://leetcode.cn/problems/bitwise-ors-of-subarrays/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0898.Bitwise%20ORs%20of%20Subarrays/README.md
 */
public class LT0898BitwiseOrsOfSubarrays {
    public int subarrayBitwiseORs(int[] arr) {
        return new Method1.Solution().subarrayBitwiseORs(arr);
    }

    /**
     * 解法 1 · 哈希表
     * 统计所有子数组按位或的不同结果。 $n≤ 5· 10^4$，枚举子数组是平方级。以 $i$ 结尾的或值集合，等于「上一结尾集合中每个值或上 $arr[i]$」再并上 $\{arr[i]\}$。 或运算只增不减，以 $i$ 结尾的不同或值至多 $O(log A)$ 个。用集合滚动这些值，并入全局集合后取其大小。 题目求的是子数组按位或操作的结果的数量，如果我们枚举子数组的结束位置 $i$，那么以 $i-1$ 结尾的子数组按位或操作的结果的数量最多不超过 $32$ 个。这是因为，按位或是一个单调递增的操作。 因此，我们用一个哈希表 $ans$ 记录所有子数组按位或操作的结果，用一个哈希表 $s$ 记录以当前元素结尾的子数组按位或操作的结果，初始时 $s$ 只包含一个元素 $0$。
     * 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 和 M 分别为数组长度和数组中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0898.Bitwise%20ORs%20of%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subarrayBitwiseORs(int[] arr) {
                // 统计所有子数组按位或的不同结果。 n\le 5\cdot 10^4，枚举子数组是平方级。以 i 结尾的或值集合，等于「上一结尾集合中每个值或上 arr[i]」再并上 \{arr[i]\}。 或运算只增不减，以 i 结尾的不同或值至多 O(\log A) 个。用集合滚动这些值，并入全局集合后取其大小。
                Set<Integer> ans = new HashSet<>();
                Set<Integer> s = new HashSet<>();
                for (int x : arr) {
                    Set<Integer> t = new HashSet<>();
                    for (int y : s) {
                        t.add(x | y);
                    }
                    t.add(x);
                    ans.addAll(t);
                    s = t;
                }
                return ans.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(898, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":898,\"name\":\"subarrayBitwiseORs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0]],\"expected\":1},{\"inputs\":[[1,1,2]],\"expected\":3},{\"inputs\":[[1,2,4]],\"expected\":6}]}";
}
