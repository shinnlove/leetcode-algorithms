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
 * LeetCode 237 · 删除链表中的节点 / Delete Node in a Linked List · Medium
 * 配套笔记  ../LT_0237_链表_删除链表中的节点.md
 * 只给待删节点，复制后继值后绕过后继。
 * 手算样例 1（参数列表 → 参考结果）  [[4,5,1,9],5] → [4,1,9]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #351
 * https://leetcode.cn/problems/delete-node-in-a-linked-list/
 * 节点赋值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0237.Delete%20Node%20in%20a%20Linked%20List/README.md
 */
public class LT0237DeleteNodeInALinkedList {
    /**
     * 解法 1 · 节点赋值
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 只给定待删结点、没有前驱，无法改前驱的 $next$。可将后继的值抄到当前结点，再跳过后继，效果等同删除。 我们可以将当前节点的值替换为下一个节点的值，然后删除下一个节点。这样就可以达到删除当前节点的目的。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0237.Delete%20Node%20in%20a%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void deleteNode(ListNode node) {
                // 只给定待删结点、没有前驱，无法改前驱的 next。可将后继的值抄到当前结点，再跳过后继，效果等同删除。
                node.val = node.next.val;
                node.next = node.next.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(237, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":237,\"name\":\"deleteNode\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,5,1,9],5],\"expected\":[4,1,9]},{\"inputs\":[[4,5,1,9],1],\"expected\":[4,5,9]}]}";
}
