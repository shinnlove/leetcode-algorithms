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
 * LeetCode 82 · 删除排序链表中的重复元素 II / Remove Duplicates from Sorted List II · Medium
 * 配套笔记  ../LT_0082_链表_删除排序链表中的重复元素_II.md
 * 整组重复值都要删除。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,4,4,5]] → [1,2,5]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #156
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-list-ii/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0082.Remove%20Duplicates%20from%20Sorted%20List%20II/README.md
 */
public class LT0082RemoveDuplicatesFromSortedListII {
    /**
     * 解法 1 · 一次遍历
     * 用哈希表统计频次，再重建一条只含出现一次的节点，可以得到答案， $n ≤ 300$ 时间也足够。这样做没有利用「已排序、重复必然相邻」，还需要 $O(n)$ 额外空间。 同一值在链表中挤成一段，扫到一段就能决定整段去留。头节点也可能被删除，因此引入哑节点；整段都删时前驱不能跟着前进。为此让 $pre$ 停在上一段保留节点， $cur$ 滑过当前值段：若 $pre.next$ 仍是 $cur$，说明这段只有一个，前驱前进；否则整段丢弃。 我们先创建一个虚拟头节点 $dummy$，令 $dummy.next = head$，然后创建指针 $pre$ 指向 $dummy$，指针 $cur$ 指向 $head$，开始遍历链表。 当 $cur$ 指向的节点值与 $cur.next$ 指向的节点值相同时，我们就让 $cur$ 不断向后移动，直到 $cur$ 指向的节点值与 $cur.next$ 指向的节点值不相同时，停止移动。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0082.Remove%20Duplicates%20from%20Sorted%20List%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode deleteDuplicates(ListNode head) {
                // 用哈希表统计频次，再重建一条只含出现一次的节点，可以得到答案， n \le 300 时间也足够。这样做没有利用「已排序、重复必然相邻」，还需要 O(n) 额外空间。 同一值在链表中挤成一段，扫到一段就能决定整段去留。头节点也可能被删除，因此引入哑节点；整段都删时前驱不能跟着前进。为此让 pre 停在上一段保留节点， cur 滑过当前值段：若 pre.next 仍是 cur，说明这段只有一个，前驱前进；否则整段丢弃。
                ListNode dummy = new ListNode(0, head);
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode pre = dummy;
                ListNode cur = head;
                while (cur != null) {
                    while (cur.next != null && cur.next.val == cur.val) {
                        cur = cur.next;
                    }
                    if (pre.next == cur) {
                        // 2. 样例 1 中，观察本行执行后 pre 的变化（节选）  链节点(1) → 链节点(2) → 链节点(5)。
                        pre = cur;
                    } else {
                        pre.next = cur.next;
                    }
                    cur = cur.next;
                }
                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(82, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":82,\"name\":\"deleteDuplicates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,3,4,4,5]],\"expected\":[1,2,5]},{\"inputs\":[[1,1,1,2,3]],\"expected\":[2,3]},{\"inputs\":[[1,1,2,3,3]],\"expected\":[2]}]}";
}
