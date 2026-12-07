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
 * LeetCode 876 · 链表的中间结点 / Middle of the Linked List · Easy
 * 08_链表 / 01_反转与重连 · 全局 #258
 * https://leetcode.cn/problems/middle-of-the-linked-list/
 * 快慢指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0876.Middle%20of%20the%20Linked%20List/README.md
 */
public class LT0876MiddleOfTheLinkedList {
    /**
     * 解法 1 · 快慢指针
     * 返回链表中间结点，偶数长度取靠后的那个。先数长度再走一半需要两遍。 快指针每次两步、慢指针一步，快指针到末尾时慢指针恰在中点。链表很短，一次遍历即可。 我们定义快慢指针 $fast$ 和 $slow$，初始时均指向链表的头结点。 快指针 $fast$ 每次走两步，慢指针 $slow$ 每次走一步。当快指针走到链表的尾部时，慢指针所指的结点即为中间结点。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0876.Middle%20of%20the%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode middleNode(ListNode head) {
                ListNode slow = head, fast = head;
                while (fast != null && fast.next != null) {
                    slow = slow.next;
                    fast = fast.next.next;
                }
                return slow;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(876, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":876,\"name\":\"middleNode\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5]],\"expected\":[3,4,5]},{\"inputs\":[[1,2,3,4,5,6]],\"expected\":[4,5,6]},{\"inputs\":[[1]],\"expected\":[1]},{\"inputs\":[[1,2]],\"expected\":[2]},{\"inputs\":[[1,2,3,4,5]],\"expected\":[3,4,5]}]}";
}
