package com.shinnlove.springall.algorithm.leetcode.heap_09.simulation;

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
 * LeetCode 1046 · 最后一块石头的重量 / Last Stone Weight · Easy
 * 配套笔记  ../LT_1046_堆与TopK_最后一块石头的重量.md
 * 每轮取最大两块石头再放回差值。
 * 手算样例 1（参数列表 → 参考结果）  [[2,7,4,1,8,1]] → 1
 * 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
 * 09_堆与TopK / 05_优先队列模拟 · 全局 #438
 * https://leetcode.cn/problems/last-stone-weight/
 * 优先队列（大根堆）、排序、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1046.Last%20Stone%20Weight/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md
 */
public class LT1046LastStoneWeight {
    public int lastStoneWeight(int[] stones) {
        return new Method1.Solution().lastStoneWeight(stones);
    }

    public int lastStoneWeightV2(int[] stones) {
        return new Method2.Solution().lastStoneWeight(stones);
    }

    public int lastStoneWeightV3(int[] stones) {
        return new Method3.Solution().lastStoneWeight(stones);
    }

    /**
     * 解法 1 · 优先队列（大根堆）
     * 每次取最重的两块相撞， $n$ 不大但若每次扫描找最大则重复比较。优先队列能在对数时间内取出当前最大。 把所有重量取负后放入小根堆以模拟大根堆。弹出两个值 $y≥ x$，若不等则把 $y-x$ 压回，直到不足两块。 堆空返回 $0$，否则返回堆顶的相反数。 我们将数组 `stones` 所有元素放入大根堆，然后执行循环操作，每次弹出两个元素 $y$ 和 $x$，如果 $x \neq y$，将 $y - x$ 放入大根堆。当堆元素个数小于 $2$ 时，退出循环。 最后如果存在堆顶元素，则将其返回，否则返回 $0$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 stones 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1046.Last%20Stone%20Weight/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int lastStoneWeight(int[] stones) {
                PriorityQueue<Integer> q = new PriorityQueue<>((a, b) -> b - a);
                for (int x : stones) {
                    // 样例 1 中，观察本行执行后 q 的变化（节选）  [2] → [7,2] → [7,2,4] → [7,2,4,1]。
                    q.offer(x);
                }
                while (q.size() > 1) {
                    int y = q.poll();
                    int x = q.poll();
                    if (x != y) {
                        q.offer(y - x);
                    }
                }
                return q.isEmpty() ? 0 : q.poll();
            }
        }
    }

    /**
     * 解法 2 · 排序
     * You always need to smash the two heaviest stones together. A simple way to ensure this is: 1. Sort the list of stones so the heaviest stones are at the end. 2. Remove the last two stones (the largest values). 3. Smash them: - If they are equal → both disappear. - If they are different → the difference becomes a new stone. 4. Insert the new stone (if any) back into the list. 5. Repeat until at most one stone remains. Sorting…
     * 时间: O(n ^ 2 log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md
     */
    public static class Method2 {
        public static class Solution {
            public int lastStoneWeight(int[] stones) {
                List<Integer> stoneList = new ArrayList<>();
                for (int stone : stones) {
                    // 样例 1 中，观察本行执行后 stoneList 的变化（节选）  [2] → [2,7] → [2,7,4] → [2,7,4,1]。
                    stoneList.add(stone);
                }

                while (stoneList.size() > 1) {
                    Collections.sort(stoneList);
                    int cur = stoneList.remove(stoneList.size() - 1) -
                              stoneList.remove(stoneList.size() - 1);
                    if (cur != 0) {
                        stoneList.add(cur);
                    }
                }

                return stoneList.isEmpty() ? 0 : stoneList.get(0);
            }
        }
    }

    /**
     * 解法 3 · 二分查找
     * We always smash the two heaviest stones. If we keep the stones in sorted order, the two heaviest are at the end of the array, so we can pick them easily. After smashing: - We remove the two heaviest stones. - If they are different, their difference becomes a new stone. - To keep the array sorted, we need to insert this new stone at the correct position. Instead of scanning linearly to find the position, we use binary search…
     * 时间: O(n ^ 2) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md
     */
    public static class Method3 {
        public static class Solution {
            public int lastStoneWeight(int[] stones) {
                // 1. 先使 stones 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(stones);
                int n = stones.length;

                while (n > 1) {
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  1 → 2 → 1 → 0。
                    int cur = stones[n - 1] - stones[n - 2];
                    n -= 2;
                    if (cur > 0) {
                        int l = 0, r = n;
                        while (l < r) {
                            int mid = (l + r) / 2;
                            if (stones[mid] < cur) {
                                l = mid + 1;
                            } else {
                                r = mid;
                            }
                        }
                        int pos = l;
                        n++;
                        stones = Arrays.copyOf(stones, n);
                        for (int i = n - 1; i > pos; i--) {
                            stones[i] = stones[i - 1];
                        }
                        stones[pos] = cur;
                    }
                }
                return n > 0 ? stones[0] : 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1046, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1046,\"name\":\"lastStoneWeight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,7,4,1,8,1]],\"expected\":1},{\"inputs\":[[1]],\"expected\":1}]}";
}
