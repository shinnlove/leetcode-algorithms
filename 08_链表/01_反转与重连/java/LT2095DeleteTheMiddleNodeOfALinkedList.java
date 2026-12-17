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
 * LeetCode 2095 · 删除链表的中间节点 / Delete the Middle Node of a Linked List · Medium
 * 配套笔记  ../LT_2095_链表_删除链表的中间节点.md
 * 定位中点前驱并删除。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,4,7,1,2,6]] → [1,3,4,1,2,6]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #245
 * https://leetcode.cn/problems/delete-the-middle-node-of-a-linked-list/
 * 快慢指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2095.Delete%20the%20Middle%20Node%20of%20a%20Linked%20List/README.md
 */
public class LT2095DeleteTheMiddleNodeOfALinkedList {
    /**
     * 解法 1 · 快慢指针
     * 删除中间结点（偶数个时偏后那个），需找到其前驱。快慢指针：慢从哑结点出发、快从头出发，快走两步慢走一步，快到末尾时慢恰好在中间前一个。 改 `slow.next` 跳过中间结点。长度为 $1$ 时哑结点使头被正确删掉。 快慢指针法是一种用于解决链表中的问题的常用技巧。我们可以维护两个指针，一个慢指针 $slow$ 和一个快指针 $fast$。初始时 $slow$ 指向一个虚拟节点，该虚拟节点的 $next$ 指针指向链表的头节点 $head$，而 $fast$ 指向链表的头节点 $head$。 然后，我们每次将慢指针向后移动一个位置，将快指针向后移动两个位置，直到快指针到达链表的末尾。此时，慢指针指向的节点的下一个节点就是链表的中间节点。我们将慢指针指向的节点的 $next$ 指针指向下下个节点，即可删除中间节点。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2095.Delete%20the%20Middle%20Node%20of%20a%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode deleteMiddle(ListNode head) {
                // 删除中间结点（偶数个时偏后那个），需找到其前驱。快慢指针：慢从哑结点出发、快从头出发，快走两步慢走一步，快到末尾时慢恰好在中间前一个。 改 slow.next 跳过中间结点。长度为 1 时哑结点使头被正确删掉。
                ListNode dummy = new ListNode(0, head);
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode slow = dummy, fast = head;
                while (fast != null && fast.next != null) {
                    slow = slow.next;
                    // 2. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
                    fast = fast.next.next;
                }
                slow.next = slow.next.next;
                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2095, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2095,\"name\":\"deleteMiddle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4,7,1,2,6]],\"expected\":[1,3,4,1,2,6]},{\"inputs\":[[1,2,3,4]],\"expected\":[1,2,4]},{\"inputs\":[[2,1]],\"expected\":[2]}]}";
}
