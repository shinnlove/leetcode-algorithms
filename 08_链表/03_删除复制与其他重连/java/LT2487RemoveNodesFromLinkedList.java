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
 * LeetCode 2487 · 从链表中移除节点 / Remove Nodes From Linked List · Medium
 * 配套笔记  ../LT_2487_链表_从链表中移除节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,13,3,8]] → [13,8]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #795
 * https://leetcode.cn/problems/remove-nodes-from-linked-list/
 * 单调栈（数组辅助）、单调栈（链表原地）、Convert To Array
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2487.Remove%20Nodes%20From%20Linked%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-nodes-from-linked-list.md
 */
public class LT2487RemoveNodesFromLinkedList {
    /**
     * 解法 1 · 单调栈（数组辅助）
     * 删除所有右侧存在更大值的节点，即保留从右看的单调递减序列。 $n ≤ 10^5$，先把值放入数组，再维护从底到顶递减的栈，最后按栈重建链表。 先将链表中的节点值存入数组 $nums$，再遍历 $nums$，维护一个从栈底到栈顶单调递减的栈 $stk$。若当前元素比栈顶大，就弹出栈顶，直到当前值不大于栈顶，再入栈。最后按栈底到栈顶重建链表。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2487.Remove%20Nodes%20From%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode removeNodes(ListNode head) {
                // 删除所有右侧存在更大值的节点，即保留从右看的单调递减序列。 n \le 10^5，先把值放入数组，再维护从底到顶递减的栈，最后按栈重建链表。
                List<Integer> nums = new ArrayList<>();
                while (head != null) {
                    // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [5] → [5,2] → [5,2,13] → [5,2,13,3]。
                    nums.add(head.val);
                    head = head.next;
                }
                Deque<Integer> stk = new ArrayDeque<>();
                for (int v : nums) {
                    while (!stk.isEmpty() && stk.peekLast() < v) {
                        stk.pollLast();
                    }
                    stk.offerLast(v);
                }
                // 2. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode();
                head = dummy;
                while (!stk.isEmpty()) {
                    head.next = new ListNode(stk.pollFirst());
                    head = head.next;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 单调栈（链表原地）
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 方法一额外用了值数组与新节点。改为在原链表上维护节点栈：当前值更大则弹栈，再把新的栈顶 $next$ 接到当前节点。虚拟头初值为 $+\infty$，避免空栈。 不使用数组，直接遍历链表，维护从栈底到栈顶单调递减的节点栈。当前值更大时弹出栈顶；若栈非空，把栈顶的 $next$ 指向当前节点，否则接到虚拟头节点后面。然后将当前节点入栈。遍历结束后返回虚拟头节点的 $next$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2487.Remove%20Nodes%20From%20Linked%20List/README.md
     */
    public static class Method2 {
        public static class Solution {
            public ListNode removeNodes(ListNode head) {
                // 方法一额外用了值数组与新节点。改为在原链表上维护节点栈：当前值更大则弹栈，再把新的栈顶 next 接到当前节点。虚拟头初值为 +\infty，避免空栈。
                ListNode dummy = new ListNode(1 << 30, head);
                Deque<ListNode> stk = new ArrayDeque<>();
                // 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                stk.offerLast(dummy);
                for (ListNode cur = head; cur != null; cur = cur.next) {
                    while (stk.peekLast().val < cur.val) {
                        stk.pollLast();
                    }
                    stk.peekLast().next = cur;
                    stk.offerLast(cur);
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 3 · 转存数组后排序
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * A node should be removed if there exists a larger value somewhere to its right. To check this efficiently, we first convert the linked list into an array. Then we traverse the array from right to left, keeping track of the maximum value seen so far. Any node with a value smaller than this running maximum gets removed by adjusting the previous node's pointer.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-nodes-from-linked-list.md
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
            public ListNode removeNodes(ListNode head) {
                List<ListNode> arr = new ArrayList<>();
                arr.add(new ListNode(0, head));
                ListNode cur = head;

                while (cur != null) {
                    arr.add(cur);
                    // 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(2) → 链节点(13) → 链节点(3) → 链节点(8)。
                    cur = cur.next;
                }

                ListNode rightMaxi = new ListNode(0, null);
                for (int i = arr.size() - 1; i > 0; i--) {
                    if (rightMaxi.val > arr.get(i).val) {
                        arr.get(i - 1).next = rightMaxi;
                    } else {
                        rightMaxi = arr.get(i);
                    }
                }

                return arr.get(0).next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2487, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2487,\"name\":\"removeNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,13,3,8]],\"expected\":[13,8]},{\"inputs\":[[1,1,1,1]],\"expected\":[1,1,1,1]}]}";
}
