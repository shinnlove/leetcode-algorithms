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
 * LeetCode 2074 · 反转偶数长度组的节点 / Reverse Nodes in Even Length Groups · Medium
 * 08_链表 / 01_反转与重连 · 全局 #1588
 * https://leetcode.cn/problems/reverse-nodes-in-even-length-groups/
 * 逐项迭代
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2074.%20Reverse%20Nodes%20in%20Even%20Length%20Groups
 */
public class LT2074ReverseNodesInEvenLengthGroups {
    /**
     * 解法 1 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return prev` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2074.%20Reverse%20Nodes%20in%20Even%20Length%20Groups
     */
    public static class Method1 {
        public static class Solution {
          public ListNode reverseEvenLengthGroups(ListNode head) {
            // prev -> (head -> ... -> tail) -> next -> ...
            ListNode dummy = new ListNode(0, head);
            ListNode prev = dummy;
            ListNode tail = head;
            ListNode next = head.next;
            int groupLength = 1;

            while (true) {
              if (groupLength % 2 == 1) {
                prev.next = head;
                prev = tail;
              } else {
                tail.next = null;
                prev.next = reverse(head);
                // Prev -> (tail -> ... -> head) -> next -> ...
                head.next = next;
                prev = head;
              }
              if (next == null)
                break;
              head = next;
              Pair<ListNode, Integer> res = getTailAndLength(head, groupLength + 1);
              tail = res.getKey();
              next = tail.next;
              groupLength = res.getValue();
            }

            return dummy.next;
          }

          private Pair<ListNode, Integer> getTailAndLength(ListNode head, int groupLength) {
            int length = 1;
            ListNode tail = head;
            while (length < groupLength && tail.next != null) {
              tail = tail.next;
              ++length;
            }
            return new Pair<>(tail, length);
          }

          ListNode reverse(ListNode head) {
            ListNode prev = null;
            while (head != null) {
              ListNode next = head.next;
              head.next = prev;
              prev = head;
              head = next;
            }
            return prev;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2074, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2074,\"name\":\"reverseEvenLengthGroups\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,6,3,9,1,7,3,8,4]],\"expected\":[5,6,2,3,9,1,4,8,3,7]},{\"inputs\":[[1,1,0,6]],\"expected\":[1,0,1,6]},{\"inputs\":[[2,1]],\"expected\":[2,1]}]}";
}
