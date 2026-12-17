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
 * LeetCode 1721 · 交换链表中的节点 / Swapping Nodes in a Linked List · Medium
 * 配套笔记  ../LT_1721_链表_交换链表中的节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2] → [1,4,3,2,5]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #543
 * https://leetcode.cn/problems/swapping-nodes-in-a-linked-list/
 * 快慢指针、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1721.Swapping%20Nodes%20in%20a%20Linked%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swapping-nodes-in-a-linked-list.md
 */
public class LT1721SwappingNodesInALinkedList {
    /**
     * 解法 1 · 快慢指针
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 要交换正数第 $k$ 个与倒数第 $k$ 个结点的值。先量出长度再二次遍历可行，但可以一次走完。 快指针先走 $k-1$ 步定位第 $k$ 个结点 $p$；再与慢指针同步前进，快指针到末尾时慢指针恰为倒数第 $k$ 个。 交换两结点的值后返回头指针。 我们可以先用快指针 $fast$ 找到链表的第 $k$ 个节点，用指针 $p$ 指向它。然后我们再用慢指针 $slow$ 从链表的头节点出发，快慢指针同时向后移动，当快指针到达链表的最后一个节点时，慢指针 $slow$ 恰好指向倒数第 $k$ 个节点，用指针 $q$ 指向它。此时，我们只需要交换 $p$ 和 $q$ 的值即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1721.Swapping%20Nodes%20in%20a%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode swapNodes(ListNode head, int k) {
                // 要交换正数第 k 个与倒数第 k 个结点的值。先量出长度再二次遍历可行，但可以一次走完。 快指针先走 k-1 步定位第 k 个结点 p；再与慢指针同步前进，快指针到末尾时慢指针恰为倒数第 k 个。 交换两结点的值后返回头指针。
                ListNode fast = head;
                while (--k > 0) {
                    fast = fast.next;
                }
                ListNode p = fast;
                ListNode slow = head;
                while (fast.next != null) {
                    // 样例 1 中，观察本行执行后 fast 的变化（节选）  链节点(3) → 链节点(4) → 链节点(5)。
                    fast = fast.next;
                    slow = slow.next;
                }
                ListNode q = slow;
                int t = p.val;
                p.val = q.val;
                q.val = t;
                return head;
            }
        }
    }

    /**
     * 解法 2 · 递归
     * Recursion naturally gives us access to positions from both ends. As we recurse, we can count from the start (using a variable incremented before the recursive call) to find the `k`-th node from the beginning. The recursive call returns a count from the end, allowing us to identify the `k`-th node from the end. Once both nodes are found, we swap their values.
     * 时间: O(n) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swapping-nodes-in-a-linked-list.md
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
            public ListNode swapNodes(ListNode head, int k) {
                ListNode[] left = new ListNode[1];
                ListNode[] right = new ListNode[1];
                int[] startIdx = {0};

                dfs(head, k, startIdx, left, right);

                if (left[0] != null && right[0] != null) {
                    int temp = left[0].val;
                    left[0].val = right[0].val;
                    right[0].val = temp;
                }

                return head;
            }

            private int dfs(ListNode node, int k, int[] startIdx, ListNode[] left, ListNode[] right) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return 0;
                }

                startIdx[0]++;
                if (startIdx[0] == k) {
                    left[0] = node;
                }

                // 2. 样例 1 中，观察本行执行后 endIdx 的变化（节选）  1 → 2 → 3 → 4。
                int endIdx = dfs(node.next, k, startIdx, left, right) + 1;
                if (endIdx == k) {
                    right[0] = node;
                }

                return endIdx;
            }
        }
    }


    /**
     * 解法 3 · 转存数组后排序
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * Converting the linked list to an array gives us random access to any position. The `k`-th node from the beginning is at index `k-1`, and the `k`-th node from the end is at index `n-k` (where `n` is the length). After swapping values in the array, we simply copy them back to the original nodes. This approach is simple but uses extra space.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swapping-nodes-in-a-linked-list.md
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
            public ListNode swapNodes(ListNode head, int k) {
                List<Integer> arr = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    // 样例 1 中，观察本行执行后 arr 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                    arr.add(cur.val);
                    cur = cur.next;
                }

                int n = arr.size();
                int temp = arr.get(k - 1);
                arr.set(k - 1, arr.get(n - k));
                arr.set(n - k, temp);

                cur = head;
                int i = 0;
                while (cur != null) {
                    cur.val = arr.get(i);
                    cur = cur.next;
                    i++;
                }

                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1721, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1721,\"name\":\"swapNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],2],\"expected\":[1,4,3,2,5]},{\"inputs\":[[7,9,6,6,7,8,3,0,9,5],5],\"expected\":[7,9,6,6,8,7,3,0,9,5]}]}";
}
