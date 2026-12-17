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
 * LeetCode 2926 · 平衡子序列的最大和 / Maximum Balanced Subsequence Sum · Hard
 * 配套笔记  ../LT_2926_高级查询数据结构_平衡子序列的最大和.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,3,5,6]] → 14
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1906
 * https://leetcode.cn/problems/maximum-balanced-subsequence-sum/
 * 动态规划 + 树状数组、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2926.Maximum%20Balanced%20Subsequence%20Sum/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2926.%20Maximum%20Balanced%20Subsequence%20Sum
 */
public class LT2926MaximumBalancedSubsequenceSum {
    public long maxBalancedSubsequenceSum(int[] nums) {
        return new Method1.Solution().maxBalancedSubsequenceSum(nums);
    }

    public long maxBalancedSubsequenceSumV2(int[] nums) {
        return new Method2.Solution().maxBalancedSubsequenceSum(nums);
    }

    /**
     * 解法 1 · 动态规划 + 树状数组
     * 平衡条件 $nums[i]-nums[j] ≥ i-j$ 可改写为 $nums[i]-i ≥ nums[j]-j$。于是在序列 $arr[t]=nums[t]-t$ 上选取非降下标，使对应 $nums$ 之和最大。朴素 $f[i]=nums[i]+max_{j<i, arr[j]≤ arr[i]} f[j]$（或只取 $nums[i]$）是 $O(n^2)$，而 $n ≤ 10^5$。 对 $arr$ 离散化后，树状数组维护「 $arr$ 值不超过某阈值时的最大 $f$」。按原下标扫描，查询后再插入，全局再取一次前缀最大即得答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2926.Maximum%20Balanced%20Subsequence%20Sum/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private long[] c;
            private final long inf = 1L << 60;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new long[n + 1];
                Arrays.fill(c, -inf);
            }

            public void update(int x, long v) {
                while (x <= n) {
                    c[x] = Math.max(c[x], v);
                    // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                    x += x & -x;
                }
            }

            public long query(int x) {
                long mx = -inf;
                while (x > 0) {
                    // 2. mx 是滚动维护的历史最大值。新候选 c[x] 不能改进时保留原值。
                    mx = Math.max(mx, c[x]);
                    x -= x & -x;
                }
                return mx;
            }
        }

        public static class Solution {
            public long maxBalancedSubsequenceSum(int[] nums) {
                int n = nums.length;
                int[] arr = new int[n];
                for (int i = 0; i < n; ++i) {
                    arr[i] = nums[i] - i;
                }
                // 3. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                int m = 0;
                for (int i = 0; i < n; ++i) {
                    if (i == 0 || arr[i] != arr[i - 1]) {
                        arr[m++] = arr[i];
                    }
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m);
                for (int i = 0; i < n; ++i) {
                    int j = search(arr, nums[i] - i, m) + 1;
                    long v = Math.max(tree.query(j), 0) + nums[i];
                    tree.update(j, v);
                }
                return tree.query(m);
            }

            private int search(int[] nums, int x, int r) {
                int l = 0;
                while (l < r) {
                    // 4. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 0 → 1 → 0。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2926.%20Maximum%20Balanced%20Subsequence%20Sum
     */
    public static class Method2 {
        public static class FenwickTree {
          public FenwickTree(int n) {
            vals = new long[n + 1];
          }

          // Updates the maximum sum of subsequence ending in (i - 1) with `val`.
          public void maximize(int i, long val) {
            while (i < vals.length) {
              vals[i] = Math.max(vals[i], val);
              i += lowbit(i);
            }
          }

          // Returns the maximum sum of subsequence ending in (i - 1).
          public long get(int i) {
            long res = 0;
            while (i > 0) {
              // 1. res 是滚动维护的历史最大值。新候选 vals[i] 不能改进时保留原值。
              res = Math.max(res, vals[i]);
              i -= lowbit(i);
            }
            return res;
          }

          private long[] vals;

          private static int lowbit(int i) {
            // 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            return i & -i;
          }
        }

        public static class Solution {
          public long maxBalancedSubsequenceSum(int[] nums) {
            // Let's define maxSum[i] := subsequence with the maximum sum ending in i
            // By observation:
            //     nums[i] - nums[j] >= i - j
            //  => nums[i] - i >= nums[j] - j
            //  So, if nums[i] - i >= nums[j] - j, where i > j,
            //  maxSum[i] = max(maxSum[i], maxSum[j] + nums[i])
            long ans = Long.MIN_VALUE;
            FenwickTree tree = new FenwickTree(nums.length);

            for (Pair<Integer, Integer> pair : getPairs(nums)) {
              final int i = pair.getValue();
              final long subseqSum = tree.get(i) + nums[i];
              tree.maximize(i + 1, subseqSum);
              // 3. ans 是滚动维护的历史最大值。新候选 subseqSum 不能改进时保留原值。
              ans = Math.max(ans, subseqSum);
            }

            return ans;
          }

          private List<Pair<Integer, Integer>> getPairs(int[] nums) {
            List<Pair<Integer, Integer>> pairs = new ArrayList<>();
            for (int i = 0; i < nums.length; ++i)
              pairs.add(new Pair<>(nums[i] - i, i));
            pairs.sort((p1, p2) -> p1.getKey() - p2.getKey());
            return pairs;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、排序、哈希集合
     * 定义 $b[i] = nums[i] - i$，问题变成从 $b$ 中选出一个非降子序列，求对应的 $nums$ 的元素和的最大值。 如果 $i$ 是子序列最后一个数的下标，考虑倒数第二个数的下标 $j$，如果 $b[j]≤ b[i]$，那么就找到了一个子问题：子序列最后一个数的下标是 $j$ 时，对应的 $nums$ 的元素和的最大值。 据此，定义 $f[i]$ 表示子序列最后一个数的下标是 $i$ 时，对应的 $nums$ 的元素和的最大值。那么答案就是 $max(f)$。 状态转移方程为 $$ f[i] = max_{j} max(f[j],0) + nums[i] $$ 其中 $j$ 满足 $j < i$ 且 $b[j]≤ b[i]$。如果 $f[j]<0$，则和 $0$ 取最大值，表示只选 $nums[i]$ 一个数，前面的数都不选。 代码实现时需要先把 $nums[i]-i$ 离散化，再使用树状数组。
     * 时间复杂度：O(nlog n)，其中 n 为 nums 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/370/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long maxBalancedSubsequenceSum(int[] nums) {
                int n = nums.length;
                int[] b = new int[n];
                for (int i = 0; i < n; i++) {
                    b[i] = nums[i] - i;
                }
                // 1. 先使 b 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(b);
 
                BIT t = new BIT(b.length + 1);
                for (int i = 0; i < n; i++) {
                    // j 为 nums[i]-i 离散化后的值（从 1 开始）
                    int j = Arrays.binarySearch(b, nums[i] - i) + 1;
                    // 2. 样例 1 中，观察本行执行后 f 的变化（节选）  3 → 3 → 8 → 14。
                    long f = Math.max(t.preMax(j), 0) + nums[i];
                    t.update(j, f);
                }
                return t.preMax(b.length);
            }
        }

        // 树状数组模板（维护前缀最大值）
        public static class BIT {
            private long[] tree;

            public BIT(int n) {
                tree = new long[n];
                Arrays.fill(tree, Long.MIN_VALUE);
            }

            public void update(int i, long val) {
                while (i < tree.length) {
                    tree[i] = Math.max(tree[i], val);
                    // 3. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                    i += i & -i;
                }
            }

            public long preMax(int i) {
                long res = Long.MIN_VALUE;
                while (i > 0) {
                    // 4. res 是滚动维护的历史最大值。新候选 tree[i] 不能改进时保留原值。
                    res = Math.max(res, tree[i]);
                    i &= i - 1;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2926, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2926,\"name\":\"maxBalancedSubsequenceSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,3,5,6]],\"expected\":14},{\"inputs\":[[5,-1,-3,8]],\"expected\":13},{\"inputs\":[[-2,-1]],\"expected\":-1}]}";
}
