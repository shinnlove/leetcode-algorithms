package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.relink;
import java.util.Deque;
import java.util.ArrayDeque;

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
 * LeetCode 1290 · 二进制链表转整数 / Convert Binary Number in a Linked List to Integer · Easy
 * 配套笔记  ../LT_1290_链表_二进制链表转整数.md
 * 遍历链表：链表从高位到低位给出二进制。边走边把已有值左移一位再并上当前位，等价于按位累加。长度不超过 30，不会溢出。不必先收集再换算。
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,1]] → 5
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #737
 * https://leetcode.cn/problems/convert-binary-number-in-a-linked-list-to-integer/
 * 遍历链表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1290.Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1290.%20Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer
 */
public class LT1290ConvertBinaryNumberInALinkedListToInteger {
    /**
     * 解法 1 · 遍历链表
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 链表从高位到低位给出二进制。边走边把已有值左移一位再并上当前位，等价于按位累加。长度不超过 $30$，不会溢出。不必先收集再换算。 我们用变量 $ans$ 记录当前的十进制值，初始值为 $0$。 遍历链表，对于每个结点，将 $ans$ 左移一位，然后再或上当前结点的值。遍历结束后， $ans$ 即为十进制值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1290.Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getDecimalValue(ListNode head) {
                int ans = 0;
                for (; head != null; head = head.next) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 5。
                    ans = ans << 1 | head.val;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1290.%20Convert%20Binary%20Number%20in%20a%20Linked%20List%20to%20Integer
     */
    public static class Method2 {
        public static class Solution {
          public int getDecimalValue(ListNode head) {
            int ans = 0;

            for (; head != null; head = head.next)
              ans = ans * 2 + head.val;

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 单调栈
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/07-Linked-List/3-Advance/1290-convert-binary-number-in-a-linked-list-to-integer/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public int getDecimalValue(ListNode head) {
                ListNode curNode = head;
                Deque<Integer> stack = new ArrayDeque<>();
                while (curNode != null) {
                    stack.addLast(curNode.val);
                    // 样例 1 中，观察本行执行后 curNode 的变化（节选）  链节点(0) → 链节点(1) → null。
                    curNode = curNode.next;
                }

                int res = 0;
                int base = 1;
                while (!stack.isEmpty()) {
                    res += base * stack.removeLast();
                    base *= 2;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1290, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1290,\"name\":\"getDecimalValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,1]],\"expected\":5},{\"inputs\":[[0]],\"expected\":0}]}";
}
