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
 * LeetCode 1019 · 链表中的下一个更大节点 / Next Greater Node In Linked List · Medium
 * 配套笔记  ../LT_1019_链表_链表中的下一个更大节点.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,5]] → [5,5,0]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1191
 * https://leetcode.cn/problems/next-greater-node-in-linked-list/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1019.Next%20Greater%20Node%20In%20Linked%20List/README.md
 */
public class LT1019NextGreaterNodeInLinkedList {
    /**
     * 解法 1 · 单调栈
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 对每个节点向右扫描第一个更大值需要 $O(n^2)$， $n≤ 10^4$ 偏紧。所求正是「右侧下一个更大元素」，与数组上的经典问题相同。 从右往左维护单调递减栈：栈里是尚未找到更小左邻的候选，当前值会弹出所有不大于它的栈顶，此时栈顶（若存在）就是下一个更大值。 为此先把链表展成数组，再逆序扫一遍填答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1019.Next%20Greater%20Node%20In%20Linked%20List/README.md
     */
    public static class Method1 {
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
            public int[] nextLargerNodes(ListNode head) {
                List<Integer> nums = new ArrayList<>();
                for (; head != null; head = head.next) {
                    // 样例 1 中，观察本行执行后 nums 的变化（节选）  [2] → [2,1] → [2,1,5]。
                    nums.add(head.val);
                }
                Deque<Integer> stk = new ArrayDeque<>();
                int n = nums.size();
                int[] ans = new int[n];
                for (int i = n - 1; i >= 0; --i) {
                    while (!stk.isEmpty() && stk.peek() <= nums.get(i)) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        ans[i] = stk.peek();
                    }
                    stk.push(nums.get(i));
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 栈
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1019.%20Next%20Greater%20Node%20In%20Linked%20List
     */
    public static class Method2 {
        public static class Solution {
          public int[] nextLargerNodes(ListNode head) {
            List<Integer> ans = new ArrayList<>();
            Deque<Integer> stack = new ArrayDeque<>();

            for (; head != null; head = head.next) {
              while (!stack.isEmpty() && head.val > ans.get(stack.peek())) {
                int index = stack.pop();
                ans.set(index, head.val);
              }
              // 样例 1 中，观察本行执行后 stack 的变化（节选）  [0] → [1,0] → [2]。
              stack.push(ans.size());
              ans.add(head.val);
            }

            while (!stack.isEmpty())
              ans.set(stack.pop(), 0);

            return ans.stream().mapToInt(Integer::intValue).toArray();
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1019_next_greater_node_in_linked_list/Solution.java
     */
    public static class Method3 {
        /*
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
            public int[] nextLargerNodes(ListNode head) {
                int len = length(head);
                int i = 0;
                int[] arr = new int[len];
                int[] idx = new int[len];
                while (head != null) {
                    arr[i] = head.val;
                    head = head.next;
                    i++;
                }
                hlp(arr, idx, 0);
                i = 0;
                while (i < idx.length) {
                    int j = idx[i];
                    if (j != -1) {
                        arr[i] = arr[j];
                    } else {
                        arr[i] = 0;
                    }
                    i++;
                }
                arr[i - 1] = 0;
                return arr;
            }

            private void hlp(int[] arr, int[] idx, int i) {
                if (i == arr.length - 1) {
                    idx[i] = -1;
                    return;
                }
                hlp(arr, idx, i + 1);
                int j = i + 1;
                while (j != -1 && arr[i] >= arr[j]) {
                    j = idx[j];
                }
                if ((j != -1) && arr[i] >= arr[j]) {
                    idx[i] = -1;
                } else {
                    idx[i] = j;
                }
            }

            private int length(ListNode head) {
                int len = 0;
                while (head != null) {
                    // 样例 1 中，观察本行执行后 head 的变化（节选）  链节点(1) → 链节点(5) → null。
                    head = head.next;
                    len++;
                }
                return len;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1019, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1019,\"name\":\"nextLargerNodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,5]],\"expected\":[5,5,0]},{\"inputs\":[[2,7,4,3,5]],\"expected\":[7,0,5,5,0]}]}";
}
