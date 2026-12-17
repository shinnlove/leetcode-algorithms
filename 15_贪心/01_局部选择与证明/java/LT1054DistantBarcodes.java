package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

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
 * LeetCode 1054 · 距离相等的条形码 / Distant Barcodes · Medium
 * 配套笔记  ../LT_1054_贪心_距离相等的条形码.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1,2,2,2]] → [2,1,2,1,2,1]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1146
 * https://leetcode.cn/problems/distant-barcodes/
 * 计数 + 排序、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1054.Distant%20Barcodes/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1054.%20Distant%20Barcodes
 */
public class LT1054DistantBarcodes {
    public int[] rearrangeBarcodes(int[] barcodes) {
        return new Method1.Solution().rearrangeBarcodes(barcodes);
    }

    public int[] rearrangeBarcodesV2(int[] barcodes) {
        return new Method2.Solution().rearrangeBarcodes(barcodes);
    }

    /**
     * 解法 1 · 计数 + 排序
     * 相邻不能相同，出现次数最多的值不超过 $⌈ n/2⌉$ 时一定有解。把高频值尽量隔开放，先铺偶数下标再铺奇数下标即可错开。 按频次降序、值升序排列，使相同数相邻且高频在前，再把前一半写入偶数位、后一半写入奇数位。 这样最频繁的值优先占据相隔的偶数槽，不会与自己相邻。
     * 时间复杂度 O(n log n)，空间复杂度 O(M)。其中 n 和 M 分别是数组 barcodes 的长度以及数组 barcodes 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1054.Distant%20Barcodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] rearrangeBarcodes(int[] barcodes) {
                int n = barcodes.length;
                Integer[] t = new Integer[n];
                int mx = 0;
                for (int i = 0; i < n; ++i) {
                    t[i] = barcodes[i];
                    // 1. mx 是滚动维护的历史最大值。新候选 barcodes[i] 不能改进时保留原值。
                    mx = Math.max(mx, barcodes[i]);
                }
                int[] cnt = new int[mx + 1];
                for (int x : barcodes) {
                    // 2. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                Arrays.sort(t, (a, b) -> cnt[a] == cnt[b] ? a - b : cnt[b] - cnt[a]);
                int[] ans = new int[n];
                for (int k = 0, j = 0; k < 2; ++k) {
                    for (int i = k; i < n; i += 2) {
                        ans[i] = t[j++];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1054.%20Distant%20Barcodes
     */
    public static class Method2 {
        public static class Solution {
          public int[] rearrangeBarcodes(int[] barcodes) {
            int[] ans = new int[barcodes.length];
            int[] count = new int[10001];
            int maxCount = 0;
            int maxNum = 0;

            for (final int b : barcodes)
              // count 以 b 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[b];

            for (int i = 1; i < 10001; ++i)
              if (count[i] > maxCount) {
                maxCount = count[i];
                maxNum = i;
              }

            fillAns(ans, count, maxNum, barcodes.length);
            for (int num = 1; num < 10001; ++num)
              fillAns(ans, count, num, barcodes.length);

            return ans;
          }

          private int i = 0; // ans' index

          private void fillAns(int[] ans, int[] count, int num, int n) {
            while (count[num]-- > 0) {
              ans[i] = num;
              i = i + 2 < n ? i + 2 : 1;
            }
          }
        }
    }


    /**
     * 解法 3 · 哈希表、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1054_distant_barcodes/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] rearrangeBarcodes(int[] barcodes) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int i : barcodes) {
                    // 查 cnt 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    cnt.put(i, cnt.getOrDefault(i, 0) + 1);
                }
                List<Map.Entry<Integer, Integer>> list = new ArrayList<>(cnt.entrySet());
                list.sort(Map.Entry.<Integer, Integer>comparingByValue().reversed());
                int l = barcodes.length;
                int i = 0;
                int[] res = new int[l];
                for (Map.Entry<Integer, Integer> e : list) {
                    int time = e.getValue();
                    while (time-- > 0) {
                        res[i] = e.getKey();
                        i += 2;
                        if (i >= barcodes.length) {
                            i = 1;
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1054, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1054,\"name\":\"rearrangeBarcodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,2,2,2]],\"expected\":[2,1,2,1,2,1]},{\"inputs\":[[1,1,1,1,2,2,3,3]],\"expected\":[1,3,1,3,2,1,2,1]}]}";
}
