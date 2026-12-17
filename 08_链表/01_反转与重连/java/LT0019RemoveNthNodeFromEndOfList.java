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
 * LeetCode 19 · 删除链表的倒数第 N 个结点 / Remove Nth Node From End of List · Medium
 * 配套笔记  ../LT_0019_链表_删除链表的倒数第_N_个结点.md
 * 让前指针领先 N 步，统一处理删除头节点。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2] → [1,2,3,5]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #61
 * https://leetcode.cn/problems/remove-nth-node-from-end-of-list/
 * 快慢指针、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0019.Remove%20Nth%20Node%20From%20End%20of%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-node-from-end-of-linked-list.md
 */
public class LT0019RemoveNthNodeFromEndOfList {
    /**
     * 解法 1 · 快慢指针
     * 先遍历一遍得到长度 $L$，再走 $L - n$ 步删除结点，时间复杂度为 $O(n)$。在 $sz ≤ 30$ 的范围内可以接受，但题目进阶要求一趟扫描。 不到末尾就无法确定倒数第 $n$ 个结点的位置，而删除还需要它的前驱。我们可以让快指针先走出 $n$ 步的间距，再与慢指针一起前进：快指针到达表尾时，慢指针恰好停在待删结点的前驱。设置虚拟头结点，可使删除头结点与删除中间结点共用同一套逻辑。 我们定义两个指针 `fast` 和 `slow`，初始时都指向链表的虚拟头结点 `dummy`。 接着 `fast` 指针先向前移动 $n$ 步，然后 `fast` 和 `slow` 指针同时向前移动，直到 `fast` 指针到达链表的末尾。此时 `slow.next` 指针指向的结点就是倒数第 `n` 个结点的前驱结点，将其删除即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0019.Remove%20Nth%20Node%20From%20End%20of%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode removeNthFromEnd(ListNode head, int n) {
                // 先遍历一遍得到长度 L，再走 L - n 步删除结点，时间复杂度为 O(n)。在 sz \le 30 的范围内可以接受，但题目进阶要求一趟扫描。 不到末尾就无法确定倒数第 n 个结点的位置，而删除还需要它的前驱。我们可以让快指针先走出 n 步的间距，再与慢指针一起前进：快指针到达表尾时，慢指针恰好停在待删结点的前驱。设置虚拟头结点，可使删除头结点与删除中间结点共用同一套逻辑。
                ListNode dummy = new ListNode(0, head);
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode fast = dummy, slow = dummy;
                while (n-- > 0) {
                    // 2. 样例 1 中，观察本行执行后 fast 的变化（节选）  链节点(1) → 链节点(2)。
                    fast = fast.next;
                }
                while (fast.next != null) {
                    slow = slow.next;
                    fast = fast.next;
                }
                slow.next = slow.next.next;
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * Use two pointers so that the gap between them is exactly `n`. Move the right pointer `n` steps ahead first. Then move both pointers together. When the right pointer reaches the end, the left pointer will be just before the node we must remove. This avoids a separate length-counting pass, while still traversing the list in `O(N)` time. The key benefit is that the `n`-node gap tells us where to delete without storing nodes or…
     * 时间: O(N) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-node-from-end-of-linked-list.md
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
            public ListNode removeNthFromEnd(ListNode head, int n) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0, head);
                ListNode left = dummy;
                ListNode right = head;

                while (n > 0) {
                    // 2. 样例 1 中，观察本行执行后 right 的变化（节选）  链节点(2) → 链节点(3)。
                    right = right.next;
                    n--;
                }

                while (right != null) {
                    left = left.next;
                    right = right.next;
                }

                left.next = left.next.next;
                return dummy.next;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * We store all nodes in an array so we can directly access the node that is `n` positions from the end. Once we know which node to delete, we simply adjust the `next` pointer of the previous node.
     * 时间: O(N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-node-from-end-of-linked-list.md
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
            public ListNode removeNthFromEnd(ListNode head, int n) {
                List<ListNode> nodes = new ArrayList<>();
                ListNode cur = head;
                while (cur != null) {
                    nodes.add(cur);
                    // 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(2) → 链节点(3) → 链节点(4) → 链节点(5)。
                    cur = cur.next;
                }

                int removeIndex = nodes.size() - n;
                if (removeIndex == 0) {
                    return head.next;
                }

                nodes.get(removeIndex - 1).next = nodes.get(removeIndex).next;
                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(19, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":19,\"name\":\"removeNthFromEnd\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],2],\"expected\":[1,2,3,5]},{\"inputs\":[[1],1],\"expected\":[]},{\"inputs\":[[1,2],1],\"expected\":[1]},{\"inputs\":[[1],1],\"expected\":[]}]}";
}
