package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.merge;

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
 * LeetCode 445 · 两数相加 II / Add Two Numbers II · Medium
 * 配套笔记  ../LT_0445_链表_两数相加_II.md
 * 双栈与头插构造：高位在前不能直接从表头相加。两栈让低位先弹出，逐位处理进位，新结果节点头插到答案链；无需反转或修改输入链表。
 * 手算样例 1（参数列表 → 参考结果）  [[7,2,4,3],[5,6,4]] → [7,8,0,7]
 * 自测  将其中一条链缩短到一个节点，确认它先结束时，余下节点接在哪里。
 * 08_链表 / 02_合并与排序 · 全局 #625
 * https://leetcode.cn/problems/add-two-numbers-ii/
 * 翻转
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0445.Add%20Two%20Numbers%20II/README.md
 */
public class LT0445AddTwoNumbersII {
    /**
     * 解法 1 · 翻转
     * 链表高位在前，不能像「两数相加」那样直接从头部进位。先反转再加需要再反转回来，改指针较多。 把两条链的值依次压栈，从栈顶（低位）弹出相加，新结点头插到答案前面，进位留到下一轮。栈空仍有进位则再插一位。 栈把低位变成先处理的一端，头插自动得到高位在前的结果，无需三次反转链表。
     * 时间复杂度 O(max(m, n))，空间复杂度 O(m + n)。其中 m 和 n 分别为两个链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0445.Add%20Two%20Numbers%20II/README.md
     */
    public static class Method1 {
        /**
         * Definition for singly-linked list.
         * public class ListNode {
         *     int val;
         *     ListNode next;
         *     ListNode() {}
         *     ListNode(int val) { this.val = val; }
         *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
         * }
         */
        public static class Solution {
            public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
                Deque<Integer> s1 = new ArrayDeque<>();
                Deque<Integer> s2 = new ArrayDeque<>();
                for (; l1 != null; l1 = l1.next) {
                    // 1. 样例 1 中，观察本行执行后 s1 的变化（节选）  [7] → [2,7] → [4,2,7] → [3,4,2,7]。
                    s1.push(l1.val);
                }
                for (; l2 != null; l2 = l2.next) {
                    s2.push(l2.val);
                }
                // 2. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode();
                int carry = 0;
                while (!s1.isEmpty() || !s2.isEmpty() || carry != 0) {
                    int s = (s1.isEmpty() ? 0 : s1.pop()) + (s2.isEmpty() ? 0 : s2.pop()) + carry;
                    // ListNode node = new ListNode(s % 10, dummy.next);
                    // dummy.next = node;
                    dummy.next = new ListNode(s % 10, dummy.next);
                    carry = s / 10;
                }
                return dummy.next;
            }
        }
    }


    /**
     * 解法 2 · Reverse List
     * When adding two numbers, we naturally start from the least significant digit. The problem gives us numbers stored with the most significant digit first, so reversing both lists makes the addition straightforward. After reversing, we can walk through both lists simultaneously, adding corresponding digits along with any carry. We build the result by prepending each new digit to our answer, which naturally produces the correct…
     * 时间: O(m + n) 空间: O(max(m, n)) for the output list.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers-ii.md
     */
    public static class Method2 {
        /**
         * Definition for singly-linked list.
         * public class ListNode {
         *     int val;
         *     ListNode next;
         *     ListNode() {}
         *     ListNode(int val) { this.val = val; }
         *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
         * }
         */
        public static class Solution {
            private ListNode reverseList(ListNode head) {
                ListNode prev = null, curr = head;
                while (curr != null) {
                    ListNode temp = curr.next;
                    // 1. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
                    curr.next = prev;
                    prev = curr;
                    // 2. 样例 1 中，观察本行执行后 curr 的变化（节选）  链节点(2) → 链节点(4) → 链节点(3) → null。
                    curr = temp;
                }
                return prev;
            }

            public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
                l1 = reverseList(l1);
                l2 = reverseList(l2);
                ListNode head = null;
                int carry = 0;

                while (l1 != null || l2 != null || carry > 0) {
                    int v1 = l1 != null ? l1.val : 0;
                    int v2 = l2 != null ? l2.val : 0;
                    int total = v1 + v2 + carry;
                    carry = total / 10;
                    ListNode node = new ListNode(total % 10);
                    // 3. 把 node 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                    node.next = head;
                    head = node;
                    l1 = l1 != null ? l1.next : null;
                    l2 = l2 != null ? l2.next : null;
                }

                return head;
            }
        }
    }


    /**
     * 解法 3 · 栈
     * If we want to avoid modifying the input lists, we can use stacks to reverse the digit order implicitly. Pushing all digits onto stacks gives us access to them in reverse order when we pop. This approach preserves the original lists while still allowing us to process digits from least significant to most significant. The rest of the logic is identical: add digits with carry and build the result by prepending nodes.
     * 时间: O(m + n) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers-ii.md
     */
    public static class Method3 {
        /**
         * Definition for singly-linked list.
         * public class ListNode {
         *     int val;
         *     ListNode next;
         *     ListNode() {}
         *     ListNode(int val) { this.val = val; }
         *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
         * }
         */
        public static class Solution {
            public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
                Stack<Integer> s1 = new Stack<>();
                Stack<Integer> s2 = new Stack<>();

                while (l1 != null) {
                    // 1. 样例 1 中，观察本行执行后 s1 的变化（节选）  [7] → [7,2] → [7,2,4] → [7,2,4,3]。
                    s1.push(l1.val);
                    l1 = l1.next;
                }

                while (l2 != null) {
                    s2.push(l2.val);
                    l2 = l2.next;
                }

                int carry = 0;
                ListNode head = null;

                while (!s1.isEmpty() || !s2.isEmpty() || carry > 0) {
                    int v1 = s1.isEmpty() ? 0 : s1.pop();
                    int v2 = s2.isEmpty() ? 0 : s2.pop();
                    int total = v1 + v2 + carry;
                    carry = total / 10;
                    ListNode node = new ListNode(total % 10);
                    // 2. 把 node 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                    node.next = head;
                    head = node;
                }

                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(445, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":445,\"name\":\"addTwoNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,2,4,3],[5,6,4]],\"expected\":[7,8,0,7]},{\"inputs\":[[2,4,3],[5,6,4]],\"expected\":[8,0,7]},{\"inputs\":[[0],[0]],\"expected\":[0]}]}";
}
