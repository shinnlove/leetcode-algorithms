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
 * LeetCode 1670 · 设计前中后队列 / Design Front Middle Back Queue · Medium
 * 配套笔记  ../LT_1670_数据结构设计_设计前中后队列.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1546
 * https://leetcode.cn/problems/design-front-middle-back-queue/
 * 两个双端队列
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1670.Design%20Front%20Middle%20Back%20Queue/README.md
 */
public class LT1670DesignFrontMiddleBackQueue {
    /**
     * 解法 1 · 两个双端队列
     * 需要 $O(1)$ 在队首、队中、队尾插入删除，单列表定位中点是线性的。拆成两个双端队列，前半 $q_1$、后半 $q_2$，并保持 $q_2$ 比 $q_1$ 长至多 $1$。 插删落在对应半边后调用 $rebalance$ 挪一个元素。中点在等长时是 $q_1$ 尾，否则是 $q_2$ 头。
     * 以上操作的时间复杂度均为 O(1)，空间复杂度 O(n)。其中 n 是队列中的元素数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1670.Design%20Front%20Middle%20Back%20Queue/README.md
     */
    public static class Method1 {
        public static class FrontMiddleBackQueue {
            private Deque<Integer> q1 = new ArrayDeque<>();
            private Deque<Integer> q2 = new ArrayDeque<>();

            public FrontMiddleBackQueue() {
            }

            public void pushFront(int val) {
                q1.offerFirst(val);
                rebalance();
            }

            public void pushMiddle(int val) {
                q1.offerLast(val);
                rebalance();
            }

            public void pushBack(int val) {
                q2.offerLast(val);
                rebalance();
            }

            public int popFront() {
                if (q1.isEmpty() && q2.isEmpty()) {
                    return -1;
                }
                int val = q1.isEmpty() ? q2.pollFirst() : q1.pollFirst();
                rebalance();
                return val;
            }

            public int popMiddle() {
                if (q1.isEmpty() && q2.isEmpty()) {
                    return -1;
                }
                // 样例 1 中，观察本行执行后 val 的变化（节选）  3 → 4。
                int val = q1.size() == q2.size() ? q1.pollLast() : q2.pollFirst();
                rebalance();
                return val;
            }

            public int popBack() {
                if (q2.isEmpty()) {
                    return -1;
                }
                int val = q2.pollLast();
                rebalance();
                return val;
            }

            private void rebalance() {
                if (q1.size() > q2.size()) {
                    q2.offerFirst(q1.pollLast());
                }
                if (q2.size() > q1.size() + 1) {
                    q1.offerLast(q2.pollFirst());
                }
            }
        }

        /**
         * Your FrontMiddleBackQueue object will be instantiated and called as such:
         * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
         * obj.pushFront(val);
         * obj.pushMiddle(val);
         * obj.pushBack(val);
         * int param_4 = obj.popFront();
         * int param_5 = obj.popMiddle();
         * int param_6 = obj.popBack();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(1670, new Class<?>[]{Method1.FrontMiddleBackQueue.class}, CASES);
    }

    private static final String CASES = "{\"id\":1670,\"name\":\"FrontMiddleBackQueue\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"FrontMiddleBackQueue\",\"pushFront\",\"pushBack\",\"pushMiddle\",\"pushMiddle\",\"popFront\",\"popMiddle\",\"popMiddle\",\"popBack\",\"popFront\"],[[],[1],[2],[3],[4],[],[],[],[],[]]],\"expected\":[null,null,null,null,null,1,3,4,2,-1]}]}";
}
