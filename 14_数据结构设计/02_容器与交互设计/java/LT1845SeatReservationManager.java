package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1845 · 座位预约管理系统 / Seat Reservation Manager · Medium
 * 配套笔记  ../LT_1845_数据结构设计_座位预约管理系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1750
 * https://leetcode.cn/problems/seat-reservation-manager/
 * 优先队列（小根堆）、Ordered Set、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1845.Seat%20Reservation%20Manager/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/seat-reservation-manager.md
 */
public class LT1845SeatReservationManager {
    /**
     * 解法 1 · 优先队列（小根堆）
     * 要反复取出当前最小的空闲座位，并支持归还。若每次在布尔数组上扫描最小空位，单次可达 $O(n)$，操作次数大时偏慢。 把全部空闲编号放进小根堆， $reserve$ 弹出堆顶， $unreserve$ 把编号推回。两端操作均为对数时间。
     * 时间复杂度方面，初始化的时间复杂度为 O(n) 或 O(n log n)， reserve 和 unreserve 方法的时间复杂度均为 O(log n)。空间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1845.Seat%20Reservation%20Manager/README.md
     */
    public static class Method1 {
        public static class SeatManager {
            private PriorityQueue<Integer> q = new PriorityQueue<>();

            public SeatManager(int n) {
                for (int i = 1; i <= n; ++i) {
                    // 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                    q.offer(i);
                }
            }

            public int reserve() {
                return q.poll();
            }

            public void unreserve(int seatNumber) {
                q.offer(seatNumber);
            }
        }

        /**
         * Your SeatManager object will be instantiated and called as such:
         * SeatManager obj = new SeatManager(n);
         * int param_1 = obj.reserve();
         * obj.unreserve(seatNumber);
         */
    }

    /**
     * 解法 2 · Ordered Set
     * An ordered set (like TreeSet or SortedSet) keeps elements sorted and allows efficient retrieval of the minimum. Similar to the optimal min-heap approach, we lazily track unreserved seats. The ordered set provides O(log n) insertion, deletion, and minimum retrieval, making it a clean alternative to the heap.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/seat-reservation-manager.md
     */
    public static class Method2 {
        public static class SeatManager {
            private TreeSet<Integer> available;
            private int nextSeat;

            public SeatManager(int n) {
                available = new TreeSet<>();
                nextSeat = 1;
            }

            public int reserve() {
                if (!available.isEmpty()) {
                    return available.pollFirst();
                }
                return nextSeat++;
            }

            public void unreserve(int seatNumber) {
                // 样例 1 中，观察本行执行后 available 的变化（节选）  [2] → [5]。
                available.add(seatNumber);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The simplest way to manage seat reservations is to track each seat's status with a boolean array. When someone reserves, we scan from the beginning to find the first unreserved seat. When someone unreserves, we simply mark that seat as available again. This guarantees we always return the smallest available seat number, but the linear scan makes reservations slow for large numbers of seats.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/seat-reservation-manager.md
     */
    public static class Method3 {
        public static class SeatManager {
            private boolean[] seats;

            public SeatManager(int n) {
                seats = new boolean[n];
            }

            public int reserve() {
                for (int i = 0; i < seats.length; i++) {
                    if (!seats[i]) {
                        seats[i] = true;
                        return i + 1;
                    }
                }
                return -1;
            }

            public void unreserve(int seatNumber) {
                seats[seatNumber - 1] = false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1845, new Class<?>[]{Method1.SeatManager.class, Method2.SeatManager.class, Method3.SeatManager.class}, CASES);
    }

    private static final String CASES = "{\"id\":1845,\"name\":\"SeatManager\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"SeatManager\",\"reserve\",\"reserve\",\"unreserve\",\"reserve\",\"reserve\",\"reserve\",\"reserve\",\"unreserve\"],[[5],[],[],[2],[],[],[],[],[5]]],\"expected\":[null,1,2,null,2,3,4,5,null]}]}";
}
