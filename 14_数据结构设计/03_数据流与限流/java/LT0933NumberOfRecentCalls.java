package com.shinnlove.springall.algorithm.leetcode.design_14.stream;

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
 * LeetCode 933 · 最近的请求次数 / Number of Recent Calls · Easy
 * 配套笔记  ../LT_0933_数据结构设计_最近的请求次数.md
 * 时间递增时队列删除窗口外请求。
 * 手算样例 1（参数列表 → 参考结果）  [["RecentCounter","ping","ping","ping","ping"],[[],[1],[100],[3001],[3002]]] → [null,1,2,3,3]
 * 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
 * 14_数据结构设计 / 03_数据流与限流 · 全局 #173
 * https://leetcode.cn/problems/number-of-recent-calls/
 * 队列、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0933.Number%20of%20Recent%20Calls/README.md
 */
public class LT0933NumberOfRecentCalls {
    /**
     * 解法 1 · 队列
     * $t$ 严格递增，过期请求（小于 $t-3000$）以后也不会再回来。用队列存请求时间，队头过期则弹出，队的大小即窗口内次数。 由题得知，`t` 是严格递增的，当一个元素不满足 `[t - 3000, t]` 条件时，在后续的请求当中，它也不可能满足。 对此，需要将其从记录容器中移除，减少无意义的比较。 可以使用队列。每次将 `t` 进入队尾，同时从队头开始，依次移除小于 `t - 3000` 的元素。然后返回队列的大小（`q.size()`）即可。
     * 单次最坏 O(w)、均摊 O(1)，空间 O(w)，w 为当前 3000ms 时间窗内请求数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0933.Number%20of%20Recent%20Calls/README.md
     */
    public static class Method1 {
        public static class RecentCounter {
            private Deque<Integer> q = new ArrayDeque<>();

            public RecentCounter() {
            }

            public int ping(int t) {
                // 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,100] → [1,100,3001] → [1,100,3001,3002]。
                q.offer(t);
                while (q.peek() < t - 3000) {
                    q.poll();
                }
                return q.size();
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * 队列均摊线性，若希望按历史数组查询，因 $t$ 有序，二分定位 $t-3000$ 的左端，答案为后缀长度。空间仍线性，单次查询多一次对数。 `t` 严格单调递增，非常适合用二分查找来定位 `[t-3000, t]` 的左右边界。
     * 单次 O(log q)，空间 O(q)；当前固定数组容量按题面最多调用次数分配，q 为累计请求数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0933.Number%20of%20Recent%20Calls/README.md
     */
    public static class Method2 {
        public static class RecentCounter {
            private int[] s = new int[10010];
            private int idx;

            public RecentCounter() {
            }

            public int ping(int t) {
                s[idx++] = t;
                return idx - search(t - 3000);
            }

            private int search(int x) {
                int left = 0, right = idx;
                // 1. 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (s[mid] >= x) {
                        // 2. 样例 1 中，观察本行执行后 right 的变化（节选）  0 → 1 → 0 → 1。
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(933, new Class<?>[]{Method1.RecentCounter.class, Method2.RecentCounter.class}, CASES);
    }

    private static final String CASES = "{\"id\":933,\"name\":\"RecentCounter\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"RecentCounter\",\"ping\",\"ping\",\"ping\",\"ping\"],[[],[1],[100],[3001],[3002]]],\"expected\":[null,1,2,3,3]}]}";
}
