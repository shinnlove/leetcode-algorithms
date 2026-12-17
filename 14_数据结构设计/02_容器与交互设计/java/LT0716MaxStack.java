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
 * LeetCode 716 · 最大栈 / Max Stack · Hard
 * 配套笔记  ../LT_0716_数据结构设计_最大栈.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #556
 * https://leetcode.cn/problems/max-stack/
 * 双向链表 + 有序集合、堆 + Lazy Update
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0716.Max%20Stack/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-stack.md
 */
public class LT0716MaxStack {
    /**
     * 解法 1 · 双向链表 + 有序集合
     * 除普通栈的入出栈与读顶外，还要 $O(1)$ 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。 双向链表保持入栈顺序，任意节点都可以 $O(1)$ 拆掉；再把节点放进按值排序的有序集合，即可在对数时间内找到当前最大。二者指向同一批节点，删除时两边同时更新。 $push$ 链尾追加并插入有序集合； $pop$ 删链尾； $popMax$ 取有序集合末元并从链表摘除。各写操作 $O(log n)$。 使用双向链表存储栈中的元素，使用有序集合存储栈中的元素，有序集合中的元素按照从小到大的顺序存储，每个元素都对应着双向链表中的一个节点。
     * - 调用 `push(x)` 方法时，将元素 x 插入到双向链表的末尾，同时将元素 x 对应的节点插入到有序集合中。时间复杂度 O(log n)。 - 调用 `pop()` 方法时，将双向链表的末尾节点删除，同时将有序集合中的对应节点删除。时间复杂度 O(log n)。 - 调用 `top()` 方法时，返回双向链表的末尾节点的值。时间复杂度 O(1)。 - 调用 `peekMax()` 方法时，返回有序集合中的最后一个元素对应的节点的值。时间复杂度 O(log n)。 - 调用 `popMax()` 方法时，将有序集合中的最后一个元素删除，同时将对应的节点从双向链表中删除。时间复杂度 O(log n)。 空间复杂度 O(n)。其中 n 为栈中的元素个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0716.Max%20Stack/README.md
     */
    public static class Method1 {
        public static class Node {
            public int val;
            public Node prev, next;

            public Node() {
            }

            public Node(int val) {
                this.val = val;
            }
        }

        public static class DoubleLinkedList {
            private final Node head = new Node();
            private final Node tail = new Node();

            public DoubleLinkedList() {
                head.next = tail;
                tail.prev = head;
            }

            public Node append(int val) {
                // 除普通栈的入出栈与读顶外，还要 O(1) 或接近对数地读最大、并删除最近的那个最大值。仅用一个栈无法在中间删元；两个栈能取最大，却不能按节点摘除。 双向链表保持入栈顺序，任意节点都可以 O(1) 拆掉；再把节点放进按值排序的有序集合，即可在对数时间内找到当前最大。二者指向同一批节点，删除时两边同时更新。 push 链尾追加并插入有序集合； pop 删链尾； popMax 取有序集合末元并从链表摘除。各写操作 O(\log n)。
                Node node = new Node(val);
                node.next = tail;
                node.prev = tail.prev;
                tail.prev = node;
                node.prev.next = node;
                return node;
            }

            public static Node remove(Node node) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
                return node;
            }

            public Node pop() {
                return remove(tail.prev);
            }

            public int peek() {
                return tail.prev.val;
            }
        }

        public static class MaxStack {
            private DoubleLinkedList stk = new DoubleLinkedList();
            private TreeMap<Integer, List<Node>> tm = new TreeMap<>();

            public MaxStack() {
            }

            public void push(int x) {
                Node node = stk.append(x);
                // 只有第一次遇到键 x 才创建并写入 tm，后续操作都复用同一份值。
                tm.computeIfAbsent(x, k -> new ArrayList<>()).add(node);
            }

            public int pop() {
                Node node = stk.pop();
                List<Node> nodes = tm.get(node.val);
                int x = nodes.remove(nodes.size() - 1).val;
                if (nodes.isEmpty()) {
                    tm.remove(node.val);
                }
                return x;
            }

            public int top() {
                return stk.peek();
            }

            public int peekMax() {
                return tm.lastKey();
            }

            public int popMax() {
                int x = peekMax();
                List<Node> nodes = tm.get(x);
                Node node = nodes.remove(nodes.size() - 1);
                if (nodes.isEmpty()) {
                    tm.remove(x);
                }
                DoubleLinkedList.remove(node);
                return x;
            }
        }
    }

    /**
     * 解法 2 · 堆 + Lazy Update
     * We can use a standard stack for regular push/pop/top operations and a max heap to quickly find the maximum. The challenge is that removing an element from one structure does not automatically remove it from the other. We solve this with lazy deletion: when we remove an element, we record its index in a `removed` set. Before accessing the top of the `stack` or `heap`, we skip over any elements that have been marked as remove…
     * 时间: 空间: O(N), the maximum size of the `heap`, `stack`, and `removed`.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-stack.md
     */
    public static class Method2 {
        public static class MaxStack {

            private Stack<int[]> stack;
            private Queue<int[]> heap;
            private Set<Integer> removed;
            private int cnt;

            public MaxStack() {
                stack = new Stack<>();
                heap = new PriorityQueue<>((a, b) -> b[0] - a[0] == 0 ? b[1] - a[1] : b[0] - a[0]);
                removed = new HashSet<>();
            }

            public void push(int x) {
                stack.add(new int[] { x, cnt });
                heap.add(new int[] { x, cnt });
                cnt++;
            }

            public int pop() {
                while (removed.contains(stack.peek()[1])) {
                    stack.pop();
                }

                int[] top = stack.pop();
                removed.add(top[1]);

                return top[0];
            }

            public int top() {
                while (removed.contains(stack.peek()[1])) {
                    stack.pop();
                }

                return stack.peek()[0];
            }

            public int peekMax() {
                while (removed.contains(heap.peek()[1])) {
                    heap.poll();
                }

                return heap.peek()[0];

            }

            public int popMax() {
                while (removed.contains(heap.peek()[1])) {
                    heap.poll();
                }

                int[] top = heap.poll();
                removed.add(top[1]);

                return top[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(716, new Class<?>[]{Method1.MaxStack.class, Method2.MaxStack.class}, CASES);
    }

    private static final String CASES = "{\"id\":716,\"name\":\"append\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MaxStack\",\"push\",\"push\",\"push\",\"top\",\"popMax\",\"top\",\"peekMax\",\"pop\",\"top\"],[[],[5],[1],[5],[],[],[],[],[],[]]],\"expected\":[null,null,null,null,5,5,1,5,1,5]}]}";
}
