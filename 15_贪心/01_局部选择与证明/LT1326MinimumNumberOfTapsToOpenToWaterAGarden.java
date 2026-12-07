package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1326 · 灌溉花园的最少水龙头数目 / Minimum Number of Taps to Open to Water a Garden · Hard
 * 15_贪心 / 01_局部选择与证明 · 全局 #719
 * https://leetcode.cn/problems/minimum-number-of-taps-to-open-to-water-a-garden/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1326.Minimum%20Number%20of%20Taps%20to%20Open%20to%20Water%20a%20Garden/README.md
 */
public class LT1326MinimumNumberOfTapsToOpenToWaterAGarden {
    public int minTaps(int n, int[] ranges) {
        return new Method1.Solution().minTaps(n, ranges);
    }

    /**
     * 解法 1 · 贪心
     * 每个水龙头覆盖一段 $[i-r_i,i+r_i]$，要覆盖 $[0,n]$ 的最少个数。枚举子集， $n ≤ 10^4$ 不可行。覆盖同一左端点时，右端更远者更优，问题与跳跃游戏相同：把每个区间改写成「从左端能跳到的最远右端」 $last[l]$。 再沿位置推进，维护当前能到的最远 $mx$ 与上一段终点 $pre$；走到 $pre$ 就新开一个水龙头。若某点 $mx ≤ i$，则无法覆盖。 我们注意到，对于所有能覆盖某个左端点的水龙头，选择能覆盖最远右端点的那个水龙头是最优的。 因此，我们可以先预处理数组 $ranges$，对于第 $i$ 个水龙头，它能覆盖的左端点 $l = max(0, i - ranges[i])$，右端点 $r = i + ranges[i]$，我们算出所有能覆盖左端点 $l$ 的水龙头中，右端点最大的那个位置，记录在数组 $last[i]$ 中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为花园的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1326.Minimum%20Number%20of%20Taps%20to%20Open%20to%20Water%20a%20Garden/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minTaps(int n, int[] ranges) {
                // 每个水龙头覆盖一段 [i-r_i,i+r_i]，要覆盖 [0,n] 的最少个数。枚举子集， n \le 10^4 不可行。覆盖同一左端点时，右端更远者更优，问题与跳跃游戏相同：把每个区间改写成「从左端能跳到的最远右端」 last[l]。 再沿位置推进，维护当前能到的最远 mx 与上一段终点 pre；走到 pre 就新开一个水龙头。若某点 mx \le i，则无法覆盖。
                int[] last = new int[n + 1];
                for (int i = 0; i < n + 1; ++i) {
                    int l = Math.max(0, i - ranges[i]), r = i + ranges[i];
                    last[l] = Math.max(last[l], r);
                }
                int ans = 0, mx = 0, pre = 0;
                for (int i = 0; i < n; ++i) {
                    mx = Math.max(mx, last[i]);
                    if (mx <= i) {
                        return -1;
                    }
                    if (pre == i) {
                        ++ans;
                        pre = mx;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划
     * 完整实现位于本题的 Java 文件。返回处 `return amount` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1326_minimum_number_of_taps_to_open_to_water_a_garden/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minTaps(int n, int[] ranges) {
                if (n == 0 || ranges.length == 0) {
                    return n == 0 ? 0 : -1;
                }
                int[] dp = new int[n + 1];

                int nxtLargest = 0;
                int current = 0;
                int amount = 0;
                for (int i = 0; i < ranges.length; i++) {
                    if (ranges[i] > 0) {
                        int ind = Math.max(0, i - ranges[i]);
                        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                        dp[ind] = Math.max(dp[ind], i + ranges[i]);
                    }
                }
                for (int i = 0; i <= n; i++) {
                    nxtLargest = Math.max(nxtLargest, dp[i]);
                    if (i == current && i < n) {
                        current = nxtLargest;
                        amount++;
                    }
                    if (current < i) {
                        return -1;
                    }
                }
                return amount;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1326, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1326,\"name\":\"minTaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,[3,4,1,1,0,0]],\"expected\":1},{\"inputs\":[3,[0,0,0,0]],\"expected\":-1}]}";
}
