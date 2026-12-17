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
 * LeetCode 1634 · 求两个多项式链表的和 / Add Two Polynomials Represented as Linked Lists · Medium
 * 配套笔记  ../LT_1634_链表_求两个多项式链表的和.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1]],[[1,0]]] → [[1,1],[1,0]]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1715
 * https://leetcode.cn/problems/add-two-polynomials-represented-as-linked-lists/
 * 遍历链表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1634.Add%20Two%20Polynomials%20Represented%20as%20Linked%20Lists/README.md
 */
public class LT1634AddTwoPolynomialsRepresentedAsLinkedLists {
    public PolyNode addPoly(PolyNode poly1, PolyNode poly2) {
        return new Method1.Solution().addPoly(poly1, poly2);
    }

    /**
     * 解法 1 · 遍历链表
     * 两表均按幂次严格递减，类似合并有序链表：比较当前指数，较大者直接接到结果，相等则合并系数。 系数和为零时该项消失，不能产生零结点。一侧耗尽后把另一侧剩余整段接上。 哑结点串起结果，保证头结点处理与中间结点一致。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为两个链表中节点数的较大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1634.Add%20Two%20Polynomials%20Represented%20as%20Linked%20Lists/README.md
     */
    public static class Method1 {
        /**
         * Definition for polynomial singly-linked list.
         * class PolyNode {
         *     int coefficient, power;
         *     PolyNode next = null;

         *     PolyNode() {}
         *     PolyNode(int x, int y) { this.coefficient = x; this.power = y; }
         *     PolyNode(int x, int y, PolyNode next) { this.coefficient = x; this.power = y; this.next =
         next; }
         * }
         */

        public static class Solution {
            public PolyNode addPoly(PolyNode poly1, PolyNode poly2) {
                // 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
                PolyNode dummy = new PolyNode();
                PolyNode curr = dummy;
                while (poly1 != null && poly2 != null) {
                    if (poly1.power > poly2.power) {
                        // 2. 把 curr 的后继改为 poly1。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        curr.next = poly1;
                        poly1 = poly1.next;
                        curr = curr.next;
                    } else if (poly1.power < poly2.power) {
                        // 3. 把 curr 的后继改为 poly2。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                        curr.next = poly2;
                        poly2 = poly2.next;
                        curr = curr.next;
                    } else {
                        int c = poly1.coefficient + poly2.coefficient;
                        if (c != 0) {
                            curr.next = new PolyNode(c, poly1.power);
                            curr = curr.next;
                        }
                        poly1 = poly1.next;
                        poly2 = poly2.next;
                    }
                }
                if (poly1 == null) {
                    curr.next = poly2;
                }
                if (poly2 == null) {
                    curr.next = poly1;
                }
                return dummy.next;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1634, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1634,\"name\":\"addPoly\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1]],[[1,0]]],\"expected\":[[1,1],[1,0]]},{\"inputs\":[[[2,2],[4,1],[3,0]],[[3,2],[-4,1],[-1,0]]],\"expected\":[[5,2],[2,0]]},{\"inputs\":[[[1,2]],[[-1,2]]],\"expected\":[]}]}";
}
