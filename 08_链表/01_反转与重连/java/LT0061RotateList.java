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
 * LeetCode 61 · 旋转链表 / Rotate List · Medium
 * 配套笔记  ../LT_0061_链表_旋转链表.md
 * 首尾成环后按长度取新断点。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],2] → [4,5,1,2,3]
 * 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
 * 08_链表 / 01_反转与重连 · 全局 #154
 * https://leetcode.cn/problems/rotate-list/
 * 快慢指针 + 链表拼接
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0061.Rotate%20List/README.md
 */
public class LT0061RotateList {
    /**
     * 解法 1 · 快慢指针 + 链表拼接
     * 链表没有随机下标，若拷入数组再右移重建，节点数 $n ≤ 500$，额外空间可以接受。然而 $k$ 最大可达 $2 × 10^9$，不能按次旋转。 注意到向右旋转 $k$ 次与旋转 $k \bmod n$ 次等价，新的头节点即为倒数第 $k$ 个节点。因此需要先求出 $n$，再定位断开位置。为此可以让快指针先走出有效的 $k$ 步，再与慢指针同步前进，直至快指针到达尾节点，此时慢指针恰停在新头的前驱。随后只需改动若干指针即可完成拼接，额外空间为 $O(1)$。 我们先判断链表节点数是否小于 $2$，如果是，直接返回 $head$ 即可。 否则，我们先统计链表节点数 $n$，然后将 $k$ 对 $n$ 取模，得到 $k$ 的有效值。 如果 $k$ 的有效值为 $0$，说明链表不需要旋转，直接返回 $head$ 即可。 否则，我们用快慢指针，让快指针先走 $k$ 步，然后快慢指针同时走，直到快指针走到链表尾部，此时慢指针的下一个节点就是新的链表头节点。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0061.Rotate%20List/README.md
     */
    public static class Method1 {
        public static class Solution {
            public ListNode rotateRight(ListNode head, int k) {
                // 链表没有随机下标，若拷入数组再右移重建，节点数 n \le 500，额外空间可以接受。然而 k 最大可达 2 \times 10^9，不能按次旋转。 注意到向右旋转 k 次与旋转 k \bmod n 次等价，新的头节点即为倒数第 k 个节点。因此需要先求出 n，再定位断开位置。为此可以让快指针先走出有效的 k 步，再与慢指针同步前进，直至快指针到达尾节点，此时慢指针恰停在新头的前驱。随后只需改动若干指针即可完成拼接，额外空间为 O(1)。
                if (head == null || head.next == null) {
                    return head;
                }
                ListNode cur = head;
                int n = 0;
                for (; cur != null; cur = cur.next) {
                    n++;
                }
                k %= n;
                if (k == 0) {
                    return head;
                }
                ListNode fast = head;
                ListNode slow = head;
                while (k-- > 0) {
                    // 1. 样例 1 中，观察本行执行后 fast 的变化（节选）  链节点(2) → 链节点(3)。
                    fast = fast.next;
                }
                while (fast.next != null) {
                    fast = fast.next;
                    slow = slow.next;
                }
                ListNode ans = slow.next;
                // 2. 把 slow 的后继改为 null。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                slow.next = null;
                fast.next = head;
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(61, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":61,\"name\":\"rotateRight\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],2],\"expected\":[4,5,1,2,3]},{\"inputs\":[[0,1,2],4],\"expected\":[2,0,1]}]}";
}
