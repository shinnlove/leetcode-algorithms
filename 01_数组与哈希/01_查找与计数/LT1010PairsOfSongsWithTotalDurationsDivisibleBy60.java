package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 1010 · 总持续时间可被 60 整除的歌曲 / Pairs of Songs With Total Durations Divisible by 60 · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #978
 * https://leetcode.cn/problems/pairs-of-songs-with-total-durations-divisible-by-60/
 * 数学 + 计数、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1010.Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1010.%20Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060
 */
public class LT1010PairsOfSongsWithTotalDurationsDivisibleBy60 {
    public int numPairsDivisibleBy60(int[] time) {
        return new Method1.Solution().numPairsDivisibleBy60(time);
    }

    public int numPairsDivisibleBy60V2(int[] time) {
        return new Method2.Solution().numPairsDivisibleBy60(time);
    }

    /**
     * 解法 1 · 数学 + 计数
     * 枚举所有无序对判断时长之和是否整除 $60$，在 $n≤ 6× 10^4$ 时为平方级。配对只依赖对 $60$ 取模后的余数。 若 $x=a\bmod 60$，则与之匹配的余数是 $y=(60-x)\bmod 60$。对每个已出现的 $y$ 计数，即可在读入当前歌时累加合法对数。 用长度为 $60$ 的计数表边遍历边查询再更新，避免把同一首歌与自己配对，时间和余数域均为线性。 如果一个数对 $(a, b)$ 之和能被 $60$ 整除，即 $(a + b) \bmod 60 = 0$，那么 $(a \bmod 60 + b \bmod 60) \bmod 60 = 0$，不妨记 $x=a \bmod 60$, $y = b \bmod 60$，那么有 $(x + y) \bmod 60 = 0$，即 $y=(60 - x) \bmod 60$。 因此，我们可以遍历歌曲列表，用一个长度为 $60$ 的数组 $cnt$ 记录每个余数 $x$ 出现的次数。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是歌曲列表的长度；而 C 是余数的可能取值，这里 C=60。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1010.Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numPairsDivisibleBy60(int[] time) {
                // 枚举所有无序对判断时长之和是否整除 60，在 n\le 6\times 10^4 时为平方级。配对只依赖对 60 取模后的余数。 若 x=a\bmod 60，则与之匹配的余数是 y=(60-x)\bmod 60。对每个已出现的 y 计数，即可在读入当前歌时累加合法对数。 用长度为 60 的计数表边遍历边查询再更新，避免把同一首歌与自己配对，时间和余数域均为线性。
                int[] cnt = new int[60];
                int ans = 0;
                for (int x : time) {
                    x %= 60;
                    int y = (60 - x) % 60;
                    ans += cnt[y];
                    ++cnt[x];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 固定长度窗口或固定模数，遍历 O(n)，额外状态数固定，辅助 O(1)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1010.%20Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060
     */
    public static class Method2 {
        public static class Solution {
          public int numPairsDivisibleBy60(int[] time) {
            int ans = 0;
            int[] count = new int[60];

            for (int t : time) {
              t %= 60;
              ans += count[(60 - t) % 60];
              ++count[t];
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1010.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Credit: https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/discuss/256726/Java-O(n)-code-w-comment-similar-to-Two-Sum
         * <p>
         * Think of Problem 1: Two Sum
         * Assume target is 60, each item in time % 60.
         * Then this problem becomes very similar to Problem 1.
         */
        public int numPairsDivisibleBy60(int[] time) {
            int result = 0;
            Map<Integer, Integer> map = new HashMap<>();
            for (int t : time) {
                int d = (60 - t % 60) % 60;
                if (map.containsKey(d)) {
                    result += map.get(d);
                }
                map.put(t % 60, map.getOrDefault(t % 60, 0) + 1);
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1010, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1010,\"name\":\"numPairsDivisibleBy60\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[30,20,150,100,40]],\"expected\":3},{\"inputs\":[[60,60,60]],\"expected\":3}]}";
}
