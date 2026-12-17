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
 * LeetCode 2528 · 最大化城市的最小电量 / Maximize the Minimum Powered City · Hard
 * 配套笔记  ../LT_2528_二分查找_最大化城市的最小电量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,4,5,0],1,2] → 5
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1456
 * https://leetcode.cn/problems/maximize-the-minimum-powered-city/
 * 二分查找 + 差分数组 + 贪心、二分查找、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2528.Maximize%20the%20Minimum%20Powered%20City/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2528.%20Maximize%20the%20Minimum%20Powered%20City
 */
public class LT2528MaximizeTheMinimumPoweredCity {
    public long maxPower(int[] stations, int r, int k) {
        return new Method1.Solution().maxPower(stations, r, k);
    }

    public long maxPowerV2(int[] stations, int r, int k) {
        return new Method2.Solution().maxPower(stations, r, k);
    }

    /**
     * 解法 1 · 二分查找 + 差分数组 + 贪心
     * 一座电站覆盖半径 $r$ 内的城市，还可再新建至多 $k$ 座，目标是最大化“供电最少的那座城市”的电量。 $n≤ 10^5$，不能对每个 $k$ 的分配方案搜索。 最小电量对新建数量单调，故二分目标值 $x$。差分数组先算出每座城市的初始供电。检验时从左到右：当前城市不足 $x$ 则把缺口建在能覆盖它的最右侧，使后续城市尽量受益，并用差分数组记录这段增量。缺口超过剩余 $k$ 则 $x$ 不可行。
     * 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 为城市数量，而 M 我们固定取 2^{40}。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2528.Maximize%20the%20Minimum%20Powered%20City/README.md
     */
    public static class Method1 {
        public static class Solution {
            private long[] s;
            private long[] d;
            private int n;

            public long maxPower(int[] stations, int r, int k) {
                n = stations.length;
                d = new long[n + 1];
                s = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 left 的变化（节选）  0 → 0 → 1 → 2。
                    int left = Math.max(0, i - r), right = Math.min(i + r, n - 1);
                    d[left] += stations[i];
                    d[right + 1] -= stations[i];
                }
                s[0] = d[0];
                for (int i = 1; i < n + 1; ++i) {
                    s[i] = s[i - 1] + d[i];
                }
                long left = 0, right = 1l << 40;
                while (left < right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (left + right + 1) >>> 1;
                    if (check(mid, r, k)) {
                        left = mid;
                    } else {
                        right = mid - 1;
                    }
                }
                return left;
            }

            private boolean check(long x, int r, int k) {
                Arrays.fill(d, 0);
                long t = 0;
                for (int i = 0; i < n; ++i) {
                    t += d[i];
                    long dist = x - (s[i] + t);
                    if (dist > 0) {
                        if (k < dist) {
                            return false;
                        }
                        k -= dist;
                        int j = Math.min(i + r, n - 1);
                        int left = Math.max(0, j - r), right = Math.min(j + r, n - 1);
                        d[left] += dist;
                        d[right + 1] -= dist;
                        t += dist;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、双指针
     * 时间 O(n(\Sigma ／stations[i]／ + k))，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2528.%20Maximize%20the%20Minimum%20Powered%20City
     */
    public static class Method2 {
        public static class Solution {
          public long maxPower(int[] stations, int r, int k) {
            long left = Arrays.stream(stations).min().getAsInt();
            long right = Arrays.stream(stations).asLongStream().sum() + k + 1;

            while (left < right) {
              // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
              final long mid = (left + right) / 2;
              if (check(stations.clone(), r, k, mid))
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
              else
                // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            }

            return left - 1;
          }

          // Returns true if each city can have at least `minPower`.
          boolean check(int[] stations, int r, int additionalStations, long minPower) {
            final int n = stations.length;
            // Initilaize `power` as the 0-th city's power - stations[r].
            long power = 0;

            for (int i = 0; i < r; ++i)
              power += stations[i];

            for (int i = 0; i < n; ++i) {
              if (i + r < n)
                power += stations[i + r]; // `power` = sum(stations[i - r..i + r]).
              if (power < minPower) {
                final long requiredPower = minPower - power;
                // There're not enough stations to plant.
                if (requiredPower > additionalStations)
                  return false;
                // Greedily plant `requiredPower` power stations in the farthest place
                // to cover as many cities as possible.
                stations[Math.min(n - 1, i + r)] += requiredPower;
                additionalStations -= requiredPower;
                power += requiredPower;
              }
              if (i - r >= 0)
                power -= stations[i - r];
            }

            return true;
          }
        }
    }


    /**
     * 解法 3 · 前后缀
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2501_2600/s2528_maximize_the_minimum_powered_city/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private boolean canIBeTheMinimum(long[] power, long minimum, int k, int r) {
                int n = power.length;
                long[] extraPower = new long[n];
                for (int i = 0; i < n; i++) {
                    if (i > 0) {
                        extraPower[i] += extraPower[i - 1];
                    }
                    long curPower = power[i] + extraPower[i];
                    long req = minimum - curPower;
                    if (req <= 0) {
                        continue;
                    }
                    if (req > k) {
                        return false;
                    }
                    k -= (int) req;
                    extraPower[i] += (req);
                    if (i + 2 * r + 1 < n) {
                        extraPower[i + 2 * r + 1] -= (req);
                    }
                }
                return true;
            }

            private long[] calculatePowerArray(int[] stations, int r) {
                int n = stations.length;
                long[] preSum = new long[n];
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 st 的变化（节选）  -1 → 0 → 1 → 2。
                    int st = i - r;
                    int last = i + r + 1;
                    if (st < 0) {
                        st = 0;
                    }
                    preSum[st] += stations[i];
                    if (last < n) {
                        preSum[last] -= stations[i];
                    }
                }
                for (int i = 1; i < n; i++) {
                    preSum[i] += preSum[i - 1];
                }
                return preSum;
            }

            public long maxPower(int[] stations, int r, int k) {
                long min = 0;
                long sum = (long) Math.pow(10, 10) + (long) Math.pow(10, 9);
                long[] power = calculatePowerArray(stations, r);
                long ans = -1;
                while (min <= sum) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = (min + sum) >> 1;
                    if (canIBeTheMinimum(power, mid, k, r)) {
                        ans = mid;
                        min = mid + 1;
                    } else {
                        sum = mid - 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2528, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2528,\"name\":\"maxPower\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,4,5,0],1,2],\"expected\":5},{\"inputs\":[[4,4,4,4],0,3],\"expected\":4}]}";
}
