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
 * LeetCode 1172 · 餐盘栈 / Dinner Plate Stacks · Hard
 * 配套笔记  ../LT_1172_数据结构设计_餐盘栈.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1826
 * https://leetcode.cn/problems/dinner-plate-stacks/
 * 栈数组 + 有序集合、堆、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1172.Dinner%20Plate%20Stacks/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1172.%20Dinner%20Plate%20Stacks
 */
public class LT1172DinnerPlateStacks {
    /**
     * 解法 1 · 栈数组 + 有序集合
     * `push` 必须落在最左侧未满栈，`pop` 落在最右侧非空栈，另可指定栈弹出。若每次从左扫描未满栈，操作次数大时偏慢。用栈数组存盘子，有序集合存未满下标，则最左未满为集合最小元；弹出后若成为未满则加回，最右空栈则收缩数组，保证 `pop` 对应最后一个非空栈。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为操作次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1172.Dinner%20Plate%20Stacks/README.md
     */
    public static class Method1 {
        public static class DinnerPlates {
            private int capacity;
            private List<Deque<Integer>> stacks = new ArrayList<>();
            private TreeSet<Integer> notFull = new TreeSet<>();

            public DinnerPlates(int capacity) {
                this.capacity = capacity;
            }

            public void push(int val) {
                if (notFull.isEmpty()) {
                    // 1. 样例 1 中，观察本行执行后 stacks 的变化（节选）  [[]] → [[2,1],[]] → [[2,1],[4,3],[]]。
                    stacks.add(new ArrayDeque<>());
                    stacks.get(stacks.size() - 1).push(val);
                    // 2. 边界自测  令 capacity 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (capacity > 1) {
                        notFull.add(stacks.size() - 1);
                    }
                } else {
                    int index = notFull.first();
                    stacks.get(index).push(val);
                    if (stacks.get(index).size() == capacity) {
                        notFull.pollFirst();
                    }
                }
            }

            public int pop() {
                return popAtStack(stacks.size() - 1);
            }

            public int popAtStack(int index) {
                if (index < 0 || index >= stacks.size() || stacks.get(index).isEmpty()) {
                    return -1;
                }
                int val = stacks.get(index).pop();
                if (index == stacks.size() - 1 && stacks.get(stacks.size() - 1).isEmpty()) {
                    while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
                        notFull.remove(stacks.size() - 1);
                        stacks.remove(stacks.size() - 1);
                    }
                } else {
                    notFull.add(index);
                }
                return val;
            }
        }

        /**
         * Your DinnerPlates object will be instantiated and called as such:
         * DinnerPlates obj = new DinnerPlates(capacity);
         * obj.push(val);
         * int param_2 = obj.pop();
         * int param_3 = obj.popAtStack(index);
         */
    }

    /**
     * 解法 2 · 堆、栈
     * 时间 Constructor: O(1) push(val: int): O(log n) pop(): O(log n) popAtStack(index: int): O(log n)，空间 O(／push()／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1172.%20Dinner%20Plate%20Stacks
     */
    public static class Method2 {
        public static class DinnerPlates {
          public DinnerPlates(int capacity) {
            this.capacity = capacity;
            minHeap.offer(0);
          }

          public void push(int val) {
            final int index = minHeap.peek();
            // Add a new stack on demand.
            if (index == stacks.size())
              stacks.add(new ArrayDeque<>());
            // Push the new value.
            stacks.get(index).push(val);
            // If the stack pushed is full, remove its candidacy from `minHeap`.
            if (stacks.get(index).size() == capacity) {
              minHeap.poll();
              // If `minHeap` is empty, the next available stack index is |stacks|.
              if (minHeap.isEmpty())
                minHeap.offer(stacks.size());
            }
          }

          public int pop() {
            // Remove empty stacks from the back.
            while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty())
              stacks.remove(stacks.size() - 1);
            if (stacks.isEmpty())
              return -1;
            return popAtStack(stacks.size() - 1);
          }

          public int popAtStack(int index) {
            if (index >= stacks.size() || stacks.get(index).isEmpty())
              return -1;
            // If the stack is going to have space, add its candiday to `minHeap`.
            if (stacks.get(index).size() == capacity)
              minHeap.offer(index);
            return stacks.get(index).pop();
          }

          private final int capacity;
          private List<Deque<Integer>> stacks = new ArrayList<>();
          private Queue<Integer> minHeap = new PriorityQueue<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1172, new Class<?>[]{Method1.DinnerPlates.class, Method2.DinnerPlates.class}, CASES);
    }

    private static final String CASES = "{\"id\":1172,\"name\":\"DinnerPlates\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"DinnerPlates\",\"push\",\"push\",\"push\",\"push\",\"push\",\"popAtStack\",\"push\",\"push\",\"popAtStack\",\"popAtStack\",\"pop\",\"pop\",\"pop\",\"pop\",\"pop\"],[[2],[1],[2],[3],[4],[5],[0],[20],[21],[0],[2],[],[],[],[],[]]],\"expected\":[null,null,null,null,null,null,2,null,null,20,21,5,4,3,1,-1]}]}";
}
