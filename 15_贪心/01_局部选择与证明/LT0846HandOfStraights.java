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
 * LeetCode 846 · 一手顺子 / Hand of Straights · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #520
 * https://leetcode.cn/problems/hand-of-straights/
 * 哈希表 + 排序、有序集合、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0846.Hand%20of%20Straights/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/hand-of-straights.md
 */
public class LT0846HandOfStraights {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        return new Method1.Solution().isNStraightHand(hand, groupSize);
    }

    public boolean isNStraightHandV2(int[] hand, int groupSize) {
        return new Method2.Solution().isNStraightHand(hand, groupSize);
    }

    public boolean isNStraightHandV3(int[] hand, int groupSize) {
        return new Method3.Solution().isNStraightHand(hand, groupSize);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 把手牌分成若干长度为 $groupSize$ 的连续组。张数不能整除则失败。 $n≤ 10^4$，应从最小牌开始贪心取组。 计数后按牌面排序，每张仍剩余的牌作为一组起点，连续 $groupSize$ 张各减一，缺牌则失败。 我们首先判断数组 $hand$ 的长度是否能被 $groupSize$ 整除，如果不能整除，说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，直接返回 $false$。 接下来，我们用一个哈希表 $cnt$ 统计数组 $hand$ 中每个数字出现的次数，然后对数组 $hand$ 进行排序。 然后，我们遍历排序后的数组 $hand$，对于每个数字 $x$，如果 $cnt[x]$ 不为 $0$，我们枚举 $x$ 到 $x+groupSize-1$ 的每个数字 $y$，如果 $cnt[y]$ 为 $0$，说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，直接返回 $false$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 hand 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0846.Hand%20of%20Straights/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isNStraightHand(int[] hand, int groupSize) {
                // 把手牌分成若干长度为 groupSize 的连续组。张数不能整除则失败。 n\le 10^4，应从最小牌开始贪心取组。 计数后按牌面排序，每张仍剩余的牌作为一组起点，连续 groupSize 张各减一，缺牌则失败。
                if (hand.length % groupSize != 0) {
                    return false;
                }
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(hand);
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : hand) {
                    cnt.merge(x, 1, Integer::sum);
                }
                for (int x : hand) {
                    if (cnt.getOrDefault(x, 0) > 0) {
                        for (int y = x; y < x + groupSize; ++y) {
                            if (cnt.merge(y, -1, Integer::sum) < 0) {
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 有序集合
     * 排序整副手牌会扫到计数已为 $0$ 的牌。用有序映射直接取当前最小键作为下一组起点，缺键或减完后删除即可。 逻辑与方法一相同，只是用有序集合保证每次取出的都是剩余牌中的最小值。 与方法一类似，我们首先判断数组 $hand$ 的长度是否能被 $groupSize$ 整除，如果不能整除，说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，直接返回 $false$。 接下来，我们用一个有序集合 $sd$ 统计数组 $hand$ 中每个数字出现的次数。 然后，我们循环取出有序集合中的最小值 $x$，然后枚举 $x$ 到 $x+groupSize-1$ 的每个数字 $y$，如果这些数字在有序集合中出现的次数都不为 $0$，则我们将这些数字的出现次数减 $1$，如果出现次数减 $1$ 后为 $0$，则将该数字从有序集合中删除，否则说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，返回 $false$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 hand 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0846.Hand%20of%20Straights/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isNStraightHand(int[] hand, int groupSize) {
                // 排序整副手牌会扫到计数已为 0 的牌。用有序映射直接取当前最小键作为下一组起点，缺键或减完后删除即可。 逻辑与方法一相同，只是用有序集合保证每次取出的都是剩余牌中的最小值。
                if (hand.length % groupSize != 0) {
                    return false;
                }
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                for (int x : hand) {
                    tm.merge(x, 1, Integer::sum);
                }
                while (!tm.isEmpty()) {
                    int x = tm.firstKey();
                    for (int y = x; y < x + groupSize; ++y) {
                        int t = tm.merge(y, -1, Integer::sum);
                        if (t < 0) {
                            return false;
                        }
                        if (t == 0) {
                            tm.remove(y);
                        }
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 堆
     * We need to split the cards into groups of size `groupSize`, where each group is made of consecutive numbers, and every card is used exactly once. A good strategy is to always start building a group from the smallest card value that is still available. If we can always extend that smallest value into a full consecutive group, then the hand is valid. To do this efficiently: - we store frequencies of each card in a map `count`…
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/hand-of-straights.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean isNStraightHand(int[] hand, int groupSize) {
                if (hand.length % groupSize != 0)
                    return false;

                Map<Integer, Integer> count = new HashMap<>();
                for (int n : hand)
                    count.put(n, 1 + count.getOrDefault(n, 0));

                PriorityQueue<Integer> minH = new PriorityQueue<>(count.keySet());
                while (!minH.isEmpty()) {
                    int first = minH.peek();
                    for (int i = first; i < first + groupSize; i++) {
                        if (!count.containsKey(i))
                            return false;
                        count.put(i, count.get(i) - 1);
                        if (count.get(i) == 0) {
                            if (i != minH.peek())
                                return false;
                            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                            minH.poll();
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(846, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":846,\"name\":\"isNStraightHand\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,6,2,3,4,7,8],3],\"expected\":true},{\"inputs\":[[1,2,3,4,5],4],\"expected\":false}]}";
}
