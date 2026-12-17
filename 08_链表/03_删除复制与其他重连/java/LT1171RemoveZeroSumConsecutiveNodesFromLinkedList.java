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
 * LeetCode 1171 · 从链表中删去总和值为零的连续节点 / Remove Zero Sum Consecutive Nodes from Linked List · Medium
 * 配套笔记  ../LT_1171_链表_从链表中删去总和值为零的连续节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,-3,3,1]] → [3,1]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1081
 * https://leetcode.cn/problems/remove-zero-sum-consecutive-nodes-from-linked-list/
 * 前缀和 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1171.Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List/README.md
 */
public class LT1171RemoveZeroSumConsecutiveNodesFromLinkedList {
    /**
     * 解法 1 · 前缀和 + 哈希表
     * 连续结点和为 $0$ 当且仅当两处前缀和相等。若每次找到一段就删再重扫，最坏多次遍历。先扫一遍，哈希表记下每个前缀和最后出现的结点；再扫一遍，把 $cur.next$ 接到该前缀和最后结点的后继，中间段落被一次性跳过。哑结点处理从头开始的零和段。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1171.Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List/README.md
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
            public ListNode removeZeroSumSublists(ListNode head) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0, head);
                Map<Integer, ListNode> last = new HashMap<>();
                int s = 0;
                ListNode cur = dummy;
                while (cur != null) {
                    // 2. 本轮对 s 的贡献是 cur.val。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += cur.val;
                    last.put(s, cur);
                    // 3. 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(1) → 链节点(2) → 链节点(-3) → 链节点(3)。
                    cur = cur.next;
                }
                s = 0;
                cur = dummy;
                while (cur != null) {
                    s += cur.val;
                    cur.next = last.get(s).next;
                    cur = cur.next;
                }
                return dummy.next;
            }
        }
    }


    /**
     * 解法 2 · 前缀和
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1171.%20Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List
     */
    public static class Method2 {
        public static class Solution {
          public ListNode removeZeroSumSublists(ListNode head) {
            // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
            ListNode dummy = new ListNode(0, head);
            int prefix = 0;
            Map<Integer, ListNode> prefixToNode = new HashMap<>();
            prefixToNode.put(0, dummy);

            for (; head != null; head = head.next) {
              // 2. 样例 1 中，观察本行执行后 prefix 的变化（节选）  1 → 3 → 0 → 3。
              prefix += head.val;
              prefixToNode.put(prefix, head);
            }

            prefix = 0;

            for (head = dummy; head != null; head = head.next) {
              prefix += head.val;
              head.next = prefixToNode.get(prefix).next;
            }

            return dummy.next;
          }
        }
    }


    /**
     * 解法 3 · 前后缀
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1171.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * I keep shrinking the array whenever I found there's a range of sum that equals to zero
         * until the size of the list doesn't change any more.
         * This is probably not super efficient, but accepted on LeetCode.
         */
        public ListNode removeZeroSumSublists(ListNode head) {
            List<Integer> list = convertToList(head);
            int size;
            do {
                size = list.size();
                list = shrinkList(list);
            } while (list.size() != size);
            return recoverLinkedList(list);
        }

        private ListNode recoverLinkedList(List<Integer> list) {
            ListNode pre = new ListNode(-1);
            ListNode tmp = pre;
            for (int i = 0; i < list.size(); i++) {
                tmp.next = new ListNode(list.get(i));
                tmp = tmp.next;
            }
            return pre.next;
        }

        private List<Integer> convertToList(ListNode head) {
            List<Integer> list = new ArrayList<>();
            while (head != null) {
                if (head.val != 0) {
                    // if it's zero, we'll just ignore it, this can help us take care of the zero
                    // values
                    list.add(head.val);
                }
                // 样例 1 中，观察本行执行后 head 的变化（节选）  链节点(2) → 链节点(-3) → 链节点(3) → 链节点(1)。
                head = head.next;
            }
            return list;
        }

        private List<Integer> shrinkList(List<Integer> list) {
            for (int i = 0; i < list.size(); i++) {
                int start = i;
                List<Integer> preSumList = new ArrayList<>();
                for (int k = 0; k < start; k++) {
                    preSumList.add(0);
                }
                preSumList.add(list.get(i));
                for (int k = i; k < list.size(); k++) {
                    if (k > start) {
                        Integer sum = preSumList.get(k - 1) + list.get(k);
                        if (sum == 0) {
                            List<Integer> shrinkedList = new ArrayList<>();
                            for (int j = 0; j < start; j++) {
                                shrinkedList.add(list.get(j));
                            }
                            for (int j = k + 1; j < list.size(); j++) {
                                shrinkedList.add(list.get(j));
                            }
                            return shrinkedList;
                        } else {
                            preSumList.add(sum);
                        }
                    }
                }
            }
            return list;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1171, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1171,\"name\":\"removeZeroSumSublists\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,-3,3,1]],\"expected\":[3,1]},{\"inputs\":[[1,2,3,-3,4]],\"expected\":[1,2,4]},{\"inputs\":[[1,2,3,-3,-2]],\"expected\":[1]}]}";
}
