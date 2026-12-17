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
 * LeetCode 2816 · 翻倍以链表形式表示的数字 / Double a Number Represented as a Linked List · Medium
 * 08_链表 / 01_反转与重连 · 全局 #1302
 * https://leetcode.cn/problems/double-a-number-represented-as-a-linked-list/
 * 翻转链表 + 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2816.Double%20a%20Number%20Represented%20as%20a%20Linked%20List/README.md
 */
public class LT2816DoubleANumberRepresentedAsALinkedList {
    /**
     * 解法 1 · 翻转链表 + 模拟
     * 链表从高位指向低位，直接自左向右倍乘不便处理进位。先将链表翻转使低位在前，按乘法模拟进位，再翻转回去。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2816.Double%20a%20Number%20Represented%20as%20a%20Linked%20List/README.md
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
            public ListNode doubleIt(ListNode head) {
                head = reverse(head);
                ListNode dummy = new ListNode();
                ListNode cur = dummy;
                int mul = 2, carry = 0;
                while (head != null) {
                    int x = head.val * mul + carry;
                    carry = x / 10;
                    cur.next = new ListNode(x % 10);
                    cur = cur.next;
                    head = head.next;
                }
                if (carry > 0) {
                    cur.next = new ListNode(carry);
                }
                return reverse(dummy.next);
            }

            private ListNode reverse(ListNode head) {
                ListNode dummy = new ListNode();
                ListNode cur = head;
                while (cur != null) {
                    ListNode next = cur.next;
                    cur.next = dummy.next;
                    dummy.next = cur;
                    cur = next;
                }
                return dummy.next;
            }
        }
    }


    /**
     * 解法 2 · 省去反转顺序、递归调用的实现
     * - 时间复杂度：$O(n)$，其中 $n$ 为链表的长度。 - 空间复杂度：$O(1)$。返回值不计入。 如果不考虑进位，就是每个节点的值乘以 $2$。 什么时候会受到进位的影响呢？只有下一个节点大于 $4$ 的时候，才会因为进位多加一。 特别地，如果链表头的值大于 $4$，那么需要在前面插入一个新的节点。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/358/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public ListNode doubleIt(ListNode head) {
                if (head.val > 4) {
                    head = new ListNode(0, head);
                }
                for (ListNode cur = head; cur != null; cur = cur.next) {
                    cur.val = cur.val * 2 % 10;
                    if (cur.next != null && cur.next.val > 4) {
                        cur.val++;
                    }
                }
                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2816, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2816,\"name\":\"doubleIt\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,8,9]],\"expected\":[3,7,8]},{\"inputs\":[[9,9,9]],\"expected\":[1,9,9,8]}]}";
}
