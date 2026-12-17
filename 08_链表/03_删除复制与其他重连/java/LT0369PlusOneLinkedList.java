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
 * LeetCode 369 · 给单链表加一 / Plus One Linked List · Medium
 * 配套笔记  ../LT_0369_链表_给单链表加一.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [1,2,4]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1452
 * https://leetcode.cn/problems/plus-one-linked-list/
 * 链表遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0369.Plus%20One%20Linked%20List/README.md
 */
public class LT0369PlusOneLinkedList {
    /**
     * 解法 1 · 链表遍历
     * 链表表示的非负整数加一。转成数组再重建需 $O(n)$ 额外空间。进位只影响末尾连续的 $9$。 设哑结点以免最高位进位丢头。一次扫描记下最后一个非 $9$，将其加一，其后一律置 $0$。若哑结点变为 $1$ 则它就是新头。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0369.Plus%20One%20Linked%20List/README.md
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
            public ListNode plusOne(ListNode head) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0, head);
                ListNode target = dummy;
                while (head != null) {
                    if (head.val != 9) {
                        // 2. 样例 1 中，观察本行执行后 target 的变化（节选）  链节点(1) → 链节点(2) → 链节点(3)。
                        target = head;
                    }
                    head = head.next;
                }
                ++target.val;
                target = target.next;
                while (target != null) {
                    target.val = 0;
                    target = target.next;
                }
                return dummy.val == 1 ? dummy : dummy.next;
            }
        }
    }


    /**
     * 解法 2 · 迭代
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/369.%20Plus%20One%20Linked%20List
     */
    public static class Method2 {
        public static class Solution {
          public ListNode plusOne(ListNode head) {
            // 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (head == null)
              return new ListNode(1);
            if (addOne(head) == 1)
              return new ListNode(1, head);
            return head;
          }

          private int addOne(ListNode node) {
            final int carry = node.next == null ? 1 : addOne(node.next);
            final int sum = node.val + carry;
            node.val = sum % 10;
            return sum / 10;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(369, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":369,\"name\":\"plusOne\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":[1,2,4]},{\"inputs\":[[0]],\"expected\":[1]}]}";
}
