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
 * LeetCode 234 · 回文链表 / Palindrome Linked List · Easy
 * 配套笔记  ../LT_0234_链表_回文链表.md
 * 找中点并反转后半比较，留意是否恢复输入。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1]] → true
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #107
 * https://leetcode.cn/problems/palindrome-linked-list/
 * 快慢指针、Convert To Array、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0234.Palindrome%20Linked%20List/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-linked-list.md
 */
public class LT0234PalindromeLinkedList {
    /**
     * 解法 1 · 快慢指针
     * 放入数组再比较首尾可行，但要求常数空间。回文关于中点对称，可先找中点、反转后半，再与前半逐一比较。 快慢指针定位中点后原地反转后半段，比较结束后不必恢复。 我们可以先用快慢指针找到链表的中点，接着反转右半部分的链表。然后同时遍历前后两段链表，若前后两段链表节点对应的值不等，说明不是回文链表，否则说明是回文链表。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0234.Palindrome%20Linked%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPalindrome(ListNode head) {
                // 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (head == null || head.next == null) return true;
                ListNode slow = head;
                ListNode fast = head.next;
                while (fast != null && fast.next != null) {
                    slow = slow.next;
                    // 2. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
                    fast = fast.next.next;
                }
                ListNode cur = slow.next;
                // 3. 把 slow 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                slow.next = null;
                ListNode pre = null;
                while (cur != null) {
                    ListNode t = cur.next;
                    cur.next = pre;
                    // 4. 样例 1 中，观察本行执行后 pre 的变化（节选）  链节点(2) → 链节点(1)。
                    pre = cur;
                    cur = t;
                }
                while (pre != null) {
                    if (pre.val != head.val) {
                        return false;
                    }
                    pre = pre.next;
                    head = head.next;
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 转存数组后排序
     * A palindrome reads the same forwards and backwards. Linked lists only allow forward traversal, making direct comparison difficult. The simplest approach is to convert the linked list to an array where we can use random access. Once we have an array, we can use two pointers from both ends moving toward the center, comparing values as we go.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-linked-list.md
     */
    public static class Method2 {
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
            public boolean isPalindrome(ListNode head) {
                List<Integer> arr = new ArrayList<>();
                ListNode cur = head;
                while (cur != null) {
                    // 1. 样例 1 中，观察本行执行后 arr 的变化（节选）  [1] → [1,2] → [1,2,2] → [1,2,2,1]。
                    arr.add(cur.val);
                    cur = cur.next;
                }

                // 2. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int l = 0, r = arr.size() - 1;
                while (l < r) {
                    if (!arr.get(l).equals(arr.get(r))) {
                        return false;
                    }
                    l++;
                    r--;
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · 栈
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * A stack provides LIFO (last-in-first-out) access. If we push all elements onto a stack and then traverse the list while popping, we compare elements from the front and back simultaneously. This is similar to the array approach but uses a stack to reverse the order of comparison.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-linked-list.md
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
            public boolean isPalindrome(ListNode head) {
                Stack<Integer> stack = new Stack<>();
                ListNode cur = head;

                while (cur != null) {
                    // 样例 1 中，观察本行执行后 stack 的变化（节选）  [1] → [1,2] → [1,2,2] → [1,2,2,1]。
                    stack.push(cur.val);
                    cur = cur.next;
                }

                cur = head;
                while (cur != null && cur.val == stack.pop()) {
                    cur = cur.next;
                }

                return cur == null;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(234, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":234,\"name\":\"isPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,1]],\"expected\":true},{\"inputs\":[[1,2]],\"expected\":false},{\"inputs\":[[]],\"expected\":true},{\"inputs\":[[1]],\"expected\":true},{\"inputs\":[[1,2]],\"expected\":false},{\"inputs\":[[1,2,3,4,5]],\"expected\":false}]}";
}
