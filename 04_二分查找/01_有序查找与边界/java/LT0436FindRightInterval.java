package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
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
 * LeetCode 436 · 寻找右区间 / Find Right Interval · Medium
 * 配套笔记  ../LT_0436_二分查找_寻找右区间.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2]]] → [-1]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1595
 * https://leetcode.cn/problems/find-right-interval/
 * 排序 + 二分查找、二分查找、有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0436.Find%20Right%20Interval/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/436.%20Find%20Right%20Interval
 */
public class LT0436FindRightInterval {
    public int[] findRightInterval(int[][] intervals) {
        return new Method1.Solution().findRightInterval(intervals);
    }

    public int[] findRightIntervalV2(int[][] intervals) {
        return new Method2.Solution().findRightInterval(intervals);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 每个区间要找起点不小于其终点、且起点最小的区间。对每个终点线性扫描是 $O(n^2)$。 把 $(start,index)$ 按起点排序，对每个终点二分第一个 $start≥ end$。 排序后起点单调，二分给出「最靠左的合法起点」，下标一并存入以免排序打乱对应关系。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为区间的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0436.Find%20Right%20Interval/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findRightInterval(int[][] intervals) {
                int n = intervals.length;
                int[][] arr = new int[n][0];
                for (int i = 0; i < n; ++i) {
                    arr[i] = new int[] {intervals[i][0], i};
                }
                Arrays.sort(arr, (a, b) -> a[0] - b[0]);
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    int j = search(arr, intervals[i][1]);
                    ans[i] = j < n ? arr[j][1] : -1;
                }
                return ans;
            }

            private int search(int[][] arr, int x) {
                int l = 0, r = arr.length;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (arr[mid][0] >= x) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、有序集合
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/436.%20Find%20Right%20Interval
     */
    public static class Method2 {
        public static class Solution {
          public int[] findRightInterval(int[][] intervals) {
            final int n = intervals.length;

            int[] ans = new int[n];
            TreeMap<Integer, Integer> startToIndex = new TreeMap<>();

            for (int i = 0; i < n; ++i)
              startToIndex.put(intervals[i][0], i);

            for (int i = 0; i < n; ++i) {
              Map.Entry<Integer, Integer> entry = startToIndex.ceilingEntry(intervals[i][1]);
              ans[i] = entry == null ? -1 : entry.getValue();
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0436_find_right_interval/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int[] findminmax(int[][] num) {
                int min = num[0][0];
                int max = num[0][0];
                for (int i = 1; i < num.length; i++) {
                    // 1. min 是滚动维护的历史最小值。新候选 num[i][0] 不能改进时保留原值。
                    min = Math.min(min, num[i][0]);
                    max = Math.max(max, num[i][0]);
                }
                return new int[] {min, max};
            }

            public int[] findRightInterval(int[][] intervals) {
                if (intervals.length <= 1) {
                    return new int[] {-1};
                }
                int n = intervals.length;
                int[] result = new int[n];
                Map<Integer, Integer> map = new HashMap<>();
                for (int i = 0; i < n; i++) {
                    map.put(intervals[i][0], i);
                }
                int[] minmax = findminmax(intervals);
                for (int i = minmax[1] - 1; i >= minmax[0] + 1; i--) {
                    // 2. 只有第一次遇到键 i 才创建并写入 map，后续操作都复用同一份值。
                    map.computeIfAbsent(i, k -> map.get(k + 1));
                }
                for (int i = 0; i < n; i++) {
                    // 3. 查 map 时，键 intervals[i][1] 不存在就按 -1 处理。仅读取默认值不会向表里插入新键。
                    result[i] = map.getOrDefault(intervals[i][1], -1);
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(436, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":436,\"name\":\"findRightInterval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2]]],\"expected\":[-1]},{\"inputs\":[[[3,4],[2,3],[1,2]]],\"expected\":[-1,0,1]},{\"inputs\":[[[1,4],[2,3],[3,4]]],\"expected\":[-1,2,-1]}]}";
}
