package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.merge;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 148 · 排序链表 / Sort List · Medium
 * 配套笔记  ../LT_0148_链表_排序链表.md
 * 链表归并排序，重点是切断与合并。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,1,3]] → [1,2,3,4]
 * 自测  将其中一条链缩短到一个节点，确认它先结束时，余下节点接在哪里。
 * 08_链表 / 02_合并与排序 · 全局 #68
 * https://leetcode.cn/problems/sort-list/
 * 自底向上按步长归并、自顶向下切半归并、转存数组排序后回写链表
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-list.md
 */
public class LT0148SortList {
    /**
     * 解法 1 · 自底向上按步长归并
     * The recursive merge sort uses O(log n) space for the call stack. To achieve true O(1) extra space, we can implement merge sort iteratively using a bottom-up approach. Instead of recursively splitting the list, we start by treating each node as a sorted sublist of size 1, then merge adjacent pairs into sorted sublists of size 2, then 4, and so on until the entire list is sorted.
     * 时间: O(n log n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-list.md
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
            public ListNode sortList(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null || head.next == null) {
                    return head;
                }

                int length = 0;
                ListNode cur = head;
                while (cur != null) {
                    // 2. 样例 1 中，观察本行执行后 length 的变化（节选）  1 → 2 → 3 → 4。
                    length++;
                    cur = cur.next;
                }

                // 3. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0);
                dummy.next = head;
                int step = 1;

                while (step < length) {
                    ListNode prev = dummy, curr = dummy.next;
                    while (curr != null) {
                        ListNode left = curr;
                        ListNode right = split(left, step);
                        curr = split(right, step);
                        ListNode merged = merge(left, right);
                        // 4. 把 prev 的后继改为 merged。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        prev.next = merged;
                        while (prev.next != null) {
                            prev = prev.next;
                        }
                    }
                    step *= 2;
                }

                return dummy.next;
            }

            private ListNode split(ListNode head, int step) {
                if (head == null) return null;
                for (int i = 0; i < step - 1 && head.next != null; i++) {
                    head = head.next;
                }
                ListNode nextPart = head.next;
                head.next = null;
                return nextPart;
            }

            private ListNode merge(ListNode list1, ListNode list2) {
                ListNode dummy = new ListNode(0);
                ListNode tail = dummy;

                while (list1 != null && list2 != null) {
                    if (list1.val < list2.val) {
                        tail.next = list1;
                        list1 = list1.next;
                    } else {
                        tail.next = list2;
                        list2 = list2.next;
                    }
                    tail = tail.next;
                }

                tail.next = (list1 != null) ? list1 : list2;
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 自顶向下切半归并
     * Merge sort is well suited for linked lists because merging two sorted lists can be done efficiently without extra space by rearranging pointers. We recursively split the list in half using the slow and fast pointer technique to find the middle, sort each half, and then merge the two sorted halves together. This divide-and-conquer approach achieves O(n log n) time complexity.
     * 时间: O(n log n) 空间: O(log n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-list.md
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
            public ListNode sortList(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null || head.next == null) {
                    return head;
                }

                // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  链节点(4) → 链节点(4) → 链节点(1)。
                ListNode left = head;
                ListNode right = getMid(head);
                ListNode temp = right.next;
                // 3. 把 right 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                right.next = null;
                right = temp;

                left = sortList(left);
                right = sortList(right);
                return merge(left, right);
            }

            private ListNode getMid(ListNode head) {
                ListNode slow = head, fast = head.next;
                while (fast != null && fast.next != null) {
                    slow = slow.next;
                    // 4. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
                    fast = fast.next.next;
                }
                return slow;
            }

            private ListNode merge(ListNode list1, ListNode list2) {
                ListNode dummy = new ListNode(0);
                ListNode tail = dummy;

                while (list1 != null && list2 != null) {
                    if (list1.val < list2.val) {
                        tail.next = list1;
                        list1 = list1.next;
                    } else {
                        tail.next = list2;
                        list2 = list2.next;
                    }
                    tail = tail.next;
                }

                if (list1 != null) {
                    tail.next = list1;
                }
                if (list2 != null) {
                    tail.next = list2;
                }

                return dummy.next;
            }
        }
    }

    /**
     * 解法 3 · 转存数组排序后回写链表
     * Linked lists are notoriously difficult to sort in place due to lack of random access. A straightforward workaround is to extract all node values into an array, sort the array using a built-in sorting algorithm, and then write the sorted values back into the linked list nodes. This leverages efficient array sorting while preserving the original list structure.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-list.md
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
            public ListNode sortList(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null) return null;

                List<Integer> arr = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    // 2. 样例 1 中，观察本行执行后 arr 的变化（节选）  [4] → [4,2] → [4,2,1] → [4,2,1,3]。
                    arr.add(cur.val);
                    cur = cur.next;
                }

                Collections.sort(arr);
                cur = head;
                for (int val : arr) {
                    cur.val = val;
                    cur = cur.next;
                }

                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(148, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":148,\"name\":\"sortList\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,1,3]],\"expected\":[1,2,3,4]},{\"inputs\":[[-1,5,3,4,0]],\"expected\":[-1,0,3,4,5]},{\"inputs\":[[]],\"expected\":[]}]}";
}
