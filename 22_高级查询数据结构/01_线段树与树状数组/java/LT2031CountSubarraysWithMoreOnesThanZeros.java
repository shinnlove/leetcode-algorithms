package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 2031 · 1 比 0 多的子数组个数 / Count Subarrays With More Ones Than Zeros · Medium
 * 配套笔记  ../LT_2031_高级查询数据结构_1_比_0_多的子数组个数.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,1,0,1]] → 9
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1801
 * https://leetcode.cn/problems/count-subarrays-with-more-ones-than-zeros/
 * 前缀和 + 树状数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2031.Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros/README.md
 */
public class LT2031CountSubarraysWithMoreOnesThanZeros {
    public int subarraysWithMoreZerosThanOnes(int[] nums) {
        return new Method1.Solution().subarraysWithMoreZerosThanOnes(nums);
    }

    /**
     * 解法 1 · 前缀和 + 树状数组
     * 将 $0$ 视为 $-1$ 后，子数组 $1$ 多于 $0$ 当且仅当前缀和严格上升。枚举右端时，需统计历史前缀中小于当前 $s$ 的个数。 $n$ 较大时，有序插入须对数结构。 前缀和取值在 $[-n,n]$，平移 $n+1$ 后可用树状数组做前缀计数。初始放入 $0$ 一次，每步先查询再更新，并对 $10^9+7$ 取模。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2031.Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int v) {
                // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                for (; x <= n; x += x & -x) {
                    c[x] += v;
                }
            }

            public int query(int x) {
                int s = 0;
                for (; x > 0; x -= x & -x) {
                    // 2. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                }
                return s;
            }
        }

        public static class Solution {
            public int subarraysWithMoreZerosThanOnes(int[] nums) {
                int n = nums.length;
                int base = n + 1;
                BinaryIndexedTree tree = new BinaryIndexedTree(n + base);
                tree.update(base, 1);
                final int mod = (int) 1e9 + 7;
                int ans = 0, s = 0;
                for (int x : nums) {
                    s += x == 0 ? -1 : 1;
                    // 3. 本轮对 ans 的贡献是 tree.query(s - 1 + base)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += tree.query(s - 1 + base);
                    ans %= mod;
                    tree.update(s + base, 1);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2031.%20Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros
     */
    public static class Method2 {
        public static class FenwickTree {
          public FenwickTree(int n) {
            sums = new int[n + 1];
          }

          public void add(int i, int delta) {
            while (i < sums.length) {
              sums[i] += delta;
              i += lowbit(i);
            }
          }

          public int get(int i) {
            int sum = 0;
            while (i > 0) {
              // 1. 本轮对 sum 的贡献是 sums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
              sum += sums[i];
              i -= lowbit(i);
            }
            return sum;
          }

          private int[] sums;

          private static int lowbit(int i) {
            // 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            return i & -i;
          }
        }

        public static class Solution {
          public int subarraysWithMoreZerosThanOnes(int[] nums) {
            final int MOD = 1_000_000_007;
            final int n = nums.length;
            int ans = 0;
            int prefix = 0;
            FenwickTree tree = new FenwickTree(2 * n + 1);
            tree.add(remap(0, n), 1);

            for (final int num : nums) {
              // 3. 样例 1 中，观察本行执行后 prefix 的变化（节选）  -1 → 0 → 1 → 0。
              prefix += num == 0 ? -1 : 1;
              ans += tree.get(remap(prefix - 1, n));
              ans %= MOD;
              tree.add(remap(prefix, n), 1);
            }

            return ans;
          }

          private int remap(int i, int n) {
            return i + n + 1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2031, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2031,\"name\":\"subarraysWithMoreZerosThanOnes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,1,0,1]],\"expected\":9},{\"inputs\":[[0]],\"expected\":0},{\"inputs\":[[1]],\"expected\":1}]}";
}
