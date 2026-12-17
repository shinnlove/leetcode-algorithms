package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;
import java.util.Arrays;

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
 * LeetCode 3480 · 删除一个冲突对后最大子数组数目 / Maximize Subarrays After Removing One Conflicting Pair · Hard
 * 配套笔记  ../LT_3480_前后缀与差分_删除一个冲突对后最大子数组数目.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[2,3],[1,4]]] → 9
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1459
 * https://leetcode.cn/problems/maximize-subarrays-after-removing-one-conflicting-pair/
 * 枚举 + 维护最小与次小值、优化前
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3480.Maximize%20Subarrays%20After%20Removing%20One%20Conflicting%20Pair/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/440/d/README.md
 */
public class LT3480MaximizeSubarraysAfterRemovingOneConflictingPair {
    public long maxSubarrays(int n, int[][] conflictingPairs) {
        return new Method1.Solution().maxSubarrays(n, conflictingPairs);
    }

    public long maxSubarraysV2(int n, int[][] conflictingPairs) {
        return new Method2.Solution().maxSubarrays(n, conflictingPairs);
    }

    /**
     * 解法 1 · 枚举 + 维护最小与次小值
     * 合法子数组不能同时包含任一冲突对的两端。删掉恰好一对后，合法子数组尽量多。 $n$ 与冲突数需线性处理。 不删时，左端 $a$ 的右端不能碰到「 $a$ 及其右侧出现过的最小冲突右端 $b_1$」。贡献为 $b_1-a$。 若删掉造成 $b_1$ 的那对，右端放到次小 $b_2$，多出 $b_2-b_1$。按 $b_1$ 累加这些增量，加上不删时的总和，再取最大增量。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是冲突对的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3480.Maximize%20Subarrays%20After%20Removing%20One%20Conflicting%20Pair/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxSubarrays(int n, int[][] conflictingPairs) {
                List<Integer>[] g = new List[n + 1];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] pair : conflictingPairs) {
                    int a = pair[0], b = pair[1];
                    if (a > b) {
                        int c = a;
                        a = b;
                        b = c;
                    }
                    g[a].add(b);
                }
                long[] cnt = new long[n + 2];
                long ans = 0, add = 0;
                int b1 = n + 1, b2 = n + 1;
                for (int a = n; a > 0; --a) {
                    for (int b : g[a]) {
                        if (b < b1) {
                            b2 = b1;
                            b1 = b;
                        } else if (b < b2) {
                            b2 = b;
                        }
                    }
                    // 1. 本轮对 ans 的贡献是 b1 - a。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += b1 - a;
                    cnt[b1] += b2 - b1;
                    // 2. add 是滚动维护的历史最大值。新候选 cnt[b1] 不能改进时保留原值。
                    add = Math.max(add, cnt[b1]);
                }
                // 3. 本轮对 ans 的贡献是 add。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += add;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 时间复杂度：O(nlog n)。瓶颈在排序上。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/440/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long maxSubarrays(int n, int[][] conflictingPairs) {
                List<Integer>[] groups = new ArrayList[n + 1];
                Arrays.setAll(groups, unusedKey -> new ArrayList<>());
                for (int[] p : conflictingPairs) {
                    int a = p[0];
                    int b = p[1];
                    groups[Math.min(a, b)].add(Math.max(a, b));
                }

                long ans = 0;
                long maxExtra = 0;
                long[] extra = new long[n + 2];
                List<Integer> b = new ArrayList<>();
                b.add(n + 1);
                b.add(n + 1);

                for (int i = n; i > 0; i--) {
                    // 维护最小 b 和次小 b
                    b.addAll(groups[i]);
                    Collections.sort(b);
                    b.subList(2, b.size()).clear();

                    int b0 = b.get(0);
                    // 1. 本轮对 ans 的贡献是 b0 - i。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += b0 - i;
                    extra[b0] += b.get(1) - b0;
                    // 2. maxExtra 是滚动维护的历史最大值。新候选 extra[b0] 不能改进时保留原值。
                    maxExtra = Math.max(maxExtra, extra[b0]);
                }

                return ans + maxExtra;
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3480_maximize_subarrays_after_removing_one_conflicting_pair/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public long maxSubarrays(int n, int[][] conflictingPairs) {
                long totalSubarrays = (long) n * (n + 1) / 2;
                int[] h = new int[n + 1];
                int[] d2 = new int[n + 1];
                Arrays.fill(h, n + 1);
                Arrays.fill(d2, n + 1);
                for (int[] pair : conflictingPairs) {
                    int a = pair[0];
                    int b = pair[1];
                    if (a > b) {
                        int temp = a;
                        a = b;
                        b = temp;
                    }
                    if (b < h[a]) {
                        d2[a] = h[a];
                        h[a] = b;
                    } else if (b < d2[a]) {
                        d2[a] = b;
                    }
                }
                int[] f = new int[n + 2];
                f[n + 1] = n + 1;
                f[n] = h[n];
                for (int i = n - 1; i >= 1; i--) {
                    // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.min(h[i], f[i + 1]);
                }
                // forbiddenCount(x) returns (n - x + 1) if x <= n, else 0.
                // This is the number of forbidden subarrays starting at some i when f[i] = x.
                long originalUnion = 0;
                for (int i = 1; i <= n; i++) {
                    if (f[i] <= n) {
                        // 2. 样例 1 中，观察本行执行后 originalUnion 的变化（节选）  2 → 4。
                        originalUnion += (n - f[i] + 1);
                    }
                }
                long originalValid = totalSubarrays - originalUnion;
                long best = originalValid;
                // For each index j (1 <= j <= n) where a candidate conflicting pair exists,
                // simulate removal of the pair that gave h[j] (if any).
                // (If there is no candidate pair at j, h[j] remains n+1.)
                for (int j = 1; j <= n; j++) {
                    // no conflicting pair at index j
                    if (h[j] == n + 1) {
                        continue;
                    }
                    // Simulate removal: new candidate at j becomes d2[j]
                    int newCandidate = (j < n) ? Math.min(d2[j], f[j + 1]) : d2[j];
                    // We'll recompute the new f values for indices 1..j.
                    // Let newF[i] denote the updated value.
                    // For i > j, newF[i] remains as original f[i].
                    // For i = j, newF[j] = min( newCandidate, f[j+1] ) (which is newCandidate by
                    // definition).
                    int newFj = newCandidate;
                    // forbiddenCount(x) is defined as (n - x + 1) if x<= n, else 0.
                    long delta = forbiddenCount(newFj, n) - forbiddenCount(f[j], n);
                    int cur = newFj;
                    // Now update backwards for i = j-1 down to 1.
                    for (int i = j - 1; i >= 1; i--) {
                        int newVal = Math.min(h[i], cur);
                        // no further change for i' <= i
                        if (newVal == f[i]) {
                            break;
                        }
                        delta += forbiddenCount(newVal, n) - forbiddenCount(f[i], n);
                        cur = newVal;
                    }
                    long newUnion = originalUnion + delta;
                    long newValid = totalSubarrays - newUnion;
                    // 3. best 是滚动维护的历史最大值。新候选 newValid 不能改进时保留原值。
                    best = Math.max(best, newValid);
                }
                return best;
            }

            private long forbiddenCount(int x, int n) {
                return x <= n ? (n - x + 1) : 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3480, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3480,\"name\":\"maxSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[2,3],[1,4]]],\"expected\":9},{\"inputs\":[5,[[1,2],[2,5],[3,5]]],\"expected\":12}]}";
}
