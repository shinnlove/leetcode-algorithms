package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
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
 * LeetCode 1713 · 得到子序列的最少操作次数 / Minimum Operations to Make a Subsequence · Hard
 * 配套笔记  ../LT_1713_高级查询数据结构_得到子序列的最少操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,1,3],[9,4,2,3,4]] → 2
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1357
 * https://leetcode.cn/problems/minimum-operations-to-make-a-subsequence/
 * 最长递增子序列 + 树状数组、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1713.Minimum%20Operations%20to%20Make%20a%20Subsequence/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1713.%20Minimum%20Operations%20to%20Make%20a%20Subsequence
 */
public class LT1713MinimumOperationsToMakeASubsequence {
    public int minOperations(int[] target, int[] arr) {
        return new Method1.Solution().minOperations(target, arr);
    }

    public int minOperationsV2(int[] target, int[] arr) {
        return new Method2.Solution().minOperations(target, arr);
    }

    /**
     * 解法 1 · 最长递增子序列 + 树状数组
     * 最少插入次数等于 $|target|$ 减去最长公共子序列长度。标准 LCS 为 $O(mn)$，两边长度均达 $10^5$，不可行。 $target$ 元素互异，因此 $arr$ 中出现在 $target$ 里的值可映射为 $target$ 下标。LCS 退化为该下标序列的最长递增子序列。 用树状数组维护「小于当前下标的最大 LIS」，每次查询 $x-1$ 再更新 $x$。答案为 $m$ 减去 LIS 长度。
     * 但是，求最长公共子序列的时间复杂度为 O(mn)，无法通过本题，需要转变思路。 时间复杂度 O(n log m)，空间复杂度 O(m)。其中 m 和 n 分别为 target 和 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1713.Minimum%20Operations%20to%20Make%20a%20Subsequence/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                this.c = new int[n + 1];
            }

            public void update(int x, int v) {
                // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                for (; x <= n; x += x & -x) {
                    c[x] = Math.max(c[x], v);
                }
            }

            public int query(int x) {
                int ans = 0;
                for (; x > 0; x -= x & -x) {
                    // 2. ans 是滚动维护的历史最大值。新候选 c[x] 不能改进时保留原值。
                    ans = Math.max(ans, c[x]);
                }
                return ans;
            }
        }

        public static class Solution {
            public int minOperations(int[] target, int[] arr) {
                int m = target.length;
                Map<Integer, Integer> d = new HashMap<>(m);
                for (int i = 0; i < m; i++) {
                    // 3. 样例 1 中，观察本行执行后 d 的变化（节选）  {5:1} → {5:1,1:2} → {5:1,1:2,3:3}。
                    d.put(target[i], i + 1);
                }
                List<Integer> nums = new ArrayList<>();
                for (int x : arr) {
                    if (d.containsKey(x)) {
                        nums.add(d.get(x));
                    }
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m);
                int ans = 0;
                for (int x : nums) {
                    int v = tree.query(x - 1) + 1;
                    // 4. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    ans = Math.max(ans, v);
                    tree.update(x, v);
                }
                return m - ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1713.%20Minimum%20Operations%20to%20Make%20a%20Subsequence
     */
    public static class Method2 {
        public static class Solution {
          public int minOperations(int[] target, int[] arr) {
            List<Integer> indices = new ArrayList<>();
            Map<Integer, Integer> numToIndex = new HashMap<>();

            for (int i = 0; i < target.length; ++i)
              numToIndex.put(target[i], i);

            for (final int a : arr)
              if (numToIndex.containsKey(a))
                indices.add(numToIndex.get(a));

            return target.length - lengthOfLIS(indices);
          }

          // Same as 300. Longest Increasing Subsequence
          private int lengthOfLIS(List<Integer> nums) {
            // tails[i] := the minimum tail of all the increasing subsequences with
            // length i + 1
            List<Integer> tails = new ArrayList<>();
            for (final int num : nums)
              if (tails.isEmpty() || num > tails.get(tails.size() - 1))
                tails.add(num);
              else
                tails.set(firstGreaterEqual(tails, num), num);
            return tails.size();
          }

          private int firstGreaterEqual(List<Integer> arr, int target) {
            final int i = Collections.binarySearch(arr, target);
            return i < 0 ? -i - 1 : i;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、哈希表
     * 按操作计，时间 O(L+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1713_minimum_operations_to_make_a_subsequence/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minOperations(int[] target, int[] arr) {
                Map<Integer, Integer> map = new HashMap<>();
                for (int i = 0; i < target.length; i++) {
                    // 1. 样例 1 中，观察本行执行后 map 的变化（节选）  {5:0} → {1:1,5:0} → {1:1,3:2,5:0}。
                    map.put(target[i], i);
                }
                List<Integer> list = new ArrayList<>();
                for (int num : arr) {
                    if (map.containsKey(num)) {
                        list.add(map.get(num));
                    }
                }
                return target.length - longestIncreasingSubsequence(list);
            }

            private int longestIncreasingSubsequence(List<Integer> list) {
                int n = list.size();
                int l = 0;
                int[] arr = new int[n];
                for (int num : list) {
                    int index = Arrays.binarySearch(arr, 0, l, num);
                    // 2. 边界自测  令 index 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (index < 0) {
                        index = ~index;
                    }
                    arr[index] = num;
                    if (index == l) {
                        l++;
                    }
                }

                return l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1713, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1713,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,1,3],[9,4,2,3,4]],\"expected\":2},{\"inputs\":[[6,4,8,1,3,2],[4,7,6,2,3,8,6,1]],\"expected\":3}]}";
}
