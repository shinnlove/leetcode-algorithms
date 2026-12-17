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
 * LeetCode 143 · 重排链表 / Reorder List · Medium
 * 配套笔记  ../LT_0143_链表_重排链表.md
 * 先断开前后半段，再反转后半段。交错拼接时先保存两条链的 next，最后检查尾节点是否指回中间节点。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [1,4,2,3]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #188
 * https://leetcode.cn/problems/reorder-list/
 * 快慢指针 + 反转链表 + 合并链表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0143.Reorder%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
 */
public class LT0143ReorderList {
    /**
     * 解法 1 · 快慢指针 + 反转链表 + 合并链表
     * 要把链表重排成 $L_0\to L_n\to L_1\to L_{n-1}…$。放进数组按下标重接是 $O(n)$ 空间。 $n≤ 5× 10^4$。 后半段需要倒序穿插到前半段：快慢指针找到中点并断开，反转后半，再与前半交替合并。三次线性扫描，原地完成。 我们先用快慢指针找到链表的中点，然后将链表的后半部分反转，最后将左右两个链表合并。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0143.Reorder%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void reorderList(ListNode head) {
                // 要把链表重排成 L_0\to L_n\to L_1\to L_{n-1}\cdots。放进数组按下标重接是 O(n) 空间。 n\le 5\times 10^4。 后半段需要倒序穿插到前半段：快慢指针找到中点并断开，反转后半，再与前半交替合并。三次线性扫描，原地完成。
                ListNode fast = head, slow = head;
                // 1. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
                while (fast.next != null && fast.next.next != null) {
                    slow = slow.next;
                    fast = fast.next.next;
                }

                ListNode cur = slow.next;
                // 2. 把 slow 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                slow.next = null;

                ListNode pre = null;
                while (cur != null) {
                    ListNode t = cur.next;
                    // 3. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
                    cur.next = pre;
                    pre = cur;
                    // 4. 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(4) → null。
                    cur = t;
                }
                cur = head;

                while (pre != null) {
                    ListNode t = pre.next;
                    pre.next = cur.next;
                    cur.next = pre;
                    cur = pre.next;
                    pre = t;
                }
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * To reorder the linked list in the pattern: L0 → Ln → L1 → L(n−1) → L2 → ... A straightforward approach is to store all nodes in an array. Once stored, we can easily access nodes from both the start and end using two pointers. By alternately linking nodes from the front (index `i`) and back (index `j`), we can reshape the list in the required order.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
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
            public void reorderList(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null) {
                    return;
                }

                List<ListNode> nodes = new ArrayList<>();
                ListNode cur = head;
                while (cur != null) {
                    nodes.add(cur);
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(2) → 链节点(3) → 链节点(4) → null。
                    cur = cur.next;
                }

                // 3. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = nodes.size() - 1;
                while (i < j) {
                    nodes.get(i).next = nodes.get(j);
                    i++;
                    if (i >= j) {
                        break;
                    }
                    nodes.get(j).next = nodes.get(i);
                    j--;
                }

                nodes.get(i).next = null;
            }
        }
    }


    /**
     * 解法 3 · 递归
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0143_reorder_list/Solution.java
     */
    public static class Method3 {
        /*
         * Definition for singly-linked list.
         * class ListNode {
         *     int val;
         *     ListNode next;
         *     ListNode(int x) {
         *         val = x;
         *         next = null;
         *     }
         * }
         */
        public static class Solution {
            private ListNode forward;

            public void reorderList(ListNode head) {
                forward = head;
                dfs(head);
            }

            private void dfs(ListNode node) {
                if (node != null) {
                    dfs(node.next);
                    if (forward != null) {
                        // 1. 样例 1 中，观察本行执行后 next 的变化（节选）  链节点(2) → 链节点(3)。
                        ListNode next = forward.next;
                        // even case: forward.next coincide with node
                        if (next == node) {
                            // 2. 把 node 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                            node.next = null;
                        } else {
                            // 3. 把 node 的后继改为 next。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                            node.next = next;
                        }
                        // 4. 把 forward 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        forward.next = node;
                        forward = node.next;
                    }
                    // odd case: forward coincide with node
                    if (forward == node) {
                        forward.next = null;
                        forward = forward.next;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(143, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":143,\"name\":\"reorderList\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":[1,4,2,3]},{\"inputs\":[[1,2,3,4,5]],\"expected\":[1,5,2,4,3]}]}";
}
