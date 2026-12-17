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
 * LeetCode 708 · 循环有序列表的插入 / Insert into a Sorted Circular Linked List · Medium
 * 08_链表 / 03_删除复制与其他重连 · 全局 #669
 * https://leetcode.cn/problems/insert-into-a-sorted-circular-linked-list/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0708.Insert%20into%20a%20Sorted%20Circular%20Linked%20List/README.md
 */
public class LT0708InsertIntoASortedCircularLinkedList {
    /**
     * 解法 1 · 识别有序段和环绕点
     * 在非降序的循环链表中插入一个值。节点数可达 $5 × 10^4$，需要在一圈内找到插入缝隙。空表时新节点自环即可。 有序环上存在唯一的「下降沿」：从最大值连回最小值。插入点要么落在某一段升序中间，要么恰好越过这条下降沿（新值不小于最大值或不大于最小值）。 为此用相邻指针 $prev$、 $curr$ 绕环一周，满足上述两种条件之一便停下；若全程单调则插在起点前，循环自然落到最后一对。接上新节点后返回原头。
     * 沿环最多走 n 步，时间 O(n)，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0708.Insert%20into%20a%20Sorted%20Circular%20Linked%20List/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public Node next;

            public Node() {}

            public Node(int _val) {
                val = _val;
            }

            public Node(int _val, Node _next) {
                val = _val;
                next = _next;
            }
        };
        */

        public static class Solution {
            public Node insert(Node head, int insertVal) {
                Node node = new Node(insertVal);
                if (head == null) {
                    node.next = node;
                    return node;
                }
                Node prev = head, curr = head.next;
                while (curr != head) {
                    if ((prev.val <= insertVal && insertVal <= curr.val)
                        || (prev.val > curr.val && (insertVal >= prev.val || insertVal <= curr.val))) {
                        break;
                    }
                    prev = curr;
                    curr = curr.next;
                }
                prev.next = node;
                node.next = curr;
                return head;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(708, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":708,\"name\":\"insert\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,1],2],\"expected\":[3,4,1,2]},{\"inputs\":[[],1],\"expected\":[1]},{\"inputs\":[[1],0],\"expected\":[1,0]}]}";
}
