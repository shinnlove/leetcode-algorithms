package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 950 · 按递增顺序显示卡牌 / Reveal Cards In Increasing Order · Medium
 * 配套笔记  ../LT_0950_栈与队列_按递增顺序显示卡牌.md
 * 手算样例 1（参数列表 → 参考结果）  [[17,13,11,2,3,5,7]] → [2,13,3,11,5,17,7]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1260
 * https://leetcode.cn/problems/reveal-cards-in-increasing-order/
 * 队列模拟、模拟 Using 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0950.Reveal%20Cards%20In%20Increasing%20Order/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reveal-cards-in-increasing-order.md
 */
public class LT0950RevealCardsInIncreasingOrder {
    public int[] deckRevealedIncreasing(int[] deck) {
        return new Method1.Solution().deckRevealedIncreasing(deck);
    }

    public int[] deckRevealedIncreasingV2(int[] deck) {
        return new Method2.Solution().deckRevealedIncreasing(deck);
    }

    /**
     * 解法 1 · 队列模拟
     * 揭示过程是“取出队首、把新队首放到队尾”。正向模拟需要知道初始排列，而目标是递增揭示。把过程反过来：对已排序的牌从大到小，先把当前队尾转到队首（若队列非空），再把该牌插入队首，即得到初始牌序。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 deck 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0950.Reveal%20Cards%20In%20Increasing%20Order/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] deckRevealedIncreasing(int[] deck) {
                Deque<Integer> q = new ArrayDeque<>();
                // 直接重排 deck 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(deck);
                int n = deck.length;
                for (int i = n - 1; i >= 0; --i) {
                    if (!q.isEmpty()) {
                        q.offerFirst(q.pollLast());
                    }
                    q.offerFirst(deck[i]);
                }
                int[] ans = new int[n];
                for (int i = n - 1; i >= 0; --i) {
                    ans[i] = q.pollLast();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 模拟 Using 双指针
     * Instead of using a queue or deque, we can simulate the assignment directly on the result array. We track which positions are still empty and use a skip flag to alternate between placing a card and skipping a position (mirroring the reveal process). This approach uses constant extra space beyond the result array.
     * 时间: O(n log n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reveal-cards-in-increasing-order.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] deckRevealedIncreasing(int[] deck) {
                int n = deck.length;
                int[] res = new int[n];
                Arrays.fill(res, 0);
                boolean skip = false;
                int deckIndex = 0, i = 0;

                // 1. 先把 deck 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(deck);

                while (deckIndex < n) {
                    if (res[i] == 0) {
                        if (!skip) {
                            res[i] = deck[deckIndex++];
                        }
                        // 2. 样例 1 中，观察本行执行后 skip 的变化（节选）  true → false → true → false。
                        skip = !skip;
                    }
                    i = (i + 1) % n;
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · 模拟 Using Queue - I
     * The reveal process takes the top card, then moves the next card to the bottom. To arrange cards so they reveal in increasing order, we simulate this process in reverse by tracking positions. We use a queue of indices representing available positions. As we assign sorted values in order, each assignment follows the reveal pattern: take the front index, then rotate the next index to the back.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reveal-cards-in-increasing-order.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] deckRevealedIncreasing(int[] deck) {
                // 1. 直接重排 deck 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(deck);
                int n = deck.length;
                int[] res = new int[n];
                Queue<Integer> q = new LinkedList<>();

                for (int i = 0; i < n; i++) {
                    // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。
                    q.offer(i);
                }

                for (int num : deck) {
                    int i = q.poll();
                    res[i] = num;
                    if (!q.isEmpty()) {
                        q.offer(q.poll());
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(950, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":950,\"name\":\"deckRevealedIncreasing\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[17,13,11,2,3,5,7]],\"expected\":[2,13,3,11,5,17,7]}]}";
}
