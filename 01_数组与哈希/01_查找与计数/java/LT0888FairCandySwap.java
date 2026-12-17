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
 * LeetCode 888 · 公平的糖果交换 / Fair Candy Swap · Easy
 * 配套笔记  ../LT_0888_数组与哈希_公平的糖果交换.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1],[2,2]] → [1,2]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #727
 * https://leetcode.cn/problems/fair-candy-swap/
 * 哈希表、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0888.Fair%20Candy%20Swap/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/888.%20Fair%20Candy%20Swap
 */
public class LT0888FairCandySwap {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        return new Method1.Solution().fairCandySwap(aliceSizes, bobSizes);
    }

    public int[] fairCandySwapV2(int[] aliceSizes, int[] bobSizes) {
        return new Method2.Solution().fairCandySwap(aliceSizes, bobSizes);
    }

    /**
     * 解法 1 · 哈希表
     * 各换一盒使两人糖数相等。设爱丽丝拿出 $a$、鲍勃拿出 $b$，则 $a-b$ 等于总差的一半。 $n≤ 10^4$，对每个 $a$ 扫描鲍勃会平方。 把鲍勃的盒重放入集合，枚举 $a$ 查 $a-diff$ 是否存在。题目保证有解。 我们可以先计算出爱丽丝和鲍勃的糖果总数之差，除以二得到需要交换的糖果数之差 $diff$，用一个哈希表 $s$ 存储鲍勃的糖果盒中的糖果数，然后遍历爱丽丝的糖果盒，对于每个糖果数 $a$，我们判断 $a - diff$ 是否在哈希表 $s$ 中，如果存在，说明找到了一组答案，返回即可。
     * 时间复杂度 O(m + n)，空间复杂度 O(n)。其中 m 和 n 分别是爱丽丝和鲍勃的糖果盒的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0888.Fair%20Candy%20Swap/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
                int s1 = 0, s2 = 0;
                Set<Integer> s = new HashSet<>();
                for (int a : aliceSizes) {
                    // 样例 1 中，观察本行执行后 s1 的变化（节选）  1 → 2。
                    s1 += a;
                }
                for (int b : bobSizes) {
                    s.add(b);
                    s2 += b;
                }
                int diff = (s1 - s2) >> 1;
                for (int a : aliceSizes) {
                    int b = a - diff;
                    if (s.contains(b)) {
                        return new int[] {a, b};
                    }
                }
                return null;
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/888.%20Fair%20Candy%20Swap
     */
    public static class Method2 {
        public static class Solution {
          public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
            final int diff = (Arrays.stream(aliceSizes).sum() - Arrays.stream(bobSizes).sum()) / 2;
            Set<Integer> bobSizesSet = Arrays.stream(bobSizes).boxed().collect(Collectors.toSet());

            for (final int aliceSize : aliceSizes) {
              final int target = aliceSize - diff;
              if (bobSizesSet.contains(target))
                return new int[] {aliceSize, target};
            }

            throw new IllegalArgumentException();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(888, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":888,\"name\":\"fairCandySwap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1],[2,2]],\"expected\":[1,2]},{\"inputs\":[[1,2],[2,3]],\"expected\":[1,2]},{\"inputs\":[[2],[1,3]],\"expected\":[2,3]}]}";
}
