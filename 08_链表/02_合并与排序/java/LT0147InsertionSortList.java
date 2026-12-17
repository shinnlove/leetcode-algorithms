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
 * LeetCode 147 · 对链表进行插入排序 / Insertion Sort List · Medium
 * 配套笔记  ../LT_0147_链表_对链表进行插入排序.md
 * 维护已排序前缀：逐个取出未排序节点，在已排序链表中寻找第一个更大的节点前插入。哑节点统一头插；先保存后继再修改指针，避免丢失剩余链。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,1,3]] → [1,2,3,4]
 * 自测  将其中一条链缩短到一个节点，确认它先结束时，余下节点接在哪里。
 * 08_链表 / 02_合并与排序 · 全局 #552
 * https://leetcode.cn/problems/insertion-sort-list/
 * Convert To Array、Swapping Values、Swapping Nodes
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
 */
public class LT0147InsertionSortList {
    /**
     * 解法 1 · 转存数组后排序
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * Since sorting a linked list in place can be tricky, we can simplify the problem by extracting all the values into an array. Once in array form, we can use any standard sorting algorithm. After sorting, we traverse the linked list again and overwrite each node's value with the sorted values in order.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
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
            public ListNode insertionSortList(ListNode head) {
                List<Integer> arr = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    // 样例 1 中，观察本行执行后 arr 的变化（节选）  [4] → [4,2] → [4,2,1] → [4,2,1,3]。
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

    /**
     * 解法 2 · Swapping Values
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * This approach mimics insertion sort by comparing values rather than rearranging node pointers. For each node, we scan from the head to find any earlier node with a larger value and swap values. This bubbles smaller values toward the front, eventually producing a sorted list. While simpler to implement than pointer manipulation, it still requires O(n^2) comparisons.
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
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
            public ListNode insertionSortList(ListNode head) {
                for (ListNode cur = head.next; cur != null; cur = cur.next) {
                    for (ListNode tmp = head; tmp != cur; tmp = tmp.next) {
                        if (tmp.val > cur.val) {
                            // 样例 1 中，观察本行执行后 swap 的变化（节选）  4 → 2 → 4 → 4。
                            int swap = tmp.val;
                            tmp.val = cur.val;
                            cur.val = swap;
                        }
                    }
                }
                return head;
            }
        }
    }

    /**
     * 解法 3 · Swapping Nodes
     * This is the classic insertion sort adapted for linked lists. Instead of swapping values, we physically remove a node and reinsert it at the correct position in the already sorted portion. A dummy node simplifies insertions at the head. If the current node is already in order relative to the previous node, we just advance. Otherwise, we unlink it and search from the beginning for the right spot.
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/insertion-sort-list.md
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
            public ListNode insertionSortList(ListNode head) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0, head);
                ListNode prev = head, cur = head.next;

                while (cur != null) {
                    if (cur.val >= prev.val) {
                        prev = cur;
                        cur = cur.next;
                        continue;
                    }

                    ListNode tmp = dummy;
                    while (tmp.next.val < cur.val) {
                        tmp = tmp.next;
                    }

                    prev.next = cur.next;
                    cur.next = tmp.next;
                    // 2. 把 tmp 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                    tmp.next = cur;
                    cur = prev.next;
                }

                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(147, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":147,\"name\":\"insertionSortList\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,1,3]],\"expected\":[1,2,3,4]},{\"inputs\":[[-1,5,3,4,0]],\"expected\":[-1,0,3,4,5]}]}";
}
