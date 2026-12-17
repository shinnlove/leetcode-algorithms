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
 * LeetCode 817 · 链表组件 / Linked List Components · Medium
 * 配套笔记  ../LT_0817_链表_链表组件.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3],[0,1,3]] → 2
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1158
 * https://leetcode.cn/problems/linked-list-components/
 * 哈希表 + 链表一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0817.Linked%20List%20Components/README.md
 */
public class LT0817LinkedListComponents {
    /**
     * 解法 1 · 哈希表 + 链表一次遍历
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 连通分量是 $nums$ 中值在链表上连续出现的极大段。 $n≤ 10^4$，把 $nums$ 放入集合后沿链表扫一遍即可，无需建图。 跳过不在集合中的结点；每遇到一段在集合中的连续结点计为一个分量，并滑过整段。分量个数即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0817.Linked%20List%20Components/README.md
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
            public int numComponents(ListNode head, int[] nums) {
                int ans = 0;
                Set<Integer> s = new HashSet<>();
                for (int v : nums) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  [0] → [0,1] → [0,1,3]。
                    s.add(v);
                }
                while (head != null) {
                    while (head != null && !s.contains(head.val)) {
                        head = head.next;
                    }
                    ans += head != null ? 1 : 0;
                    while (head != null && s.contains(head.val)) {
                        head = head.next;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(817, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":817,\"name\":\"numComponents\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2,3],[0,1,3]],\"expected\":2},{\"inputs\":[[0,1,2,3,4],[0,3,1,4]],\"expected\":2}]}";
}
