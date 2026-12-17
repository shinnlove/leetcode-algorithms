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
 * LeetCode 1711 · 大餐计数 / Count Good Meals · Medium
 * 配套笔记  ../LT_1711_数组与哈希_大餐计数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,5,7,9]] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1932
 * https://leetcode.cn/problems/count-good-meals/
 * 哈希表 + 枚举二的幂、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1711.Count%20Good%20Meals/README.md
 */
public class LT1711CountGoodMeals {
    public int countPairs(int[] deliciousness) {
        return new Method1.Solution().countPairs(deliciousness);
    }

    public int countPairsV2(int[] deliciousness) {
        return new Method2.Solution().countPairs(deliciousness);
    }

    /**
     * 解法 1 · 哈希表 + 枚举二的幂
     * 两数之和为 $2$ 的幂的无序对，若枚举全部下标对则需 $O(n^2)$。 $n≤ 10^5$ 不可行。 元素上界为 $2^{20}$，可能的幂次只有 $O(log M)$ 个。对每个已出现的数 $d$，枚举幂 $s$ 并在哈希表中查 $s-d$。 边遍历边把 $d$ 写入计数表，只与左侧配对，避免重复。答案对 $10^9+7$ 取模。
     * 根据题意，我们需要统计数组中两个数的和为 2 的幂的组合数。直接暴力枚举所有的组合数，时间复杂度为 O(n^2) ，肯定会超时。 时间复杂度 O(n log M)。其中 n 是数组 deliciousness 的长度，而 M 是元素的上限，对于本题，上限 M=2^{20}。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1711.Count%20Good%20Meals/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int countPairs(int[] deliciousness) {
                int mx = Arrays.stream(deliciousness).max().getAsInt() << 1;
                int ans = 0;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int d : deliciousness) {
                    for (int s = 1; s <= mx; s <<= 1) {
                        // 1. 查 cnt 时，键 s - d 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        ans = (ans + cnt.getOrDefault(s - d, 0)) % MOD;
                    }
                    // 2. cnt 用 d 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(d, 1, Integer::sum);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数与位运算
     * 方法一按元素顺序边扫边查。也可以先统计全部频次，再枚举幂与哈希表中的 $a$，用 $cnt[s-a]$ 成对累加。 当 $a=s-a$ 时用 $m(m-1)$，否则用 $m· cnt[s-a]$；每对被算两次，最后右移一位再取模。复杂度同为 $O(n log M)$。
     * n 个数、可行的二次幂有 B 个。逐项枚举目标和并查频数，期望 O(nB)，辅助 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1711.Count%20Good%20Meals/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int MOD = (int) 1e9 + 7;

            public int countPairs(int[] deliciousness) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int d : deliciousness) {
                    // 1. 查 cnt 时，键 d 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    cnt.put(d, cnt.getOrDefault(d, 0) + 1);
                }
                long ans = 0;
                for (int i = 0; i < 22; ++i) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2 → 4 → 8。
                    int s = 1 << i;
                    for (var x : cnt.entrySet()) {
                        int a = x.getKey(), m = x.getValue();
                        int b = s - a;
                        if (!cnt.containsKey(b)) {
                            continue;
                        }
                        ans += 1L * m * (a == b ? m - 1 : cnt.get(b));
                    }
                }
                ans >>= 1;
                return (int) (ans % MOD);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1711, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1711,\"name\":\"countPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5,7,9]],\"expected\":4},{\"inputs\":[[1,1,1,3,3,3,7]],\"expected\":15}]}";
}
