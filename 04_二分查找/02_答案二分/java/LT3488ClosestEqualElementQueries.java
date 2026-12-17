package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 3488 · 距离最小相等元素查询 / Closest Equal Element Queries · Medium
 * 配套笔记  ../LT_3488_二分查找_距离最小相等元素查询.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,1,4,1,3,2],[0,3,5]] → [2,-1,3]
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1381
 * https://leetcode.cn/problems/closest-equal-element-queries/
 * 环形数组 + 哈希表、逐项迭代、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3488.Closest%20Equal%20Element%20Queries/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3488.%20Closest%20Equal%20Element%20Queries
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/441/b/README.md
 */
public class LT3488ClosestEqualElementQueries {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        return new Method1.Solution().solveQueries(nums, queries);
    }

    public List<Integer> solveQueriesV2(int[] nums, int[] queries) {
        return new Method2.Solution().solveQueries(nums, queries);
    }

    public List<Integer> solveQueriesV3(int[] nums, int[] queries) {
        return new Method3.Solution().solveQueries(nums, queries);
    }

    /**
     * 解法 1 · 环形数组 + 哈希表
     * 环形数组上查询每个下标到最近相同值的距离。 $n,q≤ 10^5$，不能对每个询问扫描。 把数组复制一份接到后面，环就变成直线上的相邻两次出现。 正反各扫一遍，用哈希表记左右最近同值，写入 $d$。原下标取 $d[i]$ 与 $d[i+n]$ 的较小者；距离 $≥ n$ 表示只有自己，答案为 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3488.Closest%20Equal%20Element%20Queries/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> solveQueries(int[] nums, int[] queries) {
                int n = nums.length;
                int m = n * 2;
                int[] d = new int[m];
                Arrays.fill(d, m);

                Map<Integer, Integer> left = new HashMap<>();
                for (int i = 0; i < m; i++) {
                    int x = nums[i % n];
                    if (left.containsKey(x)) {
                        d[i] = Math.min(d[i], i - left.get(x));
                    }
                    // 样例 1 中，观察本行执行后 left 的变化（节选）  {1:0} → {1:0,3:1} → {1:2,3:1} → {1:2,3:1,4:3}。
                    left.put(x, i);
                }

                Map<Integer, Integer> right = new HashMap<>();
                for (int i = m - 1; i >= 0; i--) {
                    int x = nums[i % n];
                    if (right.containsKey(x)) {
                        d[i] = Math.min(d[i], right.get(x) - i);
                    }
                    right.put(x, i);
                }

                for (int i = 0; i < n; i++) {
                    d[i] = Math.min(d[i], d[i + n]);
                }

                List<Integer> ans = new ArrayList<>();
                for (int query : queries) {
                    ans.add(d[query] >= n ? -1 : d[query]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3488.%20Closest%20Equal%20Element%20Queries
     */
    public static class Method2 {
        public static class Solution {
          public List<Integer> solveQueries(int[] nums, int[] queries) {
            final int n = nums.length;
            List<Integer> ans = new ArrayList<>();
            // minDist[i] := the minimum distance between nums[i], and any other index j in the circular
            // array, where nums[j] == nums[i]
            int[] minDist = new int[n];
            Arrays.fill(minDist, n);
            Map<Integer, Integer> lastSeen = new HashMap<>();

            for (int i = 0; i < n * 2; ++i) {
              final int index = i % n;
              final int num = nums[index];
              if (lastSeen.containsKey(num)) {
                final int prevIndex = lastSeen.get(num) % n;
                final int d = i - prevIndex;
                minDist[index] = Math.min(minDist[index], d);
                minDist[prevIndex] = Math.min(minDist[prevIndex], d);
              }
              // 样例 1 中，观察本行执行后 lastSeen 的变化（节选）  {1:0} → {1:0,3:1} → {1:2,3:1} → {1:2,3:1,4:3}。
              lastSeen.put(num, i);
            }

            for (final int query : queries)
              ans.add(minDist[query] == n ? -1 : minDist[query]);

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 二分查找
     * 看示例 1，所有 $1$ 的下标列表是 $p=[0,2,4]$。 我们在 $p$ 中二分查找下标 $i$，设二分返回值为 $j$，那么： - $p[j-1]$ 就是在 $i$ 左边的最近位置。 - $p[j+1]$ 就是在 $i$ 右边的最近位置。 两个距离取最小值，答案为 $$ min(i-p[j-1], p[j+1]-i) $$ 如果 $j-1$ 或者 $j+1$ 下标越界怎么办？需要写一堆 $if-else$ 吗？ 在示例 1 中，由于 $nums$ 是循环数组： - 在下标列表前面添加 $4-n=-3$，相当于认为在 $-3$ 下标处也有一个 $1$。 - 在下标列表末尾添加 $0+n=7$，相当于认为在 $7$ 下标处也有一个 $1$。 修改后的下标列表为 $p=[-3,0,2,4,7]$。 特别地，如果 $nums[i]$ 在 $nums$ 中只出现了一次，那么答案为 $-1$。
     * 时间复杂度：O(n + qlog n)，其中 n 是 nums 的长度，q 是 queries 的长度。每次二分需要 O(log n) 的时间。 空间复杂度：O(n)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/441/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> solveQueries(int[] nums, int[] queries) {
                Map<Integer, List<Integer>> indices = new HashMap<>();
                for (int i = 0; i < nums.length; i++) {
                    indices.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
                }

                int n = nums.length;
                for (List<Integer> p : indices.values()) {
                    // 前后各加一个哨兵
                    int i0 = p.get(0);
                    // 样例 1 中，观察本行执行后 p 的变化（节选）  [-3,0,2,4] → [-1,6] → [-2,1,5] → [-4,3]。
                    p.add(0, p.get(p.size() - 1) - n);
                    p.add(i0 + n);
                }

                List<Integer> ans = new ArrayList<>(queries.length); // 预分配空间
                for (int i : queries) {
                    List<Integer> p = indices.get(nums[i]);
                    if (p.size() == 3) {
                        ans.add(-1);
                    } else {
                        int j = Collections.binarySearch(p, i);
                        ans.add(Math.min(i - p.get(j - 1), p.get(j + 1) - i));
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3488, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3488,\"name\":\"solveQueries\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1,4,1,3,2],[0,3,5]],\"expected\":[2,-1,3]},{\"inputs\":[[1,2,3,4],[0,1,2,3]],\"expected\":[-1,-1,-1,-1]}]}";
}
