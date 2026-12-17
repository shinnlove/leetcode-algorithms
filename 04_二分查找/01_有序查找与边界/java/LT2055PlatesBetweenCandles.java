package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2055 · 蜡烛之间的盘子 / Plates Between Candles · Medium
 * 配套笔记  ../LT_2055_二分查找_蜡烛之间的盘子.md
 * 手算样例 1（参数列表 → 参考结果）  ["**|**|***|",[[2,5],[5,9]]] → [2,3]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1443
 * https://leetcode.cn/problems/plates-between-candles/
 * 题解实现、二分查找、Linear
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2055.Plates%20Between%20Candles/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
 */
public class LT2055PlatesBetweenCandles {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        return new Method1.Solution().platesBetweenCandles(s, queries);
    }

    public int[] platesBetweenCandlesV2(String s, int[][] queries) {
        return new Method2.Solution().platesBetweenCandles(s, queries);
    }

    public int[] platesBetweenCandlesV3(String s, int[][] queries) {
        return new Method3.Solution().platesBetweenCandles(s, queries);
    }

    /**
     * 解法 1 · 前缀和
     * 询问次数与串长均为 $10^5$，不能对每个区间再扫盘子。一段盘子被计入当且仅当左右都有蜡烛夹住。 盘子前缀和给出任意开区间内的 `*` 个数；再预处理每个位置左侧最近与右侧最近的 `|`。询问 $[l,r]$ 取右侧第一根蜡烛 $i$ 与左侧最后一根 $j$，若 $i<j$ 则答案为 $presum[j]-presum[i+1]$。
     * 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2055.Plates%20Between%20Candles/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] platesBetweenCandles(String s, int[][] queries) {
                int n = s.length();
                int[] presum = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    presum[i + 1] = presum[i] + (s.charAt(i) == '*' ? 1 : 0);
                }
                int[] left = new int[n];
                int[] right = new int[n];
                for (int i = 0, l = -1; i < n; ++i) {
                    if (s.charAt(i) == '|') {
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  2 → 5 → 9。
                        l = i;
                    }
                    left[i] = l;
                }
                for (int i = n - 1, r = -1; i >= 0; --i) {
                    if (s.charAt(i) == '|') {
                        r = i;
                    }
                    right[i] = r;
                }
                int[] ans = new int[queries.length];
                for (int k = 0; k < queries.length; ++k) {
                    int i = right[queries[k][0]];
                    int j = left[queries[k][1]];
                    if (i >= 0 && j >= 0 && i < j) {
                        ans[k] = presum[j] - presum[i + 1];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 时间 O(n + qlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
     */
    public static class Method2 {
        public static class Solution {
          public int[] platesBetweenCandles(String s, int[][] queries) {
            final int n = s.length();
            int[] ans = new int[queries.length];
            int[] closestLeftCandle = new int[n];
            int[] closestRightCandle = new int[n];
            int[] candleCount = new int[n]; // candleCount[i] := the number of candles in s[0..i]
            int candle = -1;
            int count = 0;

            for (int i = 0; i < n; ++i) {
              if (s.charAt(i) == '|') {
                // 样例 1 中，观察本行执行后 candle 的变化（节选）  2 → 5 → 9。
                candle = i;
                ++count;
              }
              closestLeftCandle[i] = candle;
              candleCount[i] = count;
            }

            candle = -1;
            for (int i = n - 1; i >= 0; --i) {
              if (s.charAt(i) == '|')
                candle = i;
              closestRightCandle[i] = candle;
            }

            for (int i = 0; i < queries.length; ++i) {
              final int left = queries[i][0];
              final int right = queries[i][1];
              final int l = closestRightCandle[left];
              final int r = closestLeftCandle[right];
              if (i == -1 || r == -1 || l > r)
                continue;
              final int lengthBetweenCandles = r - l + 1;
              final int numCandles = candleCount[r] - candleCount[l] + 1;
              ans[i] = lengthBetweenCandles - numCandles;
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · Linear
     * 时间 O(n + q)，空间 O(n + q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
     */
    public static class Method3 {
        public static class Solution {
          public int[] platesBetweenCandles(String s, int[][] queries) {
            int[] ans = new int[queries.length];
            List<Integer> indices = new ArrayList<>(); // indices of '|'

            for (int i = 0; i < s.length(); ++i)
              if (s.charAt(i) == '|')
                indices.add(i);

            for (int i = 0; i < queries.length; ++i) {
              final int left = queries[i][0];
              final int right = queries[i][1];
              final int l = firstGreaterEqual(indices, left);
              final int r = firstGreaterEqual(indices, right + 1) - 1;
              // 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (l < r) {
                final int lengthBetweenCandles = indices.get(r) - indices.get(l) + 1;
                final int numCandles = r - l + 1;
                ans[i] = lengthBetweenCandles - numCandles;
              }
            }

            return ans;
          }

          private int firstGreaterEqual(List<Integer> indices, int target) {
            final int i = Collections.binarySearch(indices, target);
            return i < 0 ? -i - 1 : i;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2055, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2055,\"name\":\"platesBetweenCandles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"**|**|***|\",[[2,5],[5,9]]],\"expected\":[2,3]},{\"inputs\":[\"***|**|*****|**||**|*\",[[1,17],[4,5],[14,17],[5,11],[15,16]]],\"expected\":[9,0,0,0,0]}]}";
}
