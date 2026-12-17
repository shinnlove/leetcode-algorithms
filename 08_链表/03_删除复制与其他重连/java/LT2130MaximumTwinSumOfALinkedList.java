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
 * LeetCode 2130 · 链表最大孪生和 / Maximum Twin Sum of a Linked List · Medium
 * 配套笔记  ../LT_2130_链表_链表最大孪生和.md
 * 反转一半后计算对应节点最大和。
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,2,1]] → 6
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #273
 * https://leetcode.cn/problems/maximum-twin-sum-of-a-linked-list/
 * 模拟、快慢指针 + 反转链表 + 双指针、Convert To Array
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-twin-sum-of-a-linked-list.md
 */
public class LT2130MaximumTwinSumOfALinkedList {
    /**
     * 解法 1 · 模拟
     * 孪生结点是与对称下标配对的两个值，需要最大和。链表不能按下标随机访问，若反复走链表定位配对，时间为二次。 将值收入数组后，下标 $i$ 与 $n-1-i$ 可直接相加， $n$ 为偶数且至多 $10^5$，线性额外空间可接受。 遍历存入数组，再对前一半下标取 $s[i]+s[-(i+1)]$ 的最大值。 我们可以将链表中的节点值依次存入数组中，然后使用双指针分别指向数组的开头和结尾，计算每对孪生节点的孪生和，取最大值即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int pairSum(ListNode head) {
                // 孪生结点是与对称下标配对的两个值，需要最大和。链表不能按下标随机访问，若反复走链表定位配对，时间为二次。 将值收入数组后，下标 i 与 n-1-i 可直接相加， n 为偶数且至多 10^5，线性额外空间可接受。 遍历存入数组，再对前一半下标取 s[i]+s[-(i+1)] 的最大值。
                List<Integer> s = new ArrayList<>();
                for (; head != null; head = head.next) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [5] → [5,4] → [5,4,2] → [5,4,2,1]。
                    s.add(head.val);
                }
                int ans = 0, n = s.size();
                for (int i = 0; i < (n >> 1); ++i) {
                    // 2. ans 是滚动维护的历史最大值。新候选 s.get(i) + s.get(n - 1 - i) 不能改进时保留原值。
                    ans = Math.max(ans, s.get(i) + s.get(n - 1 - i));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 快慢指针 + 反转链表 + 双指针
     * 方法一使用了 $O(n)$ 数组。若要求常数空间，则需在链表上完成配对。 快慢指针找到中点后切断，反转后半段，再与前半段同步前进，孪生和即为对应结点值之和。 反转在原地完成，空间降为 $O(1)$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int pairSum(ListNode head) {
                // 方法一使用了 O(n) 数组。若要求常数空间，则需在链表上完成配对。 快慢指针找到中点后切断，反转后半段，再与前半段同步前进，孪生和即为对应结点值之和。 反转在原地完成，空间降为 O(1)。
                ListNode slow = head;
                ListNode fast = head.next;
                while (fast != null && fast.next != null) {
                    slow = slow.next;
                    // 1. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
                    fast = fast.next.next;
                }
                ListNode pa = head;
                ListNode q = slow.next;
                // 2. 把 slow 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                slow.next = null;
                ListNode pb = reverse(q);
                int ans = 0;
                while (pa != null) {
                    // 3. ans 是滚动维护的历史最大值。新候选 pa.val + pb.val 不能改进时保留原值。
                    ans = Math.max(ans, pa.val + pb.val);
                    pa = pa.next;
                    pb = pb.next;
                }
                return ans;
            }

            private ListNode reverse(ListNode head) {
                ListNode dummy = new ListNode();
                ListNode curr = head;
                while (curr != null) {
                    // 4. 样例 1 中，观察本行执行后 next 的变化（节选）  链节点(1) → null。
                    ListNode next = curr.next;
                    curr.next = dummy.next;
                    dummy.next = curr;
                    curr = next;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 3 · 转存数组后排序
     * A twin sum pairs the `i`-th node from the start with the `i`-th node from the end. Since linked lists do not support random access, we first convert the list into an array. With an array, we can use two pointers starting at opposite ends to easily compute each twin sum and track the maximum.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-twin-sum-of-a-linked-list.md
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
            public int pairSum(ListNode head) {
                List<Integer> arr = new ArrayList<>();
                ListNode cur = head;

                while (cur != null) {
                    // 1. 样例 1 中，观察本行执行后 arr 的变化（节选）  [5] → [5,4] → [5,4,2] → [5,4,2,1]。
                    arr.add(cur.val);
                    cur = cur.next;
                }

                int i = 0, j = arr.size() - 1, res = 0;
                while (i < j) {
                    // 2. res 是滚动维护的历史最大值。新候选 arr.get(i) + arr.get(j) 不能改进时保留原值。
                    res = Math.max(res, arr.get(i) + arr.get(j));
                    i++;
                    j--;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2130, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2130,\"name\":\"pairSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,2,1]],\"expected\":6},{\"inputs\":[[4,2,2,3]],\"expected\":7},{\"inputs\":[[1,100000]],\"expected\":100001}]}";
}
