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
 * LeetCode 2058 · 找出临界点之间的最小和最大距离 / Find the Minimum and Maximum Number of Nodes Between Critical Points · Medium
 * 配套笔记  ../LT_2058_链表_找出临界点之间的最小和最大距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1]] → [-1,-1]
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #796
 * https://leetcode.cn/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/
 * 直接遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2058.Find%20the%20Minimum%20and%20Maximum%20Number%20of%20Nodes%20Between%20Critical%20Points/README.md
 */
public class LT2058FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints {
    /**
     * 解法 1 · 直接遍历
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 临界点是局部峰或谷。 $n ≤ 10^5$，一次滑窗看相邻三值即可。最大距离是首尾临界点之差，最小距离是相邻临界点间距的最小。 维护第一次与上一次临界下标，边走边更新。不足两个则返回 $[-1,-1]$。 根据题目描述，我们需要找出链表的第一个临界点和最后一个临界点位置 $first$ 和 $last$，这样可以计算出最大距离 $maxDistance = last - first$。对于最小距离 $minDistance$，我们需要遍历链表，计算相邻两个临界点之间的距离，取最小值即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2058.Find%20the%20Minimum%20and%20Maximum%20Number%20of%20Nodes%20Between%20Critical%20Points/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] nodesBetweenCriticalPoints(ListNode head) {
                // 临界点是局部峰或谷。 n \le 10^5，一次滑窗看相邻三值即可。最大距离是首尾临界点之差，最小距离是相邻临界点间距的最小。 维护第一次与上一次临界下标，边走边更新。不足两个则返回 [-1,-1]。
                int[] ans = {1 << 30, 0};
                int first = -1, last = -1;
                for (int i = 0; head.next.next != null; head = head.next, ++i) {
                    int a = head.val, b = head.next.val, c = head.next.next.val;
                    if (b < Math.min(a, c) || b > Math.max(a, c)) {
                        if (last == -1) {
                            first = i;
                            last = i;
                        } else {
                            ans[0] = Math.min(ans[0], i - last);
                            last = i;
                            ans[1] = Math.max(ans[1], last - first);
                        }
                    }
                }
                return first == last ? new int[] {-1, -1} : ans;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2058.%20Find%20the%20Minimum%20and%20Maximum%20Number%20of%20Nodes%20Between%20Critical%20Points
     */
    public static class Method2 {
        public static class Solution {
          public int[] nodesBetweenCriticalPoints(ListNode head) {
            // 1. 给 minDistance 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int minDistance = Integer.MAX_VALUE;
            int firstMaIndex = -1;
            int prevMaIndex = -1;
            int index = 1;
            ListNode prev = head;      // Point to the index 0.
            ListNode curr = head.next; // Point to the index 1.

            while (curr.next != null) {
              if (curr.val > prev.val && curr.val > curr.next.val ||
                  curr.val < prev.val && curr.val < curr.next.val) {
                if (firstMaIndex == -1) // Only assign once.
                  firstMaIndex = index;
                if (prevMaIndex != -1)
                  // 2. minDistance 是滚动维护的历史最小值。新候选 index - prevMaIndex 不能改进时保留原值。
                  minDistance = Math.min(minDistance, index - prevMaIndex);
                prevMaIndex = index;
              }
              prev = curr;
              curr = curr.next;
              ++index;
            }

            if (minDistance == Integer.MAX_VALUE)
              return new int[] {-1, -1};
            return new int[] {minDistance, prevMaIndex - firstMaIndex};
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2058, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2058,\"name\":\"nodesBetweenCriticalPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1]],\"expected\":[-1,-1]},{\"inputs\":[[5,3,1,2,5,1,2]],\"expected\":[1,3]},{\"inputs\":[[1,3,2,2,3,2,2,2,7]],\"expected\":[3,3]}]}";
}
