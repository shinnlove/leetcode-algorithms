package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.merge;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 2 · 两数相加 / Add Two Numbers · Medium
 * 配套笔记  ../LT_0002_链表_两数相加.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,3],[5,6,4]] → [7,0,8]
 * 自测  两个链表长度可以不同。即使刚好同时走完，末尾仍可能有进位，例如 [9] 加 [1] 得 [0,1]。
 * 08_链表 / 02_合并与排序 · 全局 #29
 * https://leetcode.cn/problems/add-two-numbers/
 * 迭代逐位加法、携带进位的递归、按四位十进制分块加法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0002.Add%20Two%20Numbers/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers.md
 * 本版依据题面条件独立编写
 */
public class LT0002AddTwoNumbers {
    /**
     * 解法 1 · 迭代逐位加法
     * 题目已经将个位放在链表头部，按位逆序存放，本质上就是竖式加法。若先把链表转成整数再相加，反而绕开了这一结构，也需要处理大整数。 两条链的长度可能不同，最高位还可能产生额外进位。每一位都是「当前两位数字（缺省为 $0$）与进位 $carry$ 之和」，再拆出个位和新的进位。从哑节点依次接上答案节点，两个指针同步前进；循环条件应为 $l_1$、 $l_2$ 或 $carry$ 仍未结束，否则像 $[9] + [1]$ 这样的情况会丢失最后的进位。
     * 时间复杂度 O(max(m, n))，空间复杂度 O(1)。其中 m 和 n 分别为两个链表的长度。我们需要遍历两个链表的全部位置，而处理每个位置只需要 O(1) 的时间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0002.Add%20Two%20Numbers/README.md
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
            public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                ListNode dummy = new ListNode(0);
                int carry = 0;
                ListNode cur = dummy;
                while (l1 != null || l2 != null || carry != 0) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  7 → 10 → 8。
                    int s = (l1 == null ? 0 : l1.val) + (l2 == null ? 0 : l2.val) + carry;
                    carry = s / 10;
                    cur.next = new ListNode(s % 10);
                    cur = cur.next;
                    l1 = l1 == null ? null : l1.next;
                    l2 = l2 == null ? null : l2.next;
                }
                return dummy.next;
            }
        }
    }

    /**
     * 解法 2 · 携带进位的递归
     * We add the two linked lists exactly like adding two numbers on paper. Each node contains one digit, and since the lists are stored in reverse order, the head contains the ones place — making addition easy. At every step: 1. Take a digit from `l1` (or `0` if it's finished) 2. Take a digit from `l2` (or `0` if it's finished) 3. Add them with the incoming `carry` 4. Create a new node for the current digit (`sum % 10`) 5. Pass …
     * 时间: O(max(m, n)) 空间: O(max(m, n))
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers.md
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
            public ListNode add(ListNode l1, ListNode l2, int carry) {
                // 1. 处理 l1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (l1 == null && l2 == null && carry == 0) {
                    return null;
                }

                int v1 = 0;
                int v2 = 0;
                if (l1 != null) {
                    // 2. 样例 1 中，观察本行执行后 v1 的变化（节选）  2 → 4 → 3。
                    v1 = l1.val;
                }
                if (l2 != null) {
                    v2 = l2.val;
                }

                int sum = v1 + v2 + carry;
                int newCarry = sum / 10;
                int nodeValue = sum % 10;

                ListNode nextNode = add(
                    (l1 != null) ? l1.next : null,
                    (l2 != null) ? l2.next : null,
                    newCarry
                );

                return new ListNode(nodeValue, nextNode);
            }

            public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
                return add(l1, l2, 0);
            }
        }
    }

    /**
     * 解法 3 · 按四位十进制分块加法
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 把相邻四个逆序数字打包成一个万进制块。以 10000 为基数进位，拆回链表时每个非最高块必须输出四位，包括零。
     * 设较长链长为 n。三种实现均为 O(n) 时间、O(n) 辅助空间。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            private List<Integer> blocks(ListNode n){
                List<Integer> a=new ArrayList<>();while(n!=null){int v=0,mul=1;for(int j=0;j<4&&n!=null;j++){v+=mul*n.val;mul*=10;n=n.next;}a.add(v);}return a;
            }
            public ListNode addTwoNumbers(ListNode x,ListNode y){
                List<Integer>a=blocks(x),b=blocks(y),c=new ArrayList<>();int carry=0;
                for(int i=0;i<Math.max(a.size(),b.size());i++){int z=carry+(i<a.size()?a.get(i):0)+(i<b.size()?b.get(i):0);c.add(z%10000);carry=z/10000;}
                if(carry>0)c.add(carry);ListNode d=new ListNode(0),tail=d;
                for(int i=0;i<c.size();i++){int v=c.get(i);for(int j=0;j<4;j++){tail.next=new ListNode(v%10);tail=tail.next;v/=10;if(i+1==c.size()&&v==0)break;}}
                return d.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2,\"name\":\"addTwoNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,3],[5,6,4]],\"expected\":[7,0,8]},{\"inputs\":[[0],[0]],\"expected\":[0]},{\"inputs\":[[9,9,9,9,9,9,9],[9,9,9,9]],\"expected\":[8,9,9,9,0,0,0,1]}]}";
}
