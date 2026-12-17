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
 * LeetCode 24 · 两两交换链表中的节点 / Swap Nodes in Pairs · Medium
 * 配套笔记  ../LT_0024_链表_两两交换链表中的节点.md
 * K=2 的局部交换特例。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [2,1,4,3]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #141
 * https://leetcode.cn/problems/swap-nodes-in-pairs/
 * 递归、迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0024.Swap%20Nodes%20in%20Pairs/README.md
 */
public class LT0024SwapNodesInPairs {
    /**
     * 解法 1 · 递归
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 题目要求不能修改节点内部的值，必须实际交换指针。节点数不超过 $100$，任何正确的指针接法在时间上都可以接受。 一对节点交换完成后，从原来的第三个节点起与原问题同构，且新头一定是原来的第二个节点。若先处理后面再回头改当前这对，便不必在一次操作里同时维护整条链的全部断点。 因此可以递归：先处理 $head.next.next$，再把当前这对反过来接到那段结果上。空表或仅有一个节点无法成对，作为递归出口直接返回。 我们可以通过递归的方式实现两两交换链表中的节点。 递归的终止条件是链表中没有节点，或者链表中只有一个节点，此时无法进行交换，直接返回该节点。 否则，我们递归交换链表 $head.next.next$，记交换后的头节点为 $t$，然后我们记 $head$ 的下一个节点为 $p$，然后令 $p$ 指向 $head$，而 $head$ 指向 $t$，最后返回 $p$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0024.Swap%20Nodes%20in%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode swapPairs(ListNode head) {
                // 题目要求不能修改节点内部的值，必须实际交换指针。节点数不超过 100，任何正确的指针接法在时间上都可以接受。 一对节点交换完成后，从原来的第三个节点起与原问题同构，且新头一定是原来的第二个节点。若先处理后面再回头改当前这对，便不必在一次操作里同时维护整条链的全部断点。 因此可以递归：先处理 head.next.next，再把当前这对反过来接到那段结果上。空表或仅有一个节点无法成对，作为递归出口直接返回。
                if (head == null || head.next == null) {
                    return head;
                }
                ListNode t = swapPairs(head.next.next);
                ListNode p = head.next;
                // 把 p 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                p.next = head;
                head.next = t;
                return p;
            }
        }
    }

    /**
     * 解法 2 · 迭代
     * 方法一的递归深度与节点对数成正比，额外空间为 $O(n)$。同一对内的指针改写可以在循环中完成，从而将额外空间降至 $O(1)$。 为此设置虚拟头钉住链表起点，用指针 $pre$、 $cur$ 每次处理 $pre$ 后面的两个节点，处理完后前进一对。时间复杂度仍为 $O(n)$。 我们设置一个虚拟头节点 $dummy$，初始时指向 $head$，然后设置两个指针 $pre$ 和 $cur$，初始时 $pre$ 指向 $dummy$，而 $cur$ 指向 $head$。 接下来，我们遍历链表，每次需要交换 $pre$ 后面的两个节点，因此我们先判断 $cur$ 和 $cur.next$ 是否为空，若不为空，则进行交换，否则终止循环。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0024.Swap%20Nodes%20in%20Pairs/README.md
     */
    public static class Method2 {
        public static class Solution {
            public ListNode swapPairs(ListNode head) {
                // 方法一的递归深度与节点对数成正比，额外空间为 O(n)。同一对内的指针改写可以在循环中完成，从而将额外空间降至 O(1)。 为此设置虚拟头钉住链表起点，用指针 pre、 cur 每次处理 pre 后面的两个节点，处理完后前进一对。时间复杂度仍为 O(n)。
                ListNode dummy = new ListNode(0, head);
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode pre = dummy;
                ListNode cur = head;
                while (cur != null && cur.next != null) {
                    ListNode t = cur.next;
                    cur.next = t.next;
                    // 2. 把 t 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                    t.next = cur;
                    pre.next = t;
                    // 3. 样例 1 中，观察本行执行后 pre 的变化（节选）  链节点(1) → 链节点(3)。
                    pre = cur;
                    cur = cur.next;
                }
                return dummy.next;
            }
        }
    }


    /**
     * 解法 3 · 转存数组后排序
     * The simplest approach is to convert the linked list to an array, where swapping elements is straightforward using index-based access. Once we swap adjacent elements in the array, we rebuild the linked list connections. This trades space efficiency for implementation simplicity.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swap-nodes-in-pairs.md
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
            public ListNode swapPairs(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null) return null;

                List<ListNode> arr = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    arr.add(cur);
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  链节点(2) → 链节点(3) → 链节点(4) → null。
                    cur = cur.next;
                }

                for (int i = 0; i < arr.size() - 1; i += 2) {
                    ListNode temp = arr.get(i);
                    arr.set(i, arr.get(i + 1));
                    arr.set(i + 1, temp);
                }

                for (int i = 0; i < arr.size() - 1; i++) {
                    arr.get(i).next = arr.get(i + 1);
                }

                arr.get(arr.size() - 1).next = null;
                return arr.get(0);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(24, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":24,\"name\":\"swapPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":[2,1,4,3]},{\"inputs\":[[]],\"expected\":[]},{\"inputs\":[[1]],\"expected\":[1]},{\"inputs\":[[1,2,3]],\"expected\":[2,1,3]}]}";
}
