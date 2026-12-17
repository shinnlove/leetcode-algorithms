package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 2501 · 数组中最长的方波 / Longest Square Streak in an Array · Medium
 * 配套笔记  ../LT_2501_动态规划_数组中最长的方波.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,6,16,8,2]] → 3
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1018
 * https://leetcode.cn/problems/longest-square-streak-in-an-array/
 * 哈希表 + 枚举、记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2501.Longest%20Square%20Streak%20in%20an%20Array/README.md
 */
public class LT2501LongestSquareStreakInAnArray {
    public int longestSquareStreak(int[] nums) {
        return new Method1.Solution().longestSquareStreak(nums);
    }

    public int longestSquareStreakV2(int[] nums) {
        return new Method2.Solution().longestSquareStreak(nums);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 方波要求相邻项满足后者为前者的平方。枚举全部子序列在 $n≤ 10^5$ 下不可行；即便只检查有序链，若每次在数组中线性查找后继，仍会浪费有序性之外的结构。 注意到后继由 $x\mapsto x^2$ 唯一确定，只需判断平方是否仍在数组中。将 $nums$ 放入集合后，从每个起点反复平方即可得到该链长度。平方增长极快，链长仅为 $O(log log M)$，故总时间可接受。长度不超过 $1$ 时按题意记为 $-1$。 我们先用哈希表记录数组中的所有元素，然后枚举数组中的每个元素作为子序列的第一个元素，将该元素不断平方，并判断平方后的结果是否在哈希表中，如果在，则将平方后的结果作为下一个元素，继续判断，直到平方后的结果不在哈希表中，此时判断子序列的长度是否大于 $1$，如果是，则更新答案。
     * 时间复杂度 O(n log log M)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2501.Longest%20Square%20Streak%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestSquareStreak(int[] nums) {
                // 方波要求相邻项满足后者为前者的平方。枚举全部子序列在 n\le 10^5 下不可行；即便只检查有序链，若每次在数组中线性查找后继，仍会浪费有序性之外的结构。 注意到后继由 x\mapsto x^2 唯一确定，只需判断平方是否仍在数组中。将 nums 放入集合后，从每个起点反复平方即可得到该链长度。平方增长极快，链长仅为 O(\log \log M)，故总时间可接受。长度不超过 1 时按题意记为 -1。
                Set<Long> s = new HashSet<>();
                for (long x : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [4] → [3,4] → [3,4,6] → [16,3,4,6]。
                    s.add(x);
                }
                int ans = -1;
                for (long x : s) {
                    int t = 0;
                    for (; s.contains(x); x *= x) {
                        ++t;
                    }
                    if (t > 1) {
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, t);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 记忆化搜索
     * 方法一从每个起点独立延伸，若两条链共享后缀（例如 $2,4,16$ 与 $4,16$），则会重复计算。 以 $dfs(x)$ 表示从 $x$ 出发的方波长度，转移为 $1+dfs(x^2)$，不在集合中则返回 $0$。记忆化后每个值只算一次，时间降为线性。答案取所有起点的最大值，不足 $2$ 则返回 $-1$。 与方法一类似，我们先用哈希表记录数组中的所有元素。然后设计一个函数 $dfs(x)$，表示以 $x$ 为第一个元素的方波的长度。那么答案就是 $max(dfs(x))$，其中 $x$ 为数组 $nums$ 中的元素。 函数 $dfs(x)$ 的计算过程如下： - 如果 $x$ 不在哈希表中，则返回 $0$。 - 否则，返回 $1 + dfs(x^2)$。 过程中我们可以使用记忆化搜索，即使用哈希表记录函数 $dfs(x)$ 的值，避免重复计算。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2501.Longest%20Square%20Streak%20in%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            private Map<Long, Integer> f = new HashMap<>();
            private Set<Long> s = new HashSet<>();

            public int longestSquareStreak(int[] nums) {
                // 方法一从每个起点独立延伸，若两条链共享后缀（例如 2,4,16 与 4,16），则会重复计算。 以 dfs(x) 表示从 x 出发的方波长度，转移为 1+dfs(x^2)，不在集合中则返回 0。记忆化后每个值只算一次，时间降为线性。答案取所有起点的最大值，不足 2 则返回 -1。
                for (long x : nums) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [4] → [3,4] → [3,4,6] → [16,3,4,6]。
                    s.add(x);
                }
                int ans = 0;
                for (long x : s) {
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, dfs(x));
                }
                return ans < 2 ? -1 : ans;
            }

            private int dfs(long x) {
                if (!s.contains(x)) {
                    return 0;
                }
                if (f.containsKey(x)) {
                    return f.get(x);
                }
                int ans = 1 + dfs(x * x);
                f.put(x, ans);
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2501_2600/s2501_longest_square_streak_in_an_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int longestSquareStreak(int[] nums) {
                int result = -1;
                final int max = 100000;
                boolean[] isExisted = new boolean[max + 1];
                boolean[] isVisited = new boolean[max + 1];
                for (int num : nums) {
                    isExisted[num] = true;
                }
                for (int i = 2; i * i <= max; i++) {
                    if (!isExisted[i] || isVisited[i]) {
                        continue;
                    }
                    isVisited[i] = true;
                    int length = 1;
                    int j = i * i;
                    while (j >= 0 && j <= max && isExisted[j]) {
                        isVisited[j] = true;
                        // 1. 样例 1 中，观察本行执行后 length 的变化（节选）  2 → 3。
                        length++;
                        j = j * j;
                    }
                    if (length > 1) {
                        // 2. result 是滚动维护的历史最大值。新候选 length 不能改进时保留原值。
                        result = Math.max(result, length);
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2501, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2501,\"name\":\"longestSquareStreak\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,6,16,8,2]],\"expected\":3},{\"inputs\":[[2,3,5,6,7]],\"expected\":-1}]}";
}
