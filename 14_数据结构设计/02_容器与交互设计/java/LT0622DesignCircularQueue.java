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
 * LeetCode 622 · 设计循环队列 / Design Circular Queue · Medium
 * 配套笔记  ../LT_0622_数据结构设计_设计循环队列.md
 * 环形数组用头指针和长度区分空满。
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #424
 * https://leetcode.cn/problems/design-circular-queue/
 * 数组模拟、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0622.Design%20Circular%20Queue/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-circular-queue.md
 */
public class LT0622DesignCircularQueue {
    /**
     * 解法 1 · 数组模拟
     * 循环队列要在定长数组上 $O(1)$ 入队出队，并区分空与满。只用头尾指针时，二者相等会歧义。 另存 $size$：队头为 $front$，队尾写在 $(front+size)\bmod k$。空满直接看 $size$ 与容量，取尾用 $(front+size-1)\bmod k$。 我们可以使用一个长度为 $k$ 的数组 $q$ 来模拟循环队列，用一个指针 $front$ 记录队首元素的位置，初始时队列为空，而 $front$ 为 $0$。另外，我们用一个变量 $size$ 记录队列中元素的个数，初始时 $size$ 为 $0$。 调用 `enQueue` 方法时，我们首先检查队列是否已满，即 $size = k$，如果满了则直接返回 $false$。否则，我们将元素插入到 $(front + size) \bmod k$ 的位置，然后 $size = size + 1$，表示队列中元素的个数增加了 $1$。最后返回 $true$。
     * 时间复杂度方面，以上操作的时间复杂度均为 O(1)。空间复杂度为 O(k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0622.Design%20Circular%20Queue/README.md
     */
    public static class Method1 {
        public static class MyCircularQueue {
            private int[] q;
            private int front;
            private int size;
            private int capacity;

            public MyCircularQueue(int k) {
                q = new int[k];
                capacity = k;
            }

            public boolean enQueue(int value) {
                // 循环队列要在定长数组上 O(1) 入队出队，并区分空与满。只用头尾指针时，二者相等会歧义。 另存 size：队头为 front，队尾写在 (front+size)\bmod k。空满直接看 size 与容量，取尾用 (front+size-1)\bmod k。
                if (isFull()) {
                    return false;
                }
                // 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → 1 → 2 → 0。
                int idx = (front + size) % capacity;
                q[idx] = value;
                ++size;
                return true;
            }

            public boolean deQueue() {
                if (isEmpty()) {
                    return false;
                }
                front = (front + 1) % capacity;
                --size;
                return true;
            }

            public int Front() {
                if (isEmpty()) {
                    return -1;
                }
                return q[front];
            }

            public int Rear() {
                if (isEmpty()) {
                    return -1;
                }
                int idx = (front + size - 1) % capacity;
                return q[idx];
            }

            public boolean isEmpty() {
                return size == 0;
            }

            public boolean isFull() {
                return size == capacity;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The simplest approach is to use a dynamic array and treat it like a regular queue. We add elements to the back and remove from the front. While this works, removing from the front requires shifting all remaining elements, making it inefficient. We check the array size against the capacity to determine if the queue is full.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-circular-queue.md
     */
    public static class Method2 {
        public static class MyCircularQueue {
            private List<Integer> queue;
            private int capacity;

            public MyCircularQueue(int k) {
                queue = new ArrayList<>();
                capacity = k;
            }

            public boolean enQueue(int value) {
                if (queue.size() == capacity) {
                    return false;
                }
                // 样例 1 中，观察本行执行后 queue 的变化（节选）  [1] → [1,2] → [1,2,3] → [2,3,4]。
                queue.add(value);
                return true;
            }

            public boolean deQueue() {
                if (queue.isEmpty()) {
                    return false;
                }
                queue.remove(0);
                return true;
            }

            public int Front() {
                return queue.isEmpty() ? -1 : queue.get(0);
            }

            public int Rear() {
                return queue.isEmpty() ? -1 : queue.get(queue.size() - 1);
            }

            public boolean isEmpty() {
                return queue.isEmpty();
            }

            public boolean isFull() {
                return queue.size() == capacity;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(622, new Class<?>[]{Method1.MyCircularQueue.class, Method2.MyCircularQueue.class}, CASES);
    }

    private static final String CASES = "{\"id\":622,\"name\":\"MyCircularQueue\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyCircularQueue\",\"enQueue\",\"enQueue\",\"enQueue\",\"enQueue\",\"Rear\",\"isFull\",\"deQueue\",\"enQueue\",\"Rear\"],[[3],[1],[2],[3],[4],[],[],[],[4],[]]],\"expected\":[null,true,true,true,false,3,true,true,true,4]}]}";
}
