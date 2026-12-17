package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 3307 · 找出第 K 个字符 II / Find the K-th Character in String Game II · Hard
 * 配套笔记  ../LT_3307_动态规划_找出第_K_个字符_II.md
 * 手算样例 1（参数列表 → 参考结果）  [5,[0,0,0]] → "a"
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1944
 * https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/
 * 递推
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3307.Find%20the%20K-th%20Character%20in%20String%20Game%20II/README.md
 */
public class LT3307FindTheKThCharacterInStringGameIi {
    public char kthCharacter(long k, int[] operations) {
        return new Method1.Solution().kthCharacter(k, operations);
    }

    /**
     * 解法 1 · 递推
     * $k ≤ 10^{14}$，不能再像 I 那样构造字符串。每次操作使长度翻倍，第 $k$ 个字符由若干次「是否后移一位」决定。 先找到刚超过 $k$ 的长度 $n=2^i$，再沿操作逆序回溯：若 $k$ 落在后半段，则它来自前半对应位置，并按 $operations[i-1]$ 决定是否累加 $1$，同时把 $k$ 映射回前半。 直到长度为 $1$，累加量对 $26$ 取模即得字母。回溯次数为 $O(log k)$。
     * 时间复杂度 O(log k)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3307.Find%20the%20K-th%20Character%20in%20String%20Game%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char kthCharacter(long k, int[] operations) {
                long n = 1;
                int i = 0;
                // 边界自测  令 n 恰好等于 k，不会进入循环体。若改变比较符号，最小反例是什么？
                while (n < k) {
                    n *= 2;
                    ++i;
                }
                int d = 0;
                while (n > 1) {
                    if (k > n / 2) {
                        k -= n / 2;
                        d += operations[i - 1];
                    }
                    n /= 2;
                    --i;
                }
                return (char) ('a' + (d % 26));
            }
        }
    }


    /**
     * 解法 2 · 位集合实现
     * 时间 O(log k)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3307.%20Find%20the%20K-th%20Character%20in%20String%20Game%20II
     */
    public static class Method2 {
        public static class Solution {
          public char kthCharacter(long k, int[] operations) {
            final int operationsCount = (int) Math.ceil(Math.log(k) / Math.log(2));
            int increases = 0;

            for (int i = operationsCount - 1; i >= 0; --i) {
              // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
              final long halfSize = 1L << i;
              if (k > halfSize) {
                k -= halfSize; // Move k from the right half to the left half.
                increases += operations[i];
              }
            }

            return (char) ('a' + increases % 26);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3307, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3307,\"name\":\"kthCharacter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[0,0,0]],\"expected\":\"a\"},{\"inputs\":[10,[0,1,0,1]],\"expected\":\"b\"}]}";
}
