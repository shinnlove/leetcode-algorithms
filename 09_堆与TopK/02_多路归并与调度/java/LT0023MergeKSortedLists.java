package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;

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
 * LeetCode 23 · 合并 K 个升序链表 / Merge k Sorted Lists · Hard
 * 配套笔记  ../LT_0023_堆与TopK_合并_K_个升序链表.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4,5],[1,3,4],[2,6]]] → [1,1,2,3,4,4,5,6]
 * 自测  空链表没有候选头节点。相等值可能出现在多条链上，合并时必须逐个保留。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #28
 * https://leetcode.cn/problems/merge-k-sorted-lists/
 * 优先队列（小根堆）、Iteration、Merge Lists One By One
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0023.Merge%20k%20Sorted%20Lists/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-k-sorted-linked-lists.md
 */
public class LT0023MergeKSortedLists {
    /**
     * 解法 1 · 优先队列（小根堆）
     * 若将 $k$ 条链表依次两两合并，总节点 $n ≤ 10^4$ 时最坏时间 $O(nk)$。在 $k ≤ 10^4$ 的范围下无法通过。全部取出排序再建表虽为 $O(n log n)$，却没有利用每条链表已经有序这一条件。 任意时刻，下一步该接到答案上的节点只可能是各链表当前的头。若每次线性扫描这 $k$ 个候选，乘上 $n$ 个节点便回到 $O(nk)$。 因此用小根堆维护至多 $k$ 个候选头：每次取出最小者接到结果尾部，再把它的后继（若存在）入堆。每个节点进出堆各一次，时间 $O(n log k)$。 我们可以创建一个小根堆来 $pq$ 维护所有链表的头节点，每次从小根堆中取出值最小的节点，添加到结果链表的末尾，然后将该节点的下一个节点加入堆中，重复上述步骤直到堆为空。
     * 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 是所有链表节点数目的总和，而 k 是题目给定的链表数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0023.Merge%20k%20Sorted%20Lists/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode mergeKLists(ListNode[] lists) {
                // 若将 k 条链表依次两两合并，总节点 n \le 10^4 时最坏时间 O(nk)。在 k \le 10^4 的范围下无法通过。全部取出排序再建表虽为 O(n \log n)，却没有利用每条链表已经有序这一条件。 任意时刻，下一步该接到答案上的节点只可能是各链表当前的头。若每次线性扫描这 k 个候选，乘上 n 个节点便回到 O(nk)。 因此用小根堆维护至多 k 个候选头：每次取出最小者接到结果尾部，再把它的后继（若存在）入堆。每个节点进出堆各一次，时间 O(n \log k)。
                PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
                for (ListNode head : lists) {
                    if (head != null) {
                        // 样例 1 中，观察本行执行后 pq 的变化（节选）  [链节点(1)] → [链节点(1),链节点(1)] → [链节点(1),链节点(1),链节点(2)]。
                        pq.offer(head);
                    }
                }
                ListNode dummy = new ListNode();
                ListNode cur = dummy;
                while (!pq.isEmpty()) {
                    ListNode node = pq.poll();
                    if (node.next != null) {
                        pq.offer(node.next);
                    }
                    cur.next = node;
                    cur = cur.next;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * We repeatedly pick the smallest head node among all the lists and attach it to our result list. At every step: - Look at the first node of each non-empty list. - Choose the one with the smallest value. - Move that list's pointer forward. - Append the chosen node to our merged list. This is similar to merging `k` sorted arrays by always picking the smallest available element.
     * 时间: O(n * k) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-k-sorted-linked-lists.md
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
            public ListNode mergeKLists(ListNode[] lists) {
                ListNode res = new ListNode(0);
                ListNode cur = res;

                while (true) {
                    int minNode = -1;
                    for (int i = 0; i < lists.length; i++) {
                        if (lists[i] == null) {
                            continue;
                        }
                        if (minNode == -1 || lists[minNode].val > lists[i].val) {
                            // 样例 1 中，观察本行执行后 minNode 的变化（节选）  0 → 0 → 1 → 0。
                            minNode = i;
                        }
                    }

                    if (minNode == -1) {
                        break;
                    }
                    cur.next = lists[minNode];
                    lists[minNode] = lists[minNode].next;
                    cur = cur.next;
                }

                return res.next;
            }
        }
    }

    /**
     * 解法 3 · 逐条顺序归并
     * Instead of merging all `k` lists at once, we can merge them one by one. - First merge list `0` and list `1` → get a sorted list. - Then merge that result with list `2`. - Then merge that result with list `3`. - Repeat until all lists are merged. Each merge operation is just like the standard "merge two sorted linked lists" problem: - Compare the heads. - Attach the smaller one. - Move that list's pointer forward. - Continue…
     * 时间: O(n * k) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-k-sorted-linked-lists.md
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
            public ListNode mergeKLists(ListNode[] lists) {
                if (lists.length == 0) return null;

                for (int i = 1; i < lists.length; i++) {
                    lists[i] = merge(lists[i], lists[i - 1]);
                }
                return lists[lists.length - 1];
            }

            private ListNode merge(ListNode l1, ListNode l2) {
                ListNode dummy = new ListNode(0);
                ListNode curr = dummy;

                while (l1 != null && l2 != null) {
                    if (l1.val <= l2.val) {
                        curr.next = l1;
                        // 样例 1 中，观察本行执行后 l1 的变化（节选）  链节点(3) → 链节点(4) → null → 链节点(6)。
                        l1 = l1.next;
                    } else {
                        curr.next = l2;
                        l2 = l2.next;
                    }

                    curr = curr.next;
                }

                if (l1 != null) {
                    curr.next = l1;
                } else {
                    curr.next = l2;
                }

                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(23, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":23,\"name\":\"mergeKLists\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4,5],[1,3,4],[2,6]]],\"expected\":[1,1,2,3,4,4,5,6]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[[]]],\"expected\":[]},{\"inputs\":[[]],\"expected\":[]}]}";
}
