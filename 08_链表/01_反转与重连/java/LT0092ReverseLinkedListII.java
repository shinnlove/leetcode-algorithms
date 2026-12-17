package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.reverse;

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
 * LeetCode 92 · 反转链表 II / Reverse Linked List II · Medium
 * 配套笔记  ../LT_0092_链表_反转链表_II.md
 * 只反转指定区间，要保存两端连接。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2,4] → [1,4,3,2,5]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #121
 * https://leetcode.cn/problems/reverse-linked-list-ii/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0092.Reverse%20Linked%20List%20II/README.md
 */
public class LT0092ReverseLinkedListII {
    /**
     * 解法 1 · 模拟
     * 可以把 $[left, right]$ 整段切出、反转后再接回去，但 $left = 1$ 时头结点会被换掉，还要同时记住多个断点，容易写漏。进阶要求一趟扫描完成。 若把区间内的结点依次头插到区间前驱之后，即可就地反转，不必单独再拼接。虚拟头挡住 $left = 1$ 的边界：先走到第 $left-1$ 个结点，再把头插做 $right - left + 1$ 次。 定义一个虚拟头结点 `dummy`，指向链表的头结点 `head`，然后定义一个指针 `pre` 指向 `dummy`，从虚拟头结点开始遍历链表，遍历到第 $left$ 个结点时，将 `pre` 指向该结点，然后从该结点开始遍历 `right - left + 1` 次，将遍历到的结点依次插入到 `pre` 的后面，最后返回 `dummy.next` 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0092.Reverse%20Linked%20List%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode reverseBetween(ListNode head, int left, int right) {
                // 可以把 [left, right] 整段切出、反转后再接回去，但 left = 1 时头结点会被换掉，还要同时记住多个断点，容易写漏。进阶要求一趟扫描完成。 若把区间内的结点依次头插到区间前驱之后，即可就地反转，不必单独再拼接。虚拟头挡住 left = 1 的边界：先走到第 left-1 个结点，再把头插做 right - left + 1 次。
                if (head.next == null || left == right) {
                    return head;
                }
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0, head);
                ListNode pre = dummy;
                for (int i = 0; i < left - 1; ++i) {
                    pre = pre.next;
                }
                ListNode p = pre;
                ListNode q = pre.next;
                ListNode cur = q;
                for (int i = 0; i < right - left + 1; ++i) {
                    ListNode t = cur.next;
                    // 2. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
                    cur.next = pre;
                    pre = cur;
                    // 3. 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(3) → 链节点(4) → 链节点(5)。
                    cur = t;
                }
                p.next = pre;
                // 4. 把 q 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                q.next = cur;
                return dummy.next;
            }
        }
    }


    /**
     * 解法 2 · 递归 - I
     * To reverse a portion of a linked list, we first locate the sublist boundaries, disconnect it from the rest, reverse it using standard list reversal, and reconnect the pieces. A dummy node simplifies edge cases where the reversal starts at the head. The recursive reversal handles the sublist by making each node point to its predecessor.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-linked-list-ii.md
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
            public ListNode reverseBetween(ListNode head, int left, int right) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0);
                dummy.next = head;
                ListNode prev = dummy;

                for (int i = 0; i < left - 1; i++) {
                    prev = prev.next;
                }

                ListNode sublistHead = prev.next;
                ListNode sublistTail = sublistHead;
                for (int i = 0; i < right - left; i++) {
                    // 2. 样例 1 中，观察本行执行后 sublistTail 的变化（节选）  链节点(3) → 链节点(4)。
                    sublistTail = sublistTail.next;
                }

                ListNode nextNode = sublistTail.next;
                // 3. 把 sublistTail 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                sublistTail.next = null;
                prev.next = reverseList(sublistHead);
                // 4. 把 sublistHead 的后继改为 nextNode。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                sublistHead.next = nextNode;

                return dummy.next;
            }

            private ListNode reverseList(ListNode head) {
                if (head == null || head.next == null) {
                    return head;
                }

                ListNode newHead = reverseList(head.next);
                head.next.next = head;
                head.next = null;

                return newHead;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(92, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":92,\"name\":\"reverseBetween\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],2,4],\"expected\":[1,4,3,2,5]},{\"inputs\":[[5],1,1],\"expected\":[5]},{\"inputs\":[[1],1,1],\"expected\":[1]}]}";
}
