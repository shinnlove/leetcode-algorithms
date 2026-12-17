package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 382 · 链表随机节点 / Linked List Random Node · Medium
 * 配套笔记  ../LT_0382_数学与数论_链表随机节点.md
 * 链表蓄水池抽样：遍历第k个节点时以1/k概率将它选为答案，结束后每个节点被保留的概率均为1/n；无需提前知道链表长度。
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #982
 * https://leetcode.cn/problems/linked-list-random-node/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0382.Linked%20List%20Random%20Node/README.md
 */
public class LT0382LinkedListRandomNode {
    /**
     * 解法 1 · 链表上的水塘抽样
     * 链表未知长度，等概率返回一结点值。先数长度再随机下标需两遍。水塘抽样一遍即可。 扫到第 $n$ 个结点时以 $1/n$ 替换答案。每个位置最终被选中的概率均为 $1/n$。
     * 水塘抽样每次取值 O(n)，辅助 O(1)，保存链表头 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0382.Linked%20List%20Random%20Node/README.md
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
            private ListNode head;
            private Random random = new Random();

            public Solution(ListNode head) {
                this.head = head;
            }

            public int getRandom() {
                int ans = 0, n = 0;
                for (ListNode node = head; node != null; node = node.next) {
                    ++n;
                    int x = 1 + random.nextInt(n);
                    if (n == x) {
                        ans = node.val;
                    }
                }
                return ans;
            }
        }

        /**
         * Your Solution object will be instantiated and called as such:
         * Solution obj = new Solution(head);
         * int param_1 = obj.getRandom();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(382, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":382,\"name\":\"Solution\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Solution\",\"getRandom\",\"getRandom\",\"getRandom\",\"getRandom\",\"getRandom\"],[[[1,2,3]],[],[],[],[],[]]],\"expected\":[null,1,3,2,2,3]}]}";
}
