package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;

// TR08 · 为所有订单分配具体房间号 · Traveloka 模拟题
// 配套笔记  ../LT_TR08_堆与TopK_为所有订单分配具体房间号.md
import java.util.Arrays;
import java.util.PriorityQueue;

public class LTTR08AssignHotelRooms {
    public static int[] assignRooms(int[][] bookings) {
        int n = bookings.length;
        int[] answer = new int[n];

        // 1. 只排序原下标。同一天到店的订单，原下标小的先选房。
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (i, j) -> {
            int byDate = Integer.compare(bookings[i][0], bookings[j][0]);
            return byDate != 0 ? byDate : Integer.compare(i, j);
        });

        // 2. 两个堆分别回答“谁最早退房”和“哪间空房的编号最小”。
        // busy 的每个元素是 {退房日, 房号}。同日退房的先后顺序不影响结果。
        PriorityQueue<int[]> busy = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> free = new PriorityQueue<>();
        int nextId = 1;

        for (int i : order) {
            int checkIn = bookings[i][0];
            int checkOut = bookings[i][1];

            // 3. 退房当天即可复用。把已退的房间全部归还，再比较房号。
            while (!busy.isEmpty() && busy.peek()[0] <= checkIn) {
                int[] finished = busy.poll();
                free.offer(finished[1]);
            }

            // 4. 旧房号都小于 nextId，只有旧房全满时才开新房。
            int room = free.isEmpty() ? nextId++ : free.poll();

            // 5. 按原下标写答案，并记住这间房下一次何时可用。
            answer[i] = room;
            busy.offer(new int[]{checkOut, room});
        }
        return answer;
    }

    private static void check(int[][] bookings, int[] expected) {
        int[] actual = assignRooms(bookings);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("Expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        // 示例覆盖乱序、同日到店，以及最早退房的房号未必最小。
        int[][] sample = {{5, 7}, {1, 5}, {1, 3}, {5, 6}, {2, 8}};
        check(sample, new int[]{1, 1, 2, 2, 3});
        System.out.println("Sample: " + Arrays.toString(assignRooms(sample)));

        check(new int[0][2], new int[0]);
        check(new int[][]{{42, 43}}, new int[]{1});
        check(new int[][]{{1, 2}, {2, 3}, {3, 4}}, new int[]{1, 1, 1});
        check(new int[][]{{7, 10}, {7, 8}, {7, 9}}, new int[]{1, 2, 3});
        check(new int[][]{{1, 3}, {1, 2}, {3, 7}, {4, 5}}, new int[]{1, 2, 1, 2});
        check(new int[][]{{3, 5}, {1, 4}, {1, 4}, {4, 6}}, new int[]{3, 1, 2, 1});
        check(new int[][]{{999_999_999, 1_000_000_000}, {1, 2}}, new int[]{1, 1});
        System.out.println("All 8 tests passed.");
    }
}
