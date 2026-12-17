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
 * LeetCode 1423 · 可获得的最大点数 / Maximum Points You Can Obtain from Cards · Medium
 * 配套笔记  ../LT_1423_滑动窗口_可获得的最大点数.md
 * 取两端转为留下长度 n-k 的最小中间窗口。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,1],3] → 12
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #338
 * https://leetcode.cn/problems/maximum-points-you-can-obtain-from-cards/
 * 滑动窗口、Prefix & 后缀 Sums、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1423.Maximum%20Points%20You%20Can%20Obtain%20from%20Cards/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-points-you-can-obtain-from-cards.md
 */
public class LT1423MaximumPointsYouCanObtainFromCards {
    public int maxScore(int[] cardPoints, int k) {
        return new Method1.Solution().maxScore(cardPoints, k);
    }

    public int maxScoreV2(int[] cardPoints, int k) {
        return new Method2.Solution().maxScore(cardPoints, k);
    }

    public int maxScoreV3(int[] cardPoints, int k) {
        return new Method3.Solution().maxScore(cardPoints, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 每次只能从两端取牌，共取 $k$ 张，等价于左边取 $i$ 张、右边取 $k-i$ 张。 $n≤ 10^5$，不能对每个 $i$ 重新求和。 先取右端 $k$ 张作为窗口，再依次用左端一张替换窗口最左的那张右端牌，线性更新和并取最大。 我们可以用一个长度为 $k$ 的滑动窗口来模拟这个过程。 初始时我们将窗口放在数组的末尾，即索引为 $n-k$ 到索引 $n-1$ 的这 $k$ 个位置，窗口内卡牌的点数之和记为 $s$，初始答案 $ans$ 的值也为 $s$。这其实是从数组的开头拿走 $0$ 张卡牌的情况。 接下来，我们考虑从数组的开头依次拿 $1, 2, ..., k$ 张卡牌的情况，假设取到的卡牌为 $cardPoints[i]$，那么我们将其加入 $s$，由于窗口的长度限制为 $k$，我们需要将 $cardPoints[n-k+i]$ 从 $s$ 中减去，这样我们就可以计算出拿到的 $k$ 张卡牌的点数之和，更新答案 $ans$。
     * 时间复杂度 O(k)，空间复杂度 O(1)。其中 k 给题目中给出的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1423.Maximum%20Points%20You%20Can%20Obtain%20from%20Cards/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxScore(int[] cardPoints, int k) {
                // 每次只能从两端取牌，共取 k 张，等价于左边取 i 张、右边取 k-i 张。 n\le 10^5，不能对每个 i 重新求和。 先取右端 k 张作为窗口，再依次用左端一张替换窗口最左的那张右端牌，线性更新和并取最大。
                int s = 0, n = cardPoints.length;
                for (int i = n - k; i < n; ++i) {
                    // 1. 本轮对 s 的贡献是 cardPoints[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += cardPoints[i];
                }
                int ans = s;
                for (int i = 0; i < k; ++i) {
                    s += cardPoints[i] - cardPoints[n - k + i];
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Prefix & 后缀 Sums
     * Instead of recomputing sums for each split, we precompute prefix sums (sums from the left) and suffix sums (sums from the right). Then for any split, we can get the total in constant time by combining the appropriate prefix and suffix values.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-points-you-can-obtain-from-cards.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxScore(int[] cardPoints, int k) {
                int n = cardPoints.length;

                int[] prefix = new int[n + 1];
                for (int i = 0; i < n; i++) {
                    prefix[i + 1] = prefix[i] + cardPoints[i];
                }

                int[] suffix = new int[n + 1];
                for (int i = n - 1; i >= 0; i--) {
                    suffix[i] = suffix[i + 1] + cardPoints[i];
                }

                int res = 0;
                for (int left = 0; left <= k; left++) {
                    int right = k - left;
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, prefix[left] + suffix[n - right]);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * Since we can only take cards from the beginning or end, any valid selection forms two contiguous segments: one from the left and one from the right, totaling `k` cards. We can try all possible splits: take `0` from left and `k` from right, take `1` from left and `k-1` from right, and so on.
     * 时间: O(k ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-points-you-can-obtain-from-cards.md
     */
    public static class Method3 {
        public static class Solution {
            public int maxScore(int[] cardPoints, int k) {
                int n = cardPoints.length;
                int res = 0;

                for (int left = 0; left <= k; left++) {
                    int leftSum = 0;
                    for (int i = 0; i < left; i++) {
                        leftSum += cardPoints[i];
                    }

                    int rightSum = 0;
                    for (int i = n - (k - left); i < n; i++) {
                        // 1. 样例 1 中，观察本行执行后 rightSum 的变化（节选）  5 → 11 → 12 → 6。
                        rightSum += cardPoints[i];
                    }

                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, leftSum + rightSum);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1423, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1423,\"name\":\"maxScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,1],3],\"expected\":12},{\"inputs\":[[2,2,2],2],\"expected\":4},{\"inputs\":[[9,7,7,9,7,7,9],7],\"expected\":55}]}";
}
