package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;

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
 * LeetCode 2070 · 每一个查询的最大美丽值 / Most Beautiful Item for Each Query · Medium
 * 配套笔记  ../LT_2070_高级查询数据结构_每一个查询的最大美丽值.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,2],[2,4],[5,6],[3,5]],[1,2,3,4,5,6]] → [2,4,5,5,6,6]
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1538
 * https://leetcode.cn/problems/most-beautiful-item-for-each-query/
 * 排序 + 离线查询、排序 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
 */
public class LT2070MostBeautifulItemForEachQuery {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        return new Method1.Solution().maximumBeauty(items, queries);
    }

    public int[] maximumBeautyV2(int[][] items, int[] queries) {
        return new Method2.Solution().maximumBeauty(items, queries);
    }

    /**
     * 解法 1 · 排序 + 离线查询
     * 每个查询要价格 $≤ q$ 的最大美丽值。 $n,m ≤ 10^5$，在线对每个 $q$ 扫描物品不可行。离线后查询与物品都按价格升序，指针只向前。 扫到价格不超过当前 $q$ 的物品时更新美丽最大值，写入对应下标。排序决定复杂度。
     * 时间复杂度 O(n log n + m log m)，空间复杂度 O(log n + m)。其中 n 和 m 分别为物品数组和查询数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maximumBeauty(int[][] items, int[] queries) {
                Arrays.sort(items, (a, b) -> a[0] - b[0]);
                int n = items.length;
                int m = queries.length;
                int[] ans = new int[m];
                Integer[] idx = new Integer[m];
                for (int i = 0; i < m; ++i) {
                    idx[i] = i;
                }
                Arrays.sort(idx, (i, j) -> queries[i] - queries[j]);
                int i = 0, mx = 0;
                for (int j : idx) {
                    while (i < n && items[i][0] <= queries[j]) {
                        // mx 是滚动维护的历史最大值。新候选 items[i][1] 不能改进时保留原值。
                        mx = Math.max(mx, items[i][1]);
                        ++i;
                    }
                    ans[j] = mx;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 二分查找
     * 方法一打乱查询顺序。若需在线回答，可在物品按价格排序后预处理「不超过该价的最大美丽」，再对每个 $q$ 二分。 `mx` 数组单调，`bisect_right` 找到最后一个可买下标。
     * 时间复杂度 O((m + n) log n)，空间复杂度 O(n)。其中 n 和 m 分别为物品数组和查询数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] maximumBeauty(int[][] items, int[] queries) {
                Arrays.sort(items, (a, b) -> a[0] - b[0]);
                int n = items.length;
                int m = queries.length;
                int[] prices = new int[n];
                prices[0] = items[0][0];
                for (int i = 1; i < n; ++i) {
                    prices[i] = items[i][0];
                    items[i][1] = Math.max(items[i - 1][1], items[i][1]);
                }
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int j = Arrays.binarySearch(prices, queries[i] + 1);
                    j = j < 0 ? -j - 2 : j - 1;
                    ans[i] = j < 0 ? 0 : items[j][1];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、排序
     * 时间 O(sort + qlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2070.%20Most%20Beautiful%20Item%20for%20Each%20Query
     */
    public static class Method3 {
        public static class Solution {
          public int[] maximumBeauty(int[][] items, int[] queries) {
            int[] ans = new int[queries.length];
            int[] prices = new int[items.length];
            int[] maxBeautySoFar = new int[items.length + 1];

            Arrays.sort(items, Comparator.comparingInt(item -> item[0]));

            for (int i = 0; i < items.length; ++i)
              maxBeautySoFar[i + 1] = Math.max(maxBeautySoFar[i], items[i][1]);

            for (int i = 0; i < queries.length; ++i) {
              final int index = firstGreater(items, queries[i]);
              ans[i] = maxBeautySoFar[index];
            }

            return ans;
          }

          private int firstGreater(int[][] items, int q) {
            int l = 0;
            int r = items.length;
            // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while (l < r) {
              final int m = (l + r) / 2;
              if (items[m][0] > q)
                r = m;
              else
                l = m + 1;
            }
            return l;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2070, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2070,\"name\":\"maximumBeauty\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[3,2],[2,4],[5,6],[3,5]],[1,2,3,4,5,6]],\"expected\":[2,4,5,5,6,6]},{\"inputs\":[[[1,2],[1,2],[1,3],[1,4]],[1]],\"expected\":[4]},{\"inputs\":[[[10,1000]],[5]],\"expected\":[0]}]}";
}
