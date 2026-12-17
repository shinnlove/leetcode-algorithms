package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1429 · 第一个唯一数字 / First Unique Number · Medium
 * 配套笔记  ../LT_1429_数据结构设计_第一个唯一数字.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1235
 * https://leetcode.cn/problems/first-unique-number/
 * 哈希表 + 双端队列、Queue and 哈希表 of Unique-Status、LinkedHashSet for Queue, and 哈希表 of Unique-Statuses
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1429.First%20Unique%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-number.md
 */
public class LT1429FirstUniqueNumber {
    /**
     * 解法 1 · 哈希表 + 双端队列
     * 需要在多次 `add` 后仍能 $O(1)$ 回答「最早出现且只出现一次的数」。仅用计数器无法保留出现顺序，仅用队列则删除中间重复元素不便。 计数器记录频次，`OrderedDict` 按首次成为唯一的顺序保存当前频次为 $1$ 的键。`add` 时若频次变为 $1$ 则插入，变为 $2$ 则删除；`showFirstUnique` 取字典的第一个键。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1429.First%20Unique%20Number/README.md
     */
    public static class Method1 {
        public static class FirstUnique {
            private Map<Integer, Integer> cnt = new HashMap<>();
            private Set<Integer> unique = new LinkedHashSet<>();

            public FirstUnique(int[] nums) {
                for (int v : nums) {
                    // 1. 查 cnt 时，键 v 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    cnt.put(v, cnt.getOrDefault(v, 0) + 1);
                }
                for (int v : nums) {
                    if (cnt.get(v) == 1) {
                        // 2. 样例 1 中，观察本行执行后 unique 的变化（节选）  [2] → [2,3] → [2,3,5]。
                        unique.add(v);
                    }
                }
            }

            public int showFirstUnique() {
                return unique.isEmpty() ? -1 : unique.iterator().next();
            }

            public void add(int value) {
                // 3. 查 cnt 时，键 value 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                cnt.put(value, cnt.getOrDefault(value, 0) + 1);
                if (cnt.get(value) == 1) {
                    unique.add(value);
                } else {
                    unique.remove(value);
                }
            }
        }

        /**
         * Your FirstUnique object will be instantiated and called as such:
         * FirstUnique obj = new FirstUnique(nums);
         * int param_1 = obj.showFirstUnique();
         * obj.add(value);
         */
    }

    /**
     * 解法 2 · Queue and 哈希表 of Unique-Status
     * We can speed up uniqueness checks by maintaining a hash map that tracks whether each number is unique. The queue preserves insertion order. When showing the first unique, we pop non-unique elements from the front of the queue until we find a unique one or the queue is empty.
     * 时间: 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-number.md
     */
    public static class Method2 {
        public static class FirstUnique {

            private Queue<Integer> queue = new ArrayDeque<>();
            private Map<Integer, Boolean> isUnique = new HashMap<>();

            public FirstUnique(int[] nums) {
                for (int num : nums) {
                    // Notice that we're calling the "add" method of FirstUnique; not of the queue.
                    this.add(num);
                }
            }

            public int showFirstUnique() {
                // We need to start by "cleaning" the queue of any non-uniques at the start.
                // Note that we know that if a value is in the queue, then it is also in
                // isUnique, as the implementation of add() guarantees this.
                while (!queue.isEmpty() && !isUnique.get(queue.peek())) {
                    queue.remove();
                }

                // Check if there is still a value left in the queue. There might be no uniques.
                if (!queue.isEmpty()) {
                    return queue.peek(); // We don't want to actually *remove* the value.
                }

                return -1;
            }

            public void add(int value) {
                // Case 1: We need to add the number to the queue and mark it as unique.
                if (!isUnique.containsKey(value)) {
                    // 样例 1 中，观察本行执行后 isUnique 的变化（节选）  {2:true} → {2:true,3:true} → {2:true,3:true,5:true}。
                    isUnique.put(value, true);
                    queue.add(value);

                // Case 2 and 3: We need to mark the number as no longer unique.
                } else {
                    isUnique.put(value, false);
                }
            }
        }
    }

    /**
     * 解法 3 · LinkedHashSet for Queue, and 哈希表 of Unique-Statuses
     * Instead of lazily removing non-unique elements during `showFirstUnique()`, we can eagerly remove them when they become non-unique. Using a LinkedHashSet (or OrderedDict) allows O(1) removal by value while preserving insertion order. This makes `showFirstUnique()` a true O(1) operation.
     * 时间: 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-number.md
     */
    public static class Method3 {
        public static class FirstUnique {

            private Set<Integer> setQueue = new LinkedHashSet<>();
            private Map<Integer, Boolean> isUnique = new HashMap<>();

            public FirstUnique(int[] nums) {
                for (int num : nums) {
                    this.add(num);
                }
            }

            public int showFirstUnique() {
                // If the queue contains values, we need to get the first one from it.
                // We can do this by making an iterator, and getting its first item.
                if (!setQueue.isEmpty()) {
                    return setQueue.iterator().next();
                }
                return -1;
            }

            public void add(int value) {
                // Case 1: This value is not yet in the data structure.
                // It should be ADDED.
                if (!isUnique.containsKey(value)) {
                    // 样例 1 中，观察本行执行后 isUnique 的变化（节选）  {2:true} → {2:true,3:true} → {2:true,3:true,5:true}。
                    isUnique.put(value, true);
                    setQueue.add(value);
                // Case 2: This value has been seen once, so is now becoming
                // non-unique. It should be REMOVED.
                } else if (isUnique.get(value)) {
                    isUnique.put(value, false);
                    setQueue.remove(value);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1429, new Class<?>[]{Method1.FirstUnique.class, Method2.FirstUnique.class, Method3.FirstUnique.class}, CASES);
    }

    private static final String CASES = "{\"id\":1429,\"name\":\"FirstUnique\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"FirstUnique\",\"showFirstUnique\",\"add\",\"showFirstUnique\",\"add\",\"showFirstUnique\",\"add\",\"showFirstUnique\"],[[[2,3,5]],[],[5],[],[2],[],[3],[]]],\"expected\":[null,2,null,2,null,3,null,-1]},{\"inputs\":[[\"FirstUnique\",\"showFirstUnique\",\"add\",\"add\",\"add\",\"add\",\"add\",\"showFirstUnique\"],[[[7,7,7,7,7,7]],[],[7],[3],[3],[7],[17],[]]],\"expected\":[null,-1,null,null,null,null,null,17]},{\"inputs\":[[\"FirstUnique\",\"showFirstUnique\",\"add\",\"showFirstUnique\"],[[[809]],[],[809],[]]],\"expected\":[null,809,null,-1]}]}";
}
