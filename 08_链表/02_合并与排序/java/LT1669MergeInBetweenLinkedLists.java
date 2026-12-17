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
 * LeetCode 1669 · 合并两个链表 / Merge In Between Linked Lists · Medium
 * 08_链表 / 02_合并与排序 · 全局 #1207
 * https://leetcode.cn/problems/merge-in-between-linked-lists/
 * 模拟、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1669.Merge%20In%20Between%20Linked%20Lists/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-in-between-linked-lists.md
 */
public class LT1669MergeInBetweenLinkedLists {
    /**
     * 解法 1 · 模拟
     * 用 $list2$ 替换 $list1$ 下标 $[a,b]$ 那一段。找到 $a$ 的前驱与 $b$ 结点，把前驱接到 $list2$ 头，再把 $list2$ 尾接到 $b$ 的后继。 两指针各走相应步数，再扫到 $list2$ 末尾完成链接，最后断开 $b$ 的 $next$。
     * 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别为链表 list1 和 list2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1669.Merge%20In%20Between%20Linked%20Lists/README.md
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
            public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
                ListNode p = list1, q = list1;
                while (--a > 0) {
                    p = p.next;
                }
                while (b-- > 0) {
                    q = q.next;
                }
                p.next = list2;
                while (p.next != null) {
                    p = p.next;
                }
                p.next = q.next;
                q.next = null;
                return list1;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * Instead of using extra space to store all nodes, we can traverse `list1` directly using pointers. We walk through the list, counting nodes until we reach position `a - 1` (the node just before the removal range). We save this position, then continue until we pass position `b` to find the node that should come after `list2`. Finally, we rewire the pointers to splice `list2` in place.
     * 时间: O(n + m) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-in-between-linked-lists.md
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
            public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
                ListNode curr = list1;
                int i = 0;

                while (i < a - 1) {
                    curr = curr.next;
                    i++;
                }
                ListNode head = curr;

                while (i <= b) {
                    curr = curr.next;
                    i++;
                }

                head.next = list2;

                while (list2.next != null) {
                    list2 = list2.next;
                }
                list2.next = curr;

                return list1;
            }
        }
    }


    /**
     * 解法 3 · 递归
     * We can solve this problem recursively by reducing the indices `a` and `b` as we move deeper into `list1`. When `a` reaches 1, we have found the insertion point and can attach `list2`. We then continue recursing with `list2`'s tail to skip over the nodes that should be removed (while `b` counts down). When `b` reaches 0, we have passed all nodes to remove and can connect the tail of `list2` to the remaining nodes of `list1`.
     * 时间: O(n + m) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-in-between-linked-lists.md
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
            public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
                if (a == 1) {
                    ListNode nxt = list1.next;
                    list1.next = list2;

                    while (list2.next != null) {
                        list2 = list2.next;
                    }
                    mergeInBetween(nxt, 0, b - 1, list2);
                    return list1;
                }

                if (b == 0) {
                    list2.next = list1.next;
                    return list1;
                }

                mergeInBetween(list1.next, a - 1, b - 1, list2);
                return list1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1669, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1669,\"name\":\"mergeInBetween\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,1,13,6,9,5],3,4,[1000000,1000001,1000002]],\"expected\":[10,1,13,1000000,1000001,1000002,5]},{\"inputs\":[[0,1,2,3,4,5,6],2,5,[1000000,1000001,1000002,1000003,1000004]],\"expected\":[0,1,1000000,1000001,1000002,1000003,1000004,6]}]}";
}
