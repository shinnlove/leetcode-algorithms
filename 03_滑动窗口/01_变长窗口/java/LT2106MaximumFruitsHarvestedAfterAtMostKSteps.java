package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2106 · 摘水果 / Maximum Fruits Harvested After at Most K Steps · Hard
 * 配套笔记  ../LT_2106_滑动窗口_摘水果.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,8],[6,3],[8,6]],5,4] → 9
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1487
 * https://leetcode.cn/problems/maximum-fruits-harvested-after-at-most-k-steps/
 * 双指针、前缀和、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2106.Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2106.%20Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/271/d/2106.md
 */
public class LT2106MaximumFruitsHarvestedAfterAtMostKSteps {
    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        return new Method1.Solution().maxTotalFruits(fruits, startPos, k);
    }

    public int maxTotalFruitsV2(int[][] fruits, int startPos, int k) {
        return new Method2.Solution().maxTotalFruits(fruits, startPos, k);
    }

    public int maxTotalFruitsV3(int[][] fruits, int startPos, int k) {
        return new Method3.Solution().maxTotalFruits(fruits, startPos, k);
    }

    /**
     * 解法 1 · 双指针
     * 水果位置有序，最优路线必是某一闭区间 $[l,r]$：先走到较近端再折返覆盖另一端，步数为 $r-l+min(|startPos-l|,|r-startPos|)$。若枚举全部端点再求和，区间数为 $O(n^2)$，在 $n≤ 10^5$ 时不可行。 固定右端 $r$ 并将左端右移时，该步数单调不增，因此可用双指针找到所有步数不超过 $k$ 的最大窗口，窗口内水果量和随指针增减维护。 为此用 $i$、 $j$ 扫描 $fruits$，累加 $s$，当区间步数超过 $k$ 时右移 $i$ 并减去左侧水果，同时记录 $s$ 的最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2106.Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxTotalFruits(int[][] fruits, int startPos, int k) {
                int ans = 0, s = 0;
                for (int i = 0, j = 0; j < fruits.length; ++j) {
                    int pj = fruits[j][0], fj = fruits[j][1];
                    // 1. 本轮对 s 的贡献是 fj。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += fj;
                    while (i <= j
                        && pj - fruits[i][0]
                                + Math.min(Math.abs(startPos - fruits[i][0]), Math.abs(startPos - pj))
                            > k) {
                        s -= fruits[i++][1];
                    }
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2106.%20Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps
     */
    public static class Method2 {
        public static class Solution {
          public int maxTotalFruits(int[][] fruits, int startPos, int k) {
            final int maxRight = Math.max(startPos, fruits[fruits.length - 1][0]);
            int ans = 0;
            int[] amounts = new int[1 + maxRight];
            int[] prefix = new int[2 + maxRight];

            for (int[] f : fruits)
              amounts[f[0]] = f[1];

            for (int i = 0; i + 1 < prefix.length; ++i)
              prefix[i + 1] = prefix[i] + amounts[i];

            // Go right first.
            final int maxRightSteps = Math.min(maxRight - startPos, k);
            for (int rightSteps = 0; rightSteps <= maxRightSteps; ++rightSteps) {
              final int leftSteps = Math.max(0, k - 2 * rightSteps); // Turn left
              // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, getFruits(startPos, maxRight, leftSteps, rightSteps, prefix));
            }

            // Go left first.
            final int maxLeftSteps = Math.min(startPos, k);
            for (int leftSteps = 0; leftSteps <= maxLeftSteps; ++leftSteps) {
              final int rightSteps = Math.max(0, k - 2 * leftSteps); // Turn right
              ans = Math.max(ans, getFruits(startPos, maxRight, leftSteps, rightSteps, prefix));
            }

            return ans;
          }

          private int getFruits(int startPos, int maxRight, int leftSteps, int rightSteps, int[] prefix) {
            final int l = Math.max(0, startPos - leftSteps);
            final int r = Math.min(maxRight, startPos + rightSteps);
            return prefix[r + 1] - prefix[l];
          }
        }
    }

    /**
     * 解法 3 · 二分查找
     * 由于只能一步步地走，我们移动的范围必然是一段连续的区间。我们可以枚举区间的右端点，也就是往右最远摘的水果。 如果反复左右移动，会白白浪费移动次数，所以最优方案要么先向右再向左，要么先向左再向右（或者向一个方向走到底）。 设向左走最远可以到达 $fruits[left][0]$，其中 $left$ 是最小的满足 $$ fruits[left][0]≥ startPos-k $$ 的下标。 枚举区间的右端点 $right$，也就是往右最远摘的水果为 $fruits[right]$。当 $right$ 增大时，$left$ 要么不变，要么增大，因此可以用 滑动窗口【基础算法精讲 03】解决。
     * n 个已排序水果位置。枚举端点并二分另一端，加前缀和，总 O(n log n) 时间、O(n) 空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/271/d/2106.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxTotalFruits(int[][] fruits, int startPos, int k) {
                int n = fruits.length;
                int left = lowerBound(fruits, startPos - k); // 向左最远能到 fruits[left][0]

                int right = left;
                // 从 fruits[left][0] 到 startPos 的水果数
                int s = 0;
                for (; right < n && fruits[right][0] <= startPos; right++) {
                    // 1. 本轮对 s 的贡献是 fruits[right][1]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += fruits[right][1]; 
                }

                int ans = s;
                // 枚举最右走到 fruits[right][0]
                for (; right < n && fruits[right][0] <= startPos + k; right++) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  11 → 9。
                    s += fruits[right][1];
                    while (fruits[right][0] * 2 - fruits[left][0] - startPos > k &&
                           fruits[right][0] - fruits[left][0] * 2 + startPos > k) {
                        s -= fruits[left][1]; // fruits[left][0] 太远了
                        left++;
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, s); // 更新答案最大值
                }
                return ans;
            }

            // 见 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(int[][] fruits, int target) {
                int left = -1;
                int right = fruits.length; // 开区间 (left, right)
                while (left + 1 < right) { // 开区间不为空
                    // 循环不变量：
                    // fruits[left][0] < target
                    // fruits[right][0] >= target
                    int mid = left + (right - left) / 2;
                    if (fruits[mid][0] < target) {
                        left = mid; // 范围缩小到 (mid, right)
                    } else {
                        right = mid; // 范围缩小到 (left, mid)
                    }
                }
                return right;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2106, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2106,\"name\":\"maxTotalFruits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,8],[6,3],[8,6]],5,4],\"expected\":9},{\"inputs\":[[[0,9],[4,1],[5,7],[6,2],[7,4],[10,9]],5,4],\"expected\":14},{\"inputs\":[[[0,3],[6,4],[8,5]],3,2],\"expected\":0}]}";
}
