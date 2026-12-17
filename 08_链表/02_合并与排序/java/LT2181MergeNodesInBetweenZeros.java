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
 * LeetCode 2181 · 合并零之间的节点 / Merge Nodes in Between Zeros · Medium
 * 配套笔记  ../LT_2181_链表_合并零之间的节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,3,1,0,4,5,2,0]] → [4,11]
 * 自测  将其中一条链缩短到一个节点，确认它先结束时，余下节点接在哪里。
 * 08_链表 / 02_合并与排序 · 全局 #1933
 * https://leetcode.cn/problems/merge-nodes-in-between-zeros/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2181.Merge%20Nodes%20in%20Between%20Zeros/README.md
 */
public class LT2181MergeNodesInBetweenZeros {
    /**
     * 解法 1 · 模拟
     * 相邻 $0$ 之间的结点值和要合并成一个新结点。链表只前向遍历一次即可完成。 用哑结点与尾指针，在两个 $0$ 之间累加 $s$，遇到 $0$ 就接上值为 $s$ 的新结点并清零。 返回哑结点之后的链表。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2181.Merge%20Nodes%20in%20Between%20Zeros/README.md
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
            public ListNode mergeNodes(ListNode head) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode();
                int s = 0;
                ListNode tail = dummy;
                for (ListNode cur = head.next; cur != null; cur = cur.next) {
                    if (cur.val != 0) {
                        // 2. 本轮对 s 的贡献是 cur.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += cur.val;
                    } else {
                        tail.next = new ListNode(s);
                        // 3. 样例 1 中，观察本行执行后 tail 的变化（节选）  链节点(4) → 链节点(11)。
                        tail = tail.next;
                        s = 0;
                    }
                }
                return dummy.next;
            }
        }
    }


    /**
     * 解法 2 · 迭代
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2181.%20Merge%20Nodes%20in%20Between%20Zeros
     */
    public static class Method2 {
        public static class Solution {
          public ListNode mergeNodes(ListNode head) {
            // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (head == null)
              return null;
            if (head.next.val == 0) {
              // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  链节点(1) → 链节点(2)。
              ListNode node = new ListNode(head.val);
              node.next = mergeNodes(head.next.next);
              return node;
            }

            ListNode next = mergeNodes(head.next);
            next.val += head.val;
            return next;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2181, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2181,\"name\":\"mergeNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,3,1,0,4,5,2,0]],\"expected\":[4,11]},{\"inputs\":[[0,1,0,3,0,2,2,0]],\"expected\":[1,3,4]}]}";
}
