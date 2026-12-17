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
 * LeetCode 21 · 合并两个有序链表 / Merge Two Sorted Lists · Easy
 * 08_链表 / 02_合并与排序 · 全局 #40
 * https://leetcode.cn/problems/merge-two-sorted-lists/
 * 迭代、递归、最小堆归并多个有序来源
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
 * 本版依据题面条件独立编写
 */
public class LT0021MergeTwoSortedLists {
    /**
     * 解法 1 · 迭代
     * 方法一已经在线性时间内完成合并，但递归栈与节点数同阶。我们可以用常数额外空间完成同一选择过程。 注意到每一步仍是比较两个头、接上较小者。设置虚拟头与尾指针，在循环中反复执行这一选择，直至某一条耗尽，再把另一条剩余部分接到尾部即可。时间复杂度与方法一相同，空间降至 $O(1)$。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别为两个链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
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
            public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
                ListNode dummy = new ListNode();
                ListNode curr = dummy;
                while (list1 != null && list2 != null) {
                    if (list1.val <= list2.val) {
                        curr.next = list1;
                        list1 = list1.next;
                    } else {
                        curr.next = list2;
                        list2 = list2.next;
                    }
                    curr = curr.next;
                }
                curr.next = list1 == null ? list2 : list1;
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * 两条链表均已按非递减排列。若取出全部节点值再排序并重建，时间复杂度为 $O((m+n) log(m+n))$，且没有利用有序这一条件。 合并时，答案的下一个节点必为当前两个头结点中的较小者。选定之后，剩余部分仍是两条有序链表，与原问题同构；若其中一侧已空，则另一侧整段即为剩余结果。 因此问题具有最优子结构，可以用递归求解：每次留下较小的头，再合并两条剩余链表。递归深度与节点总数同阶，本题长度不超过 $50$，额外空间 $O(m+n)$ 可以接受。
     * 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为两个链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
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
            public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
                if (list1 == null) {
                    return list2;
                }
                if (list2 == null) {
                    return list1;
                }
                if (list1.val <= list2.val) {
                    list1.next = mergeTwoLists(list1.next, list2);
                    return list1;
                } else {
                    list2.next = mergeTwoLists(list1, list2.next);
                    return list2;
                }
            }
        }
    }

    /**
     * 解法 3 · 最小堆归并多个有序来源
     * 堆中每条未耗尽的链只保留一个头节点。弹出最小头后补入其后继，直接复用原节点。这一实现可原样扩展到第 23 题。
     * 两条链时间 O(n+m)，堆最多 2 个节点。扩至 k 条链为 O(N log k)、O(k)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            public ListNode mergeTwoLists(ListNode a,ListNode b){
                PriorityQueue<ListNode> q=new PriorityQueue<>((x,y)->Integer.compare(x.val,y.val));
                if(a!=null)q.add(a);if(b!=null)q.add(b);
                ListNode dummy=new ListNode(0),tail=dummy;
                while(!q.isEmpty()){ListNode n=q.remove();if(n.next!=null)q.add(n.next);tail.next=n;tail=n;}
                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(21, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":21,\"name\":\"mergeTwoLists\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,4],[1,3,4]],\"expected\":[1,1,2,3,4,4]},{\"inputs\":[[],[]],\"expected\":[]},{\"inputs\":[[],[0]],\"expected\":[0]},{\"inputs\":[[],[]],\"expected\":[]}]}";
}
