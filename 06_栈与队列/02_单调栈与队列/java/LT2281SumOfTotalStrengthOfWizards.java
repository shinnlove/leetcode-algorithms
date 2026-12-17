package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;
import java.util.Deque;
import java.util.LinkedList;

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
 * LeetCode 2281 · 巫师的总力量和 / Sum of Total Strength of Wizards · Hard
 * 配套笔记  ../LT_2281_栈与队列_巫师的总力量和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,1,2]] → 44
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1455
 * https://leetcode.cn/problems/sum-of-total-strength-of-wizards/
 * 单调栈 + 前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2281.Sum%20of%20Total%20Strength%20of%20Wizards/README.md
 */
public class LT2281SumOfTotalStrengthOfWizards {
    public int totalStrength(int[] strength) {
        return new Method1.Solution().totalStrength(strength);
    }

    /**
     * 解法 1 · 单调栈 + 前缀和
     * 子数组强度是「最小值乘上子数组和」，要求和。 $n ≤ 10^5$，枚举子数组不可行。把贡献按最小值位置拆开：对每个 $i$，找到它作为严格最小（左侧大于等于、右侧严格大于）的管辖区间 $[l,r]$，再乘上这些子数组的和的总和。 单调栈求出 $left[i]$、 $right[i]$。子数组和的区间求和可用前缀和的前缀和 $ss$ 在常数时间算：右侧各段和乘左段个数，减去左侧各段和乘右段个数。最后乘 $strength[i]$ 累加取模。
     * 单调栈计算左右边界，双层前缀和累计区间贡献。时间和辅助空间 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2281.Sum%20of%20Total%20Strength%20of%20Wizards/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int totalStrength(int[] strength) {
                int n = strength.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, -1);
                Arrays.fill(right, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && strength[stk.peek()] >= strength[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1,0] → [2] → [3,2]。
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && strength[stk.peek()] > strength[i]) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        right[i] = stk.peek();
                    }
                    stk.push(i);
                }
                int mod = (int) 1e9 + 7;
                int[] s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = (s[i] + strength[i]) % mod;
                }
                int[] ss = new int[n + 2];
                for (int i = 0; i < n + 1; ++i) {
                    ss[i + 1] = (ss[i] + s[i]) % mod;
                }
                long ans = 0;
                for (int i = 0; i < n; ++i) {
                    int v = strength[i];
                    int l = left[i] + 1, r = right[i] - 1;
                    long a = (long) (i - l + 1) * (ss[r + 2] - ss[i + 1]);
                    long b = (long) (r - i + 1) * (ss[i + 1] - ss[l]);
                    ans = (ans + v * ((a - b) % mod)) % mod;
                }
                return (int) (ans + mod) % mod;
            }
        }
    }


    /**
     * 解法 2 · 栈、前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2281.%20Sum%20of%20Total%20Strength%20of%20Wizards
     */
    public static class Method2 {
        public static class Solution {
          public int totalStrength(int[] strength) {
            final int MOD = 1_000_000_007;
            final int n = strength.length;
            long[] prefix = new long[n];
            long[] prefixOfPrefix = new long[n + 1];
            // left[i] := the next index on the left (if any)
            //            s.t. nums[left[i]] <= nums[i]
            int[] left = new int[n];
            Arrays.fill(left, -1);
            // right[i] := the next index on the right (if any)
            //             s.t. nums[right[i]] < nums[i]
            int[] right = new int[n];
            Arrays.fill(right, n);
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 0; i < n; ++i)
              prefix[i] = i == 0 ? strength[0] : (strength[i] + prefix[i - 1]) % MOD;

            for (int i = 0; i < n; ++i)
              prefixOfPrefix[i + 1] = (prefixOfPrefix[i] + prefix[i]) % MOD;

            for (int i = n - 1; i >= 0; --i) {
              while (!stack.isEmpty() && strength[stack.peek()] >= strength[i])
                left[stack.pop()] = i;
              // 样例 1 中，观察本行执行后 stack 的变化（节选）  [3] → [2] → [1,2] → [0]。
              stack.push(i);
            }

            stack.clear();

            for (int i = 0; i < n; ++i) {
              while (!stack.isEmpty() && strength[stack.peek()] > strength[i])
                right[stack.pop()] = i;
              stack.push(i);
            }

            long ans = 0;

            // For each strength[i] as minimum, calculate sum.
            for (int i = 0; i < n; ++i) {
              final int l = left[i];
              final int r = right[i];
              final long leftSum = prefixOfPrefix[i] - prefixOfPrefix[Math.max(0, l)];
              final long rightSum = prefixOfPrefix[r] - prefixOfPrefix[i];
              final int leftLen = i - l;
              final int rightLen = r - i;
              ans += strength[i] * (rightSum * leftLen % MOD - leftSum * rightLen % MOD + MOD) % MOD;
              ans %= MOD;
            }

            return (int) ans;
          }
        }
    }


    /**
     * 解法 3 · 前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2281_sum_of_total_strength_of_wizards/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S107")
        public static class Solution {
            private static int mod = (int) 1e9 + 7;

            public int totalStrength(int[] nums) {
                int n = nums.length;
                long[] forward = new long[n];
                long[] backward = new long[n];
                long[] prefix = new long[n + 1];
                long[] suffix = new long[n + 1];
                forward[0] = prefix[1] = nums[0];
                backward[n - 1] = suffix[n - 1] = nums[n - 1];
                for (int i = 1; i < n; ++i) {
                    forward[i] = nums[i] + forward[i - 1];
                    prefix[i + 1] = prefix[i] + forward[i];
                }
                for (int i = n - 2; 0 <= i; --i) {
                    backward[i] = nums[i] + backward[i + 1];
                    suffix[i] = suffix[i + 1] + backward[i];
                }
                long res = 0;
                Deque<Integer> dq = new LinkedList<>();
                for (int i = 0; i < n; ++i) {
                    while (!dq.isEmpty() && nums[dq.peekLast()] >= nums[i]) {
                        int cur = dq.pollLast();
                        int prev = dq.isEmpty() ? -1 : dq.peekLast();
                        res =
                                (res
                                                + getSum(
                                                                nums, forward, prefix, backward, suffix,
                                                                prev, cur, i)
                                                        * nums[cur])
                                        % mod;
                    }
                    // 样例 1 中，观察本行执行后 dq 的变化（节选）  [0] → [0,1] → [2] → [2,3]。
                    dq.add(i);
                }
                while (!dq.isEmpty()) {
                    int cur = dq.pollLast();
                    int prev = dq.isEmpty() ? -1 : dq.peekLast();
                    res =
                            (res
                                            + getSum(nums, forward, prefix, backward, suffix, prev, cur, n)
                                                    * nums[cur])
                                    % mod;
                }
                return (int) res;
            }

            private long getSum(
                    int[] nums,
                    long[] forward,
                    long[] prefix,
                    long[] backward,
                    long[] suffix,
                    int prev,
                    int cur,
                    int next) {
                long sum = ((cur - prev) * (long) nums[cur] % mod) * (next - cur) % mod;
                long preSum = getPresum(backward, suffix, prev + 1, cur - 1, next - cur);
                long postSum = getPostsum(forward, prefix, cur + 1, next - 1, cur - prev);
                return (sum + preSum + postSum) % mod;
            }

            private long getPresum(long[] backward, long[] suffix, int from, int to, int m) {
                int n = backward.length;
                long cnt = to - from + 1L;
                return (suffix[from] - suffix[to + 1] - cnt * (to + 1 == n ? 0 : backward[to + 1]) % mod)
                        % mod
                        * m
                        % mod;
            }

            private long getPostsum(long[] forward, long[] prefix, int from, int to, int m) {
                long cnt = to - from + 1L;
                return (prefix[to + 1] - prefix[from] - cnt * (0 == from ? 0 : forward[from - 1]) % mod)
                        % mod
                        * m
                        % mod;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2281, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2281,\"name\":\"totalStrength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1,2]],\"expected\":44},{\"inputs\":[[5,4,6]],\"expected\":213}]}";
}
