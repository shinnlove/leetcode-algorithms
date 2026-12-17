package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.TreeSet;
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
 * LeetCode 1331 · 数组序号转换 / Rank Transform of an Array · Easy
 * 配套笔记  ../LT_1331_数组与哈希_数组序号转换.md
 * 离散化后输出排名。
 * 手算样例 1（参数列表 → 参考结果）  [[40,10,20,30]] → [4,1,2,3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #454
 * https://leetcode.cn/problems/rank-transform-of-an-array/
 * 离散化、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1331.Rank%20Transform%20of%20an%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1331.%20Rank%20Transform%20of%20an%20Array
 */
public class LT1331RankTransformOfAnArray {
    public int[] arrayRankTransform(int[] arr) {
        return new Method1.Solution().arrayRankTransform(arr);
    }

    public int[] arrayRankTransformV2(int[] arr) {
        return new Method2.Solution().arrayRankTransform(arr);
    }

    /**
     * 解法 1 · 离散化
     * 把每个值换成从 $1$ 起的名次，相等则同名。直接对原数组两两比较是平方级， $n ≤ 10^5$。名次只取决于去重后的有序位置：排序去重得到 $t$，再对每个 $x$ 二分其在 $t$ 中的秩。 我们先复制一个数组 $t$，然后对其进行排序并去重，得到一个长度为 $m$ 且严格单调递增的数组。 然后我们遍历原数组 $arr$，对于其中的每个元素 $x$，我们利用二分查找得到 $x$ 在 $t$ 中的位置，那么该位置加一就是 $x$ 的排名。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1331.Rank%20Transform%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] arrayRankTransform(int[] arr) {
                int n = arr.length;
                int[] t = arr.clone();
                // 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(t);
                int m = 0;
                for (int i = 0; i < n; ++i) {
                    if (i == 0 || t[i] != t[i - 1]) {
                        t[m++] = t[i];
                    }
                }
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = Arrays.binarySearch(t, 0, m, arr[i]) + 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1331.%20Rank%20Transform%20of%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int[] arrayRankTransform(int[] arr) {
            int[] sortedArr = arr.clone();
            Map<Integer, Integer> rank = new HashMap<>();

            // 直接重排 sortedArr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(sortedArr);

            for (final int a : sortedArr)
              rank.putIfAbsent(a, rank.size() + 1);

            for (int i = 0; i < arr.length; ++i)
              arr[i] = rank.get(arr[i]);

            return arr;
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1331.java
     */
    public static class Method3 {
        public static class Solution {
        public int[] arrayRankTransform(int[] arr) {
            TreeSet<Integer> set = new TreeSet<>();
            for (int i : arr) {
                // 样例 1 中，观察本行执行后 set 的变化（节选）  [40] → [10,40] → [10,20,40] → [10,20,30,40]。
                set.add(i);
            }
            Map<Integer, Integer> map = new HashMap<>();
            int rank = 1;
            for (int num : set) {
                map.put(num, rank++);
            }
            int[] ranks = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                ranks[i] = map.get(arr[i]);
            }
            return ranks;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1331, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1331,\"name\":\"arrayRankTransform\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[40,10,20,30]],\"expected\":[4,1,2,3]},{\"inputs\":[[100,100,100]],\"expected\":[1,1,1]},{\"inputs\":[[37,12,28,9,100,56,80,5,12]],\"expected\":[5,3,4,2,8,6,7,1,3]}]}";
}
