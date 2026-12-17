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
 * LeetCode 869 · 重新排序得到 2 的幂 / Reordered Power of 2 · Medium
 * 配套笔记  ../LT_0869_数组与哈希_重新排序得到_2_的幂.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #788
 * https://leetcode.cn/problems/reordered-power-of-2/
 * 枚举、哈希计数、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0869.Reordered%20Power%20of%202/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/869.%20Reordered%20Power%20of%202
 */
public class LT0869ReorderedPowerOf2 {
    public boolean reorderedPowerOf2(int n) {
        return new Method1.Solution().reorderedPowerOf2(n);
    }

    public boolean reorderedPowerOf2V2(int n) {
        return new Method2.Solution().reorderedPowerOf2(n);
    }

    /**
     * 解法 1 · 枚举
     * 判断 $n$ 的数位重排能否得到 $2$ 的幂。 $n≤ 10^9$，全排列最多 $10!$ 且有重复，而 $2^0\ldots 2^{30}$ 只有三十余个。 比较 $n$ 与每个不超过 $10^9$ 的 $2$ 的幂的数位计数是否相同。有一组相同即成功。 我们可以在 $[1, 10^9]$ 的范围内枚举所有的 $2$ 的幂，判断它们的数字组成是否与给定的数字相同。 定义一个函数 $f(x)$，表示数字 $x$ 的数字组成。我们可以将数字 $x$ 转换为一个长度为 $10$ 的数组，或者一个按数字大小排序的字符串。 首先，我们计算给定数字 $n$ 的数字组成 $target = f(n)$。然后，我们枚举 $i$ 从 1 开始，每次将 $i$ 左移一位（相当于乘以 $2$），直到 $i$ 超过 $10^9$。对于每个 $i$，我们计算它的数字组成，并与 $target$ 进行比较。
     * 时间复杂度 O(log^2 M)，空间复杂度 O(log M)。其中 M 是本题的输入范围上限 {10}^9。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0869.Reordered%20Power%20of%202/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean reorderedPowerOf2(int n) {
                // 判断 n 的数位重排能否得到 2 的幂。 n\le 10^9，全排列最多 10! 且有重复，而 2^0\ldots 2^{30} 只有三十余个。 比较 n 与每个不超过 10^9 的 2 的幂的数位计数是否相同。有一组相同即成功。
                String target = f(n);
                for (int i = 1; i <= 1000000000; i <<= 1) {
                    if (target.equals(f(i))) {
                        return true;
                    }
                }
                return false;
            }

            private String f(int x) {
                char[] cnt = new char[10];
                for (; x > 0; x /= 10) {
                    // cnt 以 x % 10 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[x % 10]++;
                }
                return new String(cnt);
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、位运算
     * 对最多 B 个二次幂比较数位频次，d 为每个数的位数，O(Bd) 时间、固定 10 个计数；保存签名表则为 O(Bd) 空间。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/869.%20Reordered%20Power%20of%202
     */
    public static class Method2 {
        public static class Solution {
          public boolean reorderedPowerOf2(int n) {
            int count = counter(n);

            for (int i = 0; i < 30; ++i)
              if (counter(1 << i) == count)
                return true;

            return false;
          }

          private int counter(int n) {
            int count = 0;

            for (; n > 0; n /= 10)
              count += Math.pow(10, n % 10);

            return count;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(869, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":869,\"name\":\"reorderedPowerOf2\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":true},{\"inputs\":[10],\"expected\":false}]}";
}
