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
 * LeetCode 430 · 扁平化多级双向链表 / Flatten a Multilevel Doubly Linked List · Medium
 * 配套笔记  ../LT_0430_链表_扁平化多级双向链表.md
 * 多级双向链表按深度优先展开，维护 prev 并清空 child。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]] → [1,2,3,7,8,11,12,9,10,4,5,6]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #483
 * https://leetcode.cn/problems/flatten-a-multilevel-doubly-linked-list/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0430.Flatten%20a%20Multilevel%20Doubly%20Linked%20List/README.md
 */
public class LT0430FlattenAMultilevelDoublyLinkedList {
    /**
     * 解法 1 · 深度优先展开子链
     * 多层双向链表先沿 $child$ 再沿 $next$ 展开，相当于先序。若先走完 $next$ 再接孩子，孩子会落到整条链的末尾。 递归 $preorder(pre,cur)$：先把当前结点接到前驱后面，保存原来的 $next$，再先展开 $child$，把孩子链的尾结点作为新前驱，最后展开保存的 $next$，并清空 $child$。 哑结点承接头结点，展开后把头结点的 $prev$ 置空。必须先保存 $next$，否则孩子展开时会覆盖后继指针。
     * n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0430.Flatten%20a%20Multilevel%20Doubly%20Linked%20List/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public Node prev;
            public Node next;
            public Node child;
        };
        */

        public static class Solution {
            public Node flatten(Node head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null) {
                    return null;
                }
                // 2. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                Node dummy = new Node();
                dummy.next = head;
                preorder(dummy, head);
                dummy.next.prev = null;
                return dummy.next;
            }

            private Node preorder(Node pre, Node cur) {
                // 3. 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (cur == null) {
                    return pre;
                }
                cur.prev = pre;
                pre.next = cur;

                Node t = cur.next;
                Node tail = preorder(cur, cur.child);
                cur.child = null;
                return preorder(tail, t);
            }
        }
    }


    /**
     * 解法 2 · 递归
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_430.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * credit: https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/solution/
         */
        public Node flatten(Node head) {
            // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (head == null) {
                return null;
            }
            Node pre = new Node(-1, null, head, null);
            dfs(pre, head);
            pre.next.prev = null;
            return pre.next;
        }

        private Node dfs(Node prev, Node curr) {
            // 2. 处理 curr 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (curr == null) {
                return prev;
            }
            curr.prev = prev;
            // 3. 把 prev 的后继改为 curr。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            prev.next = curr;

            Node next = curr.next;
            Node tail = dfs(curr, curr.child);
            curr.child = null;
            return dfs(tail, next);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(430, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":430,\"name\":\"flatten\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]],\"expected\":[1,2,3,7,8,11,12,9,10,4,5,6]},{\"inputs\":[[1,2,null,3]],\"expected\":[1,3,2]},{\"inputs\":[[]],\"expected\":[]}]}";
}
