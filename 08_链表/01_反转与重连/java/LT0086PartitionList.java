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
 * LeetCode 86 · 分隔链表 / Partition List · Medium
 * 配套笔记  ../LT_0086_链表_分隔链表.md
 * 按值分成两条稳定链后连接。
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,3,2,5,2],3] → [1,2,2,4,3,5]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #177
 * https://leetcode.cn/problems/partition-list/
 * 模拟、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0086.Partition%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-list.md
 */
public class LT0086PartitionList {
    /**
     * 解法 1 · 模拟
     * 若先收集所有小于 $x$ 的节点，再收集其余节点并重建链表，结果正确， $n ≤ 200$ 时间上也没有压力。然而这样要么拷贝节点，要么二次遍历，还容易打乱分区内部的相对次序。 题目要求的是稳定划分：小于 $x$ 的相对顺序、以及大于等于 $x$ 的相对顺序都不变。因此只需一遍扫描，把节点按取值分流到两条链上，最后把较小一侧的尾接到较大一侧的头。 指针接到原节点即可，不必另开值拷贝；较大一侧的尾要置空，以免与原后继成环。 我们创建两个链表 $l$ 和 $r$，一个用来存储小于 $x$ 的节点，另一个用来存储大于等于 $x$ 的节点。然后我们将它们拼接起来。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是原链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0086.Partition%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode partition(ListNode head, int x) {
                // 若先收集所有小于 x 的节点，再收集其余节点并重建链表，结果正确， n \le 200 时间上也没有压力。然而这样要么拷贝节点，要么二次遍历，还容易打乱分区内部的相对次序。 题目要求的是稳定划分：小于 x 的相对顺序、以及大于等于 x 的相对顺序都不变。因此只需一遍扫描，把节点按取值分流到两条链上，最后把较小一侧的尾接到较大一侧的头。 指针接到原节点即可，不必另开值拷贝；较大一侧的尾要置空，以免与原后继成环。
                ListNode l = new ListNode();
                ListNode r = new ListNode();
                ListNode tl = l, tr = r;
                for (; head != null; head = head.next) {
                    if (head.val < x) {
                        // 1. 把 tl 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        tl.next = head;
                        tl = tl.next;
                    } else {
                        // 2. 把 tr 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        tr.next = head;
                        tr = tr.next;
                    }
                }
                // 3. 把 tr 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                tr.next = null;
                tl.next = r.next;
                return l.next;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * Instead of storing values in arrays, we can build two separate linked lists as we traverse: one for nodes less than `x`, one for nodes greater than or equal to `x`. Using dummy head nodes simplifies edge case handling. At the end, we connect the tail of the "less" list to the head of the "greater" list, and terminate the "greater" list to avoid cycles. This achieves O(1) extra space by reusing the original nodes.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-list.md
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
            public ListNode partition(ListNode head, int x) {
                ListNode left = new ListNode(0), right = new ListNode(0);
                ListNode ltail = left, rtail = right;

                while (head != null) {
                    if (head.val < x) {
                        // 1. 把 ltail 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        ltail.next = head;
                        ltail = ltail.next;
                    } else {
                        // 2. 把 rtail 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        rtail.next = head;
                        rtail = rtail.next;
                    }
                    // 3. 样例 1 中，观察本行执行后 head 的变化（节选）  链节点(4) → 链节点(3) → 链节点(2) → 链节点(5)。
                    head = head.next;
                }

                ltail.next = right.next;
                // 4. 把 rtail 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                rtail.next = null;
                return left.next;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We need to partition the linked list so that all nodes with values less than `x` come before nodes with values greater than or equal to `x`, while preserving the original relative order within each group. The brute force approach extracts all values into two separate lists based on the partition condition, then writes them back to the original nodes. This simplifies the logic but requires extra space proportional to the lis…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-list.md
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
            public ListNode partition(ListNode head, int x) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null) {
                    return null;
                }

                List<Integer> less = new ArrayList<>();
                List<Integer> greater = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    if (cur.val < x) {
                        // 2. 样例 1 中，观察本行执行后 less 的变化（节选）  [1] → [1,2] → [1,2,2]。
                        less.add(cur.val);
                    } else {
                        greater.add(cur.val);
                    }
                    cur = cur.next;
                }

                cur = head;
                for (int val : less) {
                    cur.val = val;
                    cur = cur.next;
                }

                for (int val : greater) {
                    cur.val = val;
                    cur = cur.next;
                }

                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(86, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":86,\"name\":\"partition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,2,5,2],3],\"expected\":[1,2,2,4,3,5]},{\"inputs\":[[2,1],2],\"expected\":[1,2]}]}";
}
