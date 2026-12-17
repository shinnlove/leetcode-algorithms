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
 * LeetCode 2913 · 子数组不同元素数目的平方和 I / Subarrays Distinct Element Sum of Squares I · Easy
 * 配套笔记  ../LT_2913_数组与哈希_子数组不同元素数目的平方和_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 15
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1288
 * https://leetcode.cn/problems/subarrays-distinct-element-sum-of-squares-i/
 * 枚举、Prefix Contribution、线段树 (Lazy Propagation)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2913.Subarrays%20Distinct%20Element%20Sum%20of%20Squares%20I/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-distinct-element-sum-of-squares-i.md
 */
public class LT2913SubarraysDistinctElementSumOfSquaresI {
    public int sumCounts(List<Integer> nums) {
        return new Method1.Solution().sumCounts(nums);
    }

    public int sumCountsV2(List<Integer> nums) {
        return new Method2.Solution().sumCounts(nums);
    }

    public int sumCountsV3(List<Integer> nums) {
        return new Method3.Solution().sumCounts(nums);
    }

    /**
     * 解法 1 · 枚举
     * 要求和 $\sum distinct(sub)^2$。 $n ≤ 100$，枚举全部 $O(n^2)$ 个子数组即可。固定左端 $i$，向右扩展 $j$ 时用集合累积出现过的值，每次把 $|s|^2$ 加入答案。 值域同样不超过 $100$，集合操作廉价。无需更复杂的贡献公式。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2913.Subarrays%20Distinct%20Element%20Sum%20of%20Squares%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumCounts(List<Integer> nums) {
                int ans = 0;
                int n = nums.size();
                for (int i = 0; i < n; ++i) {
                    int[] s = new int[101];
                    int cnt = 0;
                    for (int j = i; j < n; ++j) {
                        if (++s[nums.get(j)] == 1) {
                            ++cnt;
                        }
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 5 → 9 → 10。
                        ans += cnt * cnt;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Prefix Contribution
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-distinct-element-sum-of-squares-i.md
     */
    public static class Method2 {
        public static class Solution {
            public int sumCounts(List<Integer> nums) {
                int n = nums.size();
                int[] count = new int[n];
                int[] last = new int[101];
                Arrays.fill(last, -1);
                int cur = 0, res = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 num 的变化（节选）  1 → 2 → 1。
                    int num = nums.get(i);
                    for (int l = last[num] + 1; l <= i; l++) {
                        cur += 2 * count[l] + 1;
                        // 2. count 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        count[l]++;
                    }
                    last[num] = i;
                    // 3. 本轮对 res 的贡献是 cur。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += cur;
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 线段树 (Lazy Propagation)
     * 把区间分成左右子段，更新后从子段合并回父区间。
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-distinct-element-sum-of-squares-i.md
     */
    public static class Method3 {
        public static class SegmentTree {
            int n;
            int[] tree;
            int[] lazy;

            SegmentTree(int N) {
                this.n = N;
                tree = new int[4 * N];
                lazy = new int[4 * N];
            }

            void propagate(int treeidx, int lo, int hi) {
                if (lazy[treeidx] != 0) {
                    tree[treeidx] += lazy[treeidx] * (hi - lo + 1);
                    if (lo != hi) {
                        lazy[2 * treeidx + 1] += lazy[treeidx];
                        lazy[2 * treeidx + 2] += lazy[treeidx];
                    }
                    lazy[treeidx] = 0;
                }
            }

            void update(int treeidx, int lo, int hi, int left, int right, int val) {
                propagate(treeidx, lo, hi);
                if (lo > right || hi < left) return;
                if (lo >= left && hi <= right) {
                    lazy[treeidx] += val;
                    propagate(treeidx, lo, hi);
                    return;
                }
                int mid = (lo + hi) / 2;
                update(2 * treeidx + 1, lo, mid, left, right, val);
                update(2 * treeidx + 2, mid + 1, hi, left, right, val);
                tree[treeidx] = tree[2 * treeidx + 1] + tree[2 * treeidx + 2];
            }

            int query(int treeidx, int lo, int hi, int left, int right) {
                propagate(treeidx, lo, hi);
                if (lo > right || hi < left) return 0;
                if (lo >= left && hi <= right) return tree[treeidx];
                int mid = (lo + hi) / 2;
                return query(2 * treeidx + 1, lo, mid, left, right) +
                       query(2 * treeidx + 2, mid + 1, hi, left, right);
            }

            void update(int left, int right, int val) {
                update(0, 0, n - 1, left, right, val);
            }

            int query(int left, int right) {
                return query(0, 0, n - 1, left, right);
            }
        }

        public static class Solution {
            public int sumCounts(List<Integer> nums) {
                int n = nums.size();
                SegmentTree segTree = new SegmentTree(n);
                int[] last = new int[101];
                Arrays.fill(last, -1);
                int cur = 0, res = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 num 的变化（节选）  1 → 2 → 1。
                    int num = nums.get(i);
                    int l = last[num] + 1;
                    cur += 2 * segTree.query(l, i) + (i - l + 1);
                    // 2. 本轮对 res 的贡献是 cur。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += cur;
                    segTree.update(l, i, 1);
                    last[num] = i;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2913, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2913,\"name\":\"sumCounts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1]],\"expected\":15},{\"inputs\":[[2,2]],\"expected\":3}]}";
}
