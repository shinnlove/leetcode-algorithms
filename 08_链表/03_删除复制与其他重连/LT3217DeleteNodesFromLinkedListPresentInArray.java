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
 * LeetCode 3217 · 从链表中移除在数组中存在的节点 / Delete Nodes From Linked List Present in Array · Medium
 * 08_链表 / 03_删除复制与其他重连 · 全局 #732
 * https://leetcode.cn/problems/delete-nodes-from-linked-list-present-in-array/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3217.Delete%20Nodes%20From%20Linked%20List%20Present%20in%20Array/README.md
 */
public class LT3217DeleteNodesFromLinkedListPresentInArray {
    /**
     * 解法 1 · 哈希表
     * 要从链表中删去值落在 $nums$ 中的节点。 $n,m≤ 10^5$，对每个节点扫描数组判断则平方。 先把 $nums$ 放入哈希集合，查询期望 $O(1)$。虚拟头指向 $head$，扫描时若后继值在集合中则跳过该后继，否则指针前进。一遍即可处理头节点被删的情况。 我们可以使用一个哈希表 $s$ 来存储数组 $nums$ 中的所有元素，然后定义一个虚拟节点 $dummy$，将其指向链表的头节点 $head$。 接下来，我们遍历从虚拟节点 $dummy$ 开始的链表，如果当前节点的下一个节点的值在哈希表 $s$ 中，我们就将当前节点的指针指向下下个节点，否则我们就将当前节点指针指向下一个节点。 最后，我们返回虚拟节点 $dummy$ 的下一个节点。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 m 为链表 head 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3217.Delete%20Nodes%20From%20Linked%20List%20Present%20in%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode modifiedList(int[] nums, ListNode head) {
                // 要从链表中删去值落在 nums 中的节点。 n,m\le 10^5，对每个节点扫描数组判断则平方。 先把 nums 放入哈希集合，查询期望 O(1)。虚拟头指向 head，扫描时若后继值在集合中则跳过该后继，否则指针前进。一遍即可处理头节点被删的情况。
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    s.add(x);
                }
                ListNode dummy = new ListNode(0, head);
                for (ListNode pre = dummy; pre.next != null;) {
                    if (s.contains(pre.next.val)) {
                        pre.next = pre.next.next;
                    } else {
                        pre = pre.next;
                    }
                }
                return dummy.next;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * 完整实现位于本题的 Java 文件。返回处 `return dummy.next` 给出了这一版最终取值的位置。
     * 时间 O(／nums／ + ／head／)，空间 O(／nums／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3217.%20Delete%20Nodes%20From%20Linked%20List%20Present%20in%20Array
     */
    public static class Method2 {
        public static class Solution {
          public ListNode modifiedList(int[] nums, ListNode head) {
            ListNode dummy = new ListNode(0, head);
            Set<Integer> numsSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());

            for (ListNode curr = dummy; curr.next != null;)
              if (numsSet.contains(curr.next.val))
                curr.next = curr.next.next;
              else
                curr = curr.next;

            return dummy.next;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3217, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3217,\"name\":\"modifiedList\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[1,2,3,4,5]],\"expected\":[4,5]},{\"inputs\":[[1],[1,2,1,2,1,2]],\"expected\":[2,2,2]},{\"inputs\":[[5],[1,2,3,4]],\"expected\":[1,2,3,4]}]}";
}
