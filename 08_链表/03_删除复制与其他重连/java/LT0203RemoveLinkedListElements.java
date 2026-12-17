package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.relink;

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
 * LeetCode 203 · 移除链表元素 / Remove Linked List Elements · Easy
 * 08_链表 / 03_删除复制与其他重连 · 全局 #366
 * https://leetcode.cn/problems/remove-linked-list-elements/
 * 题解实现、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0203.Remove%20Linked%20List%20Elements/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-linked-list-elements.md
 */
public class LT0203RemoveLinkedListElements {
    /**
     * 解法 1 · 哨兵节点删除匹配项
     * 删除值为 $val$ 的结点只需改前驱指针，但头结点本身可能被删，直接维护 $head$ 要分多种情况。 为此在链表前加哑结点，用 $pre$ 观察后继：若后继值等于 $val$ 则跳过该结点，否则前进。最后返回 $dummy.next$。
     * 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0203.Remove%20Linked%20List%20Elements/README.md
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
            public ListNode removeElements(ListNode head, int val) {
                ListNode dummy = new ListNode(-1, head);
                ListNode pre = dummy;
                while (pre.next != null) {
                    if (pre.next.val != val)
                        pre = pre.next;
                    else
                        pre.next = pre.next.next;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A straightforward approach is to extract all values we want to keep into an array, then build a new linked list from scratch. We traverse the original list, skipping nodes with the target value, and collect the remaining values. Finally, we create new nodes from this array and link them together. This works but requires extra space and creates entirely new nodes.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-linked-list-elements.md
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
            public ListNode removeElements(ListNode head, int val) {
                List<Integer> arr = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    if (cur.val != val) {
                        arr.add(cur.val);
                    }
                    cur = cur.next;
                }

                if (arr.isEmpty()) {
                    return null;
                }

                ListNode res = new ListNode(arr.get(0));
                cur = res;
                for (int i = 1; i < arr.size(); i++) {
                    ListNode node = new ListNode(arr.get(i));
                    cur.next = node;
                    cur = cur.next;
                }

                return res;
            }
        }
    }


    /**
     * 解法 3 · 递归
     * Recursion naturally fits linked list problems because each node is structurally similar to the rest of the list. We recursively process the remainder of the list first, then decide whether to include the current node. If the current node matches the target value, we skip it by returning the already-processed next portion. Otherwise, we attach the current node to the processed tail and return it.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-linked-list-elements.md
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
            public ListNode removeElements(ListNode head, int val) {
                if (head == null) return null;
                head.next = removeElements(head.next, val);
                return head.val != val ? head : head.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(203, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":203,\"name\":\"removeElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,6,3,4,5,6],6],\"expected\":[1,2,3,4,5]},{\"inputs\":[[],1],\"expected\":[]},{\"inputs\":[[7,7,7,7],7],\"expected\":[]}]}";
}
