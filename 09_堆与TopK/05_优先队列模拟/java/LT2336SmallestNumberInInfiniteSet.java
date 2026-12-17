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
 * LeetCode 2336 · 无限集中的最小数字 / Smallest Number in Infinite Set · Medium
 * 配套笔记  ../LT_2336_堆与TopK_无限集中的最小数字.md
 * 递增游标加回收小根堆与去重集合。
 * 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
 * 09_堆与TopK / 05_优先队列模拟 · 全局 #292
 * https://leetcode.cn/problems/smallest-number-in-infinite-set/
 * 有序集合 + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2336.Smallest%20Number%20in%20Infinite%20Set/README.md
 */
public class LT2336SmallestNumberInInfiniteSet {
    /**
     * 解法 1 · 有序集合 + 模拟
     * 集合初值为全体正整数，但操作次数与数值均不超过 $1000$，实际只会触及 $[1,1000]$。 用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 $O(log n)$ 取得最小值。 我们注意到，题目中集合的元素范围是 $[1, 1000]$，并且我们需要支持的操作有： - `popSmallest`：弹出集合中的最小元素 - `addBack`：向集合中添加元素 因此，我们可以使用有序集合来模拟，不妨记有序集合为 $s$，集合中的元素为 $s_1, s_2, …, s_n$，其中 $n$ 为有序集合中的元素个数。本题中 $n ≤ 1000$。
     * 我们在初始化时，将 [1, 1000] 中的所有元素加入有序集合中。时间复杂度 O(n log n)。 在 popSmallest 操作中，我们只需要弹出有序集合中的第一个元素即可。单次操作时间复杂度 O(log n)。 在 addBack 操作中，我们只需要将元素加入有序集合中即可。单次操作时间复杂度 O(log n)。 空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2336.Smallest%20Number%20in%20Infinite%20Set/README.md
     */
    public static class Method1 {
        public static class SmallestInfiniteSet {
            private TreeSet<Integer> s = new TreeSet<>();

            public SmallestInfiniteSet() {
                for (int i = 1; i <= 1000; ++i) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                    s.add(i);
                }
            }

            public int popSmallest() {
                // 集合初值为全体正整数，但操作次数与数值均不超过 1000，实际只会触及 [1,1000]。 用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 O(\log n) 取得最小值。
                return s.pollFirst();
            }

            public void addBack(int num) {
                s.add(num);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2336, new Class<?>[]{Method1.SmallestInfiniteSet.class}, CASES);
    }

    private static final String CASES = "{\"id\":2336,\"name\":\"SmallestInfiniteSet\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"SmallestInfiniteSet\",\"addBack\",\"popSmallest\",\"popSmallest\",\"popSmallest\",\"addBack\",\"popSmallest\",\"popSmallest\",\"popSmallest\"],[[],[2],[],[],[],[1],[],[],[]]],\"expected\":[null,null,1,2,3,null,1,4,5]}]}";
}
