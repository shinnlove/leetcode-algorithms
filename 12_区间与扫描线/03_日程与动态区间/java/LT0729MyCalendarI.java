package com.shinnlove.springall.algorithm.leetcode.interval_12.calendar;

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
 * LeetCode 729 · 我的日程安排表 I / My Calendar I · Medium
 * 配套笔记  ../LT_0729_区间与扫描线_我的日程安排表_I.md
 * 有序集合：日程不可重叠，端点可达 10^9，调用约 1000 次。每次与已预订区间线性比较可以通过，但查找插入点更适合有序结构。
 * 手算样例 1（参数列表 → 参考结果）  [["MyCalendar","book","book","book"],[[],[10,20],[15,25],[20,30]]] → [null,true,false,true]
 * 自测  试着先加入一个冲突区间，再提交一个合法区间。失败的更新是否会影响下一次决策？
 * 12_区间与扫描线 / 03_日程与动态区间 · 全局 #530
 * https://leetcode.cn/problems/my-calendar-i/
 * 有序集合、Iteration、二分查找 Tree
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0729.My%20Calendar%20I/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/my-calendar-i.md
 */
public class LT0729MyCalendarI {
    /**
     * 解法 1 · 有序集合
     * 日程不可重叠，端点可达 $10^9$，调用约 $1000$ 次。每次与已预订区间线性比较可以通过，但查找插入点更适合有序结构。 将区间按结束时间排序后，与 $[start,end)$ 相交的只可能是「第一个结束时间大于 $start$」的那一段：若其开始时间仍小于 $end$，则冲突。 有序字典以 $end$ 为键、起点为值。 $bisect\_right(start)$ 定位后做一次相交判断，通过则写入。单次 $O(log n)$。 我们可以使用有序集合来存储日程安排，有序集合可以在 $O(log n)$ 的时间内完成插入、删除、查找操作。有序集合中的元素，按照日程安排的 $endTime$ 从小到大排序。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为日程安排的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0729.My%20Calendar%20I/README.md
     */
    public static class Method1 {
        public static class MyCalendar {
            private final TreeMap<Integer, Integer> tm = new TreeMap<>();

            public MyCalendar() {
            }

            public boolean book(int startTime, int endTime) {
                // 日程不可重叠，端点可达 10^9，调用约 1000 次。每次与已预订区间线性比较可以通过，但查找插入点更适合有序结构。 将区间按结束时间排序后，与 [start,end) 相交的只可能是「第一个结束时间大于 start」的那一段：若其开始时间仍小于 end，则冲突。 有序字典以 end 为键、起点为值。 bisect\_right(start) 定位后做一次相交判断，通过则写入。单次 O(\log n)。
                Map.Entry<Integer,Integer> e = tm.ceilingEntry(startTime + 1);
                if (e != null && e.getValue() < endTime) {
                    return false;
                }
                // 样例 1 中，观察本行执行后 tm 的变化（节选）  {20:10} → {20:10,30:20}。
                tm.put(endTime, startTime);
                return true;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * Two events overlap if one starts before the other ends and vice versa. For each new booking request, we need to check whether it conflicts with any existing event. We can store all booked events in a list and iterate through them to detect overlaps. If no conflict is found, we add the new event to the list.
     * 时间: O(n) for each book() function call. 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/my-calendar-i.md
     */
    public static class Method2 {
        public static class MyCalendar {
            private List<int[]> events;

            public MyCalendar() {
                events = new ArrayList<>();
            }

            public boolean book(int startTime, int endTime) {
                for (int[] event : events) {
                    if (startTime < event[1] && event[0] < endTime) {
                        return false;
                    }
                }
                events.add(new int[]{startTime, endTime});
                return true;
            }
        }
    }

    /**
     * 解法 3 · 二分查找 Tree
     * We can organize events in a binary search tree where each node represents a booked interval. The tree is ordered by start times: intervals that end before a node's start time go to the left subtree, and intervals that start after a node's end time go to the right subtree. When inserting a new interval, we traverse the tree to find where it fits without overlapping any existing node. If it overlaps with a node during travers…
     * 时间: O(log n) in average case, O(n) in worst case for each book() function call. 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/my-calendar-i.md
     */
    public static class Method3 {
        public static class TreeNode {
            int start, end;
            TreeNode left, right;

            TreeNode(int start, int end) {
                this.start = start;
                this.end = end;
                this.left = null;
                this.right = null;
            }
        }

        public static class MyCalendar {
            private TreeNode root;

            public MyCalendar() {
                root = null;
            }

            private boolean insert(TreeNode node, int start, int end) {
                if (end <= node.start) {
                    if (node.left == null) {
                        node.left = new TreeNode(start, end);
                        return true;
                    }
                    return insert(node.left, start, end);
                } else if (start >= node.end) {
                    if (node.right == null) {
                        node.right = new TreeNode(start, end);
                        return true;
                    }
                    return insert(node.right, start, end);
                }
                return false;
            }

            public boolean book(int startTime, int endTime) {
                if (root == null) {
                    root = new TreeNode(startTime, endTime);
                    return true;
                }
                return insert(root, startTime, endTime);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(729, new Class<?>[]{Method1.MyCalendar.class, Method2.MyCalendar.class, Method3.MyCalendar.class}, CASES);
    }

    private static final String CASES = "{\"id\":729,\"name\":\"MyCalendar\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"MyCalendar\",\"book\",\"book\",\"book\"],[[],[10,20],[15,25],[20,30]]],\"expected\":[null,true,false,true]}]}";
}
