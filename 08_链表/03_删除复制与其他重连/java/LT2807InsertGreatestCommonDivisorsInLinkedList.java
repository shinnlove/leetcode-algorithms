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
 * LeetCode 2807 · 在链表中插入最大公约数 / Insert Greatest Common Divisors in Linked List · Medium
 * 配套笔记  ../LT_2807_链表_在链表中插入最大公约数.md
 * 手算样例 1（参数列表 → 参考结果）  [[18,6,10,3]] → [18,6,6,2,10,1,3]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1876
 * https://leetcode.cn/problems/insert-greatest-common-divisors-in-linked-list/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2807.Insert%20Greatest%20Common%20Divisors%20in%20Linked%20List/README.md
 */
public class LT2807InsertGreatestCommonDivisorsInLinkedList {
    /**
     * 解法 1 · 模拟
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 只需在每对相邻结点之间插入它们的最大公约数，一次顺序扫描即可完成。用 $pre$、 $cur$ 指向相邻结点，插入新结点后把 $pre$ 移到原 $cur$，继续直到链表结束。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 是链表的长度，而 M 是链表中结点的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2807.Insert%20Greatest%20Common%20Divisors%20in%20Linked%20List/README.md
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
            public ListNode insertGreatestCommonDivisors(ListNode head) {
                for (ListNode pre = head, cur = head.next; cur != null; cur = cur.next) {
                    int x = gcd(pre.val, cur.val);
                    pre.next = new ListNode(x, cur);
                    // 样例 1 中，观察本行执行后 pre 的变化（节选）  链节点(6) → 链节点(10) → 链节点(3)。
                    pre = cur;
                }
                return head;
            }

            private int gcd(int a, int b) {
                if (b == 0) {
                    return a;
                }
                return gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2807, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2807,\"name\":\"insertGreatestCommonDivisors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[18,6,10,3]],\"expected\":[18,6,6,2,10,1,3]},{\"inputs\":[[7]],\"expected\":[7]}]}";
}
