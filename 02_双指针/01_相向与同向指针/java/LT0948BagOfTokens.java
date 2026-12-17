package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 948 · 令牌放置 / Bag of Tokens · Medium
 * 配套笔记  ../LT_0948_双指针_令牌放置.md
 * 手算样例 1（参数列表 → 参考结果）  [[100],50] → 0
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #870
 * https://leetcode.cn/problems/bag-of-tokens/
 * 贪心 + 排序 + 双指针、BFS、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0948.Bag%20of%20Tokens/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/948.%20Bag%20of%20Tokens
 */
public class LT0948BagOfTokens {
    public int bagOfTokensScore(int[] tokens, int power) {
        return new Method1.Solution().bagOfTokensScore(tokens, power);
    }

    public int bagOfTokensScoreV2(int[] tokens, int power) {
        return new Method2.Solution().bagOfTokensScore(tokens, power);
    }

    /**
     * 解法 1 · 贪心 + 排序 + 双指针
     * 小令牌换分、大令牌换能量，求过程中分数最大值。应花最少能量换分、在必要时用分换回最多能量。排序后左指针买最便宜的，能量不够且仍有分时右指针卖掉最贵的，并持续记录分数峰值。 令牌的使用方法有两种，一种是消耗能量得到分数，一种是消耗分数得到能量。显然，我们应该消耗尽可能少的能量来得到尽可能多的分数。 因此，我们可以将令牌按照消耗能量的多少进行排序，然后使用双指针，一个指针从左向右遍历，一个指针从右向左遍历，每次遍历都尽可能地消耗能量得到分数，然后更新最大分数。如果当前能量不足以消耗当前令牌，那么我们就尝试使用分数来消耗当前令牌，如果分数不足以消耗当前令牌，那么我们就停止遍历。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是令牌的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0948.Bag%20of%20Tokens/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int bagOfTokensScore(int[] tokens, int power) {
                // 小令牌换分、大令牌换能量，求过程中分数最大值。应花最少能量换分、在必要时用分换回最多能量。排序后左指针买最便宜的，能量不够且仍有分时右指针卖掉最贵的，并持续记录分数峰值。
                // 1. 先把 tokens 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(tokens);
                int ans = 0, score = 0;
                for (int i = 0, j = tokens.length - 1; i <= j;) {
                    if (power >= tokens[i]) {
                        power -= tokens[i++];
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, ++score);
                    } else if (score > 0) {
                        power += tokens[j--];
                        --score;
                    } else {
                        break;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS、排序
     * 时间 O(sort)，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/948.%20Bag%20of%20Tokens
     */
    public static class Method2 {
        public static class Solution {
          public int bagOfTokensScore(int[] tokens, int power) {
            int ans = 0;
            int score = 0;
            int i = 0;                 // the index of the smallest token
            int j = tokens.length - 1; // the index of the largest token

            // 1. 先把 tokens 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
            Arrays.sort(tokens);

            while (i <= j && (power >= tokens[i] || score > 0)) {
              while (i <= j && power >= tokens[i]) {
                // Play the smallest face up.
                power -= tokens[i++];
                ++score;
              }
              // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, score);
              if (i <= j && score > 0) {
                // Play the largest face down.
                power += tokens[j--];
                --score;
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(948, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":948,\"name\":\"bagOfTokensScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[100],50],\"expected\":0},{\"inputs\":[[200,100],150],\"expected\":1},{\"inputs\":[[100,200,300,400],200],\"expected\":2}]}";
}
