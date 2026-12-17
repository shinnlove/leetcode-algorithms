package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.reverse;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 25 · K 个一组翻转链表 / Reverse Nodes in k-Group · Hard
 * 08_链表 / 01_反转与重连 · 全局 #54
 * https://leetcode.cn/problems/reverse-nodes-in-k-group/
 * 模拟、递归翻转当前组并连接后续组、用栈暂存整组节点
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0025.Reverse%20Nodes%20in%20k-Group/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-nodes-in-k-group.md
 * 本版依据题面独立实现
 */
public class LT0025ReverseNodesInKGroup {
    /**
     * 解法 1 · 模拟
     * 题目进阶要求额外空间 $O(1)$。若按组递归翻转， $n ≤ 5000$ 时时间可以接受，但递归栈会随组数增长，不满足进阶条件。 一组内部就是普通的链表翻转；组与组之间只需记住上一组的尾。真正需要先确认的是当前组是否凑满 $k$ 个——不足则保持原序，够则摘下翻转后再接回。 因此从虚拟头出发，每次先走 $k$ 步探测：若够 $k$ 个则翻转该段并重接；若不够则结束。探测、翻转与重接都是指针操作，额外空间 $O(1)$。 我们可以根据题意，模拟整个翻转的过程。 首先，我们定义一个辅助函数 $reverse$，用于翻转一个链表。然后，我们定义一个虚拟头结点 $dummy$，并将其 $next$ 指针指向 $head$。 接着，我们遍历链表，每次遍历 $k$ 个节点，若剩余节点不足 $k$ 个，则不进行翻转。否则，我们将 $k$ 个节点取出，然后调用 $reverse$ 函数翻转这 $k$ 个节点。然后将翻转后的链表与原链表连接起来。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0025.Reverse%20Nodes%20in%20k-Group/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode reverseKGroup(ListNode head, int k) {
                // 题目进阶要求额外空间 O(1)。若按组递归翻转， n \le 5000 时时间可以接受，但递归栈会随组数增长，不满足进阶条件。 一组内部就是普通的链表翻转；组与组之间只需记住上一组的尾。真正需要先确认的是当前组是否凑满 k 个——不足则保持原序，够则摘下翻转后再接回。 因此从虚拟头出发，每次先走 k 步探测：若够 k 个则翻转该段并重接；若不够则结束。探测、翻转与重接都是指针操作，额外空间 O(1)。
                ListNode dummy = new ListNode(0, head);
                dummy.next = head;
                ListNode pre = dummy;
                while (pre != null) {
                    ListNode cur = pre;
                    for (int i = 0; i < k; i++) {
                        cur = cur.next;
                        if (cur == null) {
                            return dummy.next;
                        }
                    }
                    ListNode node = pre.next;
                    ListNode nxt = cur.next;
                    cur.next = null;
                    pre.next = reverse(node);
                    node.next = nxt;
                    pre = node;
                }
                return dummy.next;
            }

            private ListNode reverse(ListNode head) {
                ListNode dummy = new ListNode();
                ListNode cur = head;
                while (cur != null) {
                    ListNode nxt = cur.next;
                    cur.next = dummy.next;
                    dummy.next = cur;
                    cur = nxt;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 递归翻转当前组并连接后续组
     * To reverse nodes in groups of k, we first check whether the current segment contains at least k nodes. - If fewer than k, we leave the nodes as they are. - If we do have k nodes, then: 1. Recursively reverse the rest of the list starting from the node after these k nodes. 2. Then reverse the current group of k nodes. 3. Attach the reversed group to the already-processed remainder. This gives a clean top-down approach: solve…
     * 时间: O(n) 空间: O(\frac{n}{k})
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-nodes-in-k-group.md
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
            public ListNode reverseKGroup(ListNode head, int k) {
                ListNode cur = head;
                int group = 0;
                while (cur != null && group < k) {
                    cur = cur.next;
                    group++;
                }

                if (group == k) {
                    cur = reverseKGroup(cur, k);
                    while (group-- > 0) {
                        ListNode tmp = head.next;
                        head.next = cur;
                        cur = head;
                        head = tmp;
                    }
                    head = cur;
                }
                return head;
            }
        }
    }

    /**
     * 解法 3 · 用栈暂存整组节点
     * 收满 k 个节点才弹栈写回。末组不足 k 时直接接上原来的第一个节点，尾部顺序保持。
     * 时间 O(n)，辅助 O(k)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public ListNode reverseKGroup(ListNode h, int k) {
                ListNode dummy=new ListNode(0), tail=dummy;
                while(h!=null){
                    ListNode start=h; Deque<ListNode> batch=new ArrayDeque<>();
                    while(h!=null && batch.size()<k){batch.push(h);h=h.next;}
                    if(batch.size()<k){tail.next=start;break;}
                    while(!batch.isEmpty()){tail.next=batch.pop();tail=tail.next;}
                    tail.next=h;
                }
                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(25, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":25,\"name\":\"reverseKGroup\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],2],\"expected\":[2,1,4,3,5]},{\"inputs\":[[1,2,3,4,5],3],\"expected\":[3,2,1,4,5]},{\"inputs\":[[1,2,3,4,5],2],\"expected\":[2,1,4,3,5]}]}";
}
