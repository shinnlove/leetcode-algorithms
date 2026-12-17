package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;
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
 * LeetCode 1691 · 堆叠长方体的最大高度 / Maximum Height by Stacking Cuboids  · Hard
 * 配套笔记  ../LT_1691_动态规划_堆叠长方体的最大高度.md
 * 手算样例 1（参数列表 → 参考结果）  [[[50,45,20],[95,37,53],[45,23,12]]] → 190
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1047
 * https://leetcode.cn/problems/maximum-height-by-stacking-cuboids/
 * 排序 + 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1691.Maximum%20Height%20by%20Stacking%20Cuboids/README.md
 */
public class LT1691MaximumHeightByStackingCuboids {
    public int maxHeight(int[][] cuboids) {
        return new Method1.Solution().maxHeight(cuboids);
    }

    /**
     * 解法 1 · 排序 + 动态规划
     * 可旋转长方体，堆叠要求三维都不超过下方。把每条棱排序成「长 $≤$ 宽 $≤$ 高」后，合法堆叠高度最大，再对长方体整体排序。 $n$ 很小，用 $f[i]$ 表示以 $i$ 为底的最大高度，枚举可放在其上的 $j$（宽、高也不超过），转移 $f[i]=max f[j]+h_i$。 根据题目描述，长方体 $j$ 能够放在长方体 $i$ 上，当且仅当长方体 $j$ 的“长、宽、高”分别小于等于长方体 $i$ 的“长、宽、高”。 本题允许我们旋转长方体，意味着我们可以选择长方体的任意一边作为长方体的“高”。对于任意一种合法的堆叠，如果我们把里面每个长方体都旋转至“长 <= 宽 <= 高”，堆叠仍然是合法的，并且能够保证堆叠的高度最大化。 因此，我们可以把所有长方体的边长进行排序，使得每个长方体满足“长 <= 宽 <= 高”。然后将每个长方体升序排列。 接下来，我们可以使用动态规划的方法求解本题。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为长方体的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1691.Maximum%20Height%20by%20Stacking%20Cuboids/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxHeight(int[][] cuboids) {
                // 可旋转长方体，堆叠要求三维都不超过下方。把每条棱排序成「长 \le 宽 \le 高」后，合法堆叠高度最大，再对长方体整体排序。 n 很小，用 f[i] 表示以 i 为底的最大高度，枚举可放在其上的 j（宽、高也不超过），转移 f[i]=\max f[j]+h_i。
                for (int[] c : cuboids) {
                    // 1. 直接重排 c 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(c);
                }
                Arrays.sort(cuboids,
                    (a, b) -> a[0] == b[0] ? (a[1] == b[1] ? a[2] - b[2] : a[1] - b[1]) : a[0] - b[0]);
                int n = cuboids.length;
                int[] f = new int[n];
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (cuboids[j][1] <= cuboids[i][1] && cuboids[j][2] <= cuboids[i][2]) {
                            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.max(f[i], f[j]);
                        }
                    }
                    f[i] += cuboids[i][2];
                }
                return Arrays.stream(f).max().getAsInt();
            }
        }
    }


    /**
     * 解法 2 · 动态规划、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1691_maximum_height_by_stacking_cuboids/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxHeight(int[][] arr) {
                for (int[] a : arr) {
                    // 1. 直接重排 a 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    Arrays.sort(a);
                }
                Arrays.sort(
                        arr,
                        (a, b) -> {
                            if (a[0] != b[0]) {
                                return Integer.compare(a[0], b[0]);
                            } else if (a[1] != b[1]) {
                                return Integer.compare(a[1], b[1]);
                            }
                            return Integer.compare(a[2], b[2]);
                        });
                int ans = 0;
                int[] dp = new int[arr.length];
                for (int i = 0; i < arr.length; i++) {
                    dp[i] = arr[i][2];
                    for (int j = 0; j < i; j++) {
                        if (arr[i][0] >= arr[j][0] && arr[i][1] >= arr[j][1] && arr[i][2] >= arr[j][2]) {
                            // 2. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            dp[i] = Math.max(dp[i], arr[i][2] + dp[j]);
                        }
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, dp[i]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1691, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1691,\"name\":\"maxHeight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[50,45,20],[95,37,53],[45,23,12]]],\"expected\":190},{\"inputs\":[[[38,25,45],[76,35,3]]],\"expected\":76},{\"inputs\":[[[7,11,17],[7,17,11],[11,7,17],[11,17,7],[17,7,11],[17,11,7]]],\"expected\":102}]}";
}
