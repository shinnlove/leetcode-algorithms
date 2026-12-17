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
 * LeetCode 363 · 矩形区域不超过 K 的最大数值和 / Max Sum of Rectangle No Larger Than K · Hard
 * 配套笔记  ../LT_0363_高级查询数据结构_矩形区域不超过_K_的最大数值和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[0,-2,3]],2] → 2
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1386
 * https://leetcode.cn/problems/max-sum-of-rectangle-no-larger-than-k/
 * 枚举边界 + 有序集合、二分查找、前缀和、有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0363.Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
 */
public class LT0363MaxSumOfRectangleNoLargerThanK {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        return new Method1.Solution().maxSumSubmatrix(matrix, k);
    }

    public int maxSumSubmatrixV2(int[][] matrix, int k) {
        return new Method2.Solution().maxSumSubmatrix(matrix, k);
    }

    /**
     * 解法 1 · 枚举边界 + 有序集合
     * 子矩形和不超过 $k$ 的最大值。枚举四边界为 $O(m^2n^2)$。固定上下边界后，每列压缩成一维，问题化为和 $≤ k$ 的最大子段和。 有序集合维护前缀：对当前和 $s$ 查找最小的 $t≥ s-k$，则 $s-t$ 不超过 $k$ 且尽量大。上下边界枚举 $O(m^2)$，一维 $O(n log n)$。
     * 时间复杂度 O(m^2n log n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0363.Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSumSubmatrix(int[][] matrix, int k) {
                int m = matrix.length;
                int n = matrix[0].length;
                final int inf = 1 << 30;
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = -inf;
                for (int i = 0; i < m; ++i) {
                    int[] nums = new int[n];
                    for (int j = i; j < m; ++j) {
                        for (int h = 0; h < n; ++h) {
                            nums[h] += matrix[j][h];
                        }
                        int s = 0;
                        TreeSet<Integer> ts = new TreeSet<>();
                        ts.add(0);
                        for (int x : nums) {
                            // 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                            s += x;
                            Integer y = ts.ceiling(s - k);
                            if (y != null) {
                                // 3. ans 是滚动维护的历史最大值。新候选 s - y 不能改进时保留原值。
                                ans = Math.max(ans, s - y);
                            }
                            // 4. 样例 1 中，观察本行执行后 ts 的变化（节选）  [0,1] → [0,1] → [0,1,2] → [0,1]。
                            ts.add(s);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、前缀和、有序集合
     * 时间 O(min(m, n)^2 · max(m, n) · logmax(m, n))，空间 O(max(m, n))
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
     */
    public static class Method2 {
        public static class Solution {
          public int maxSumSubmatrix(int[][] matrix, int k) {
            final int m = matrix.length;
            final int n = matrix[0].length;
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MIN_VALUE;

            for (int baseCol = 0; baseCol < n; ++baseCol) {
              // sums[i] := sum(matrix[i][baseCol..j])
              int[] sums = new int[m];
              for (int j = baseCol; j < n; ++j) {
                for (int i = 0; i < m; ++i)
                  sums[i] += matrix[i][j];
                // Find the maximum sum <= k of all the subarrays.
                TreeSet<Integer> accumulate = new TreeSet<>(Arrays.asList(0));
                int prefix = 0;
                for (final int sum : sums) {
                  // 2. 样例 1 中，观察本行执行后 prefix 的变化（节选）  1 → 1 → 1 → -1。
                  prefix += sum;
                  final Integer lo = accumulate.ceiling(prefix - k);
                  if (lo != null)
                    // 3. ans 是滚动维护的历史最大值。新候选 prefix - lo 不能改进时保留原值。
                    ans = Math.max(ans, prefix - lo);
                  accumulate.add(prefix);
                }
              }
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0363_max_sum_of_rectangle_no_larger_than_k/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxSumSubmatrix(int[][] matrix, int k) {
                if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                    return 0;
                }
                int row = matrix.length;
                int col = matrix[0].length;
                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MIN_VALUE;
                for (int i = 0; i < col; i++) {
                    int[] sum = new int[row];
                    for (int j = i; j < col; j++) {
                        for (int r = 0; r < row; r++) {
                            sum[r] += matrix[r][j];
                        }
                        int curr = 0;
                        // 2. 样例 1 中，观察本行执行后 max 的变化（节选）  1 → 1 → 2。
                        int max = sum[0];
                        for (int n : sum) {
                            curr = Math.max(n, curr + n);
                            max = Math.max(curr, max);
                            if (max == k) {
                                return max;
                            }
                        }
                        if (max < k) {
                            res = Math.max(max, res);
                        } else {
                            for (int a = 0; a < row; a++) {
                                int currSum = 0;
                                for (int b = a; b < row; b++) {
                                    currSum += sum[b];
                                    if (currSum <= k) {
                                        res = Math.max(currSum, res);
                                    }
                                }
                            }
                            if (res == k) {
                                return res;
                            }
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(363, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":363,\"name\":\"maxSumSubmatrix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,0,1],[0,-2,3]],2],\"expected\":2},{\"inputs\":[[[2,2,-1]],3],\"expected\":3}]}";
}
