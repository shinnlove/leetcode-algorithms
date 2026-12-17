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
 * LeetCode 641 · 设计循环双端队列 / Design Circular Deque · Medium
 * 配套笔记  ../LT_0641_数据结构设计_设计循环双端队列.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1764
 * https://leetcode.cn/problems/design-circular-deque/
 * 数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0641.Design%20Circular%20Deque/README.md
 */
public class LT0641DesignCircularDeque {
    /**
     * 解法 1 · 数组
     * 定长循环双端队列要在两端 $O(1)$ 插入删除，并区分空满。链表能做但浪费指针。 与循环队列相同，用数组加 $front$ 与 $size$：头插时 $front$ 前移一格，尾插写在 $(front+size)\bmod k$。空满仍看 $size$。
     * 以上操作的时间复杂度均为 O(1)，空间复杂度 O(k)。其中 k 是队列的容量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0641.Design%20Circular%20Deque/README.md
     */
    public static class Method1 {
        public static class MyCircularDeque {
            private int[] q;
            private int front;
            private int size;
            private int capacity;

            /** Initialize your data structure here. Set the size of the deque to be k. */
            public MyCircularDeque(int k) {
                q = new int[k];
                capacity = k;
            }

            /** Adds an item at the front of Deque. Return true if the operation is successful. */
            public boolean insertFront(int value) {
                if (isFull()) {
                    return false;
                }
                if (!isEmpty()) {
                    front = (front - 1 + capacity) % capacity;
                }
                q[front] = value;
                ++size;
                return true;
            }

            /** Adds an item at the rear of Deque. Return true if the operation is successful. */
            public boolean insertLast(int value) {
                if (isFull()) {
                    return false;
                }
                // 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → 1。
                int idx = (front + size) % capacity;
                q[idx] = value;
                ++size;
                return true;
            }

            /** Deletes an item from the front of Deque. Return true if the operation is successful. */
            public boolean deleteFront() {
                if (isEmpty()) {
                    return false;
                }
                front = (front + 1) % capacity;
                --size;
                return true;
            }

            /** Deletes an item from the rear of Deque. Return true if the operation is successful. */
            public boolean deleteLast() {
                if (isEmpty()) {
                    return false;
                }
                --size;
                return true;
            }

            /** Get the front item from the deque. */
            public int getFront() {
                if (isEmpty()) {
                    return -1;
                }
                return q[front];
            }

            /** Get the last item from the deque. */
            public int getRear() {
                if (isEmpty()) {
                    return -1;
                }
                int idx = (front + size - 1) % capacity;
                return q[idx];
            }

            /** Checks whether the circular deque is empty or not. */
            public boolean isEmpty() {
                return size == 0;
            }

            /** Checks whether the circular deque is full or not. */
            public boolean isFull() {
                return size == capacity;
            }
        }

        /**
         * Your MyCircularDeque object will be instantiated and called as such:
         * MyCircularDeque obj = new MyCircularDeque(k);
         * boolean param_1 = obj.insertFront(value);
         * boolean param_2 = obj.insertLast(value);
         * boolean param_3 = obj.deleteFront();
         * boolean param_4 = obj.deleteLast();
         * int param_5 = obj.getFront();
         * int param_6 = obj.getRear();
         * boolean param_7 = obj.isEmpty();
         * boolean param_8 = obj.isFull();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(641, new Class<?>[]{Method1.MyCircularDeque.class}, CASES);
    }

    private static final String CASES = "{\"id\":641,\"name\":\"MyCircularDeque\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyCircularDeque\",\"insertLast\",\"insertLast\",\"insertFront\",\"insertFront\",\"getRear\",\"isFull\",\"deleteLast\",\"insertFront\",\"getFront\"],[[3],[1],[2],[3],[4],[],[],[],[4],[]]],\"expected\":[null,true,true,true,false,2,true,true,true,4]}]}";
}
