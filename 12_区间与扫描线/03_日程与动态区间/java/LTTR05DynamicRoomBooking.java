package com.shinnlove.springall.algorithm.leetcode.interval_12.calendar;

// TR05 · 实时预订与取消订单 · Traveloka 模拟题
// 配套笔记  ../LT_TR05_区间与扫描线_实时预订与取消订单.md
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class LTTR05DynamicRoomBooking {
    public static class HotelCalendar {
        private record Stay(int rooms, int checkIn, int checkOut) {}

        private final int capacity;
        private final TreeMap<Integer, Long> delta = new TreeMap<>();
        private final Map<Integer, Stay> active = new HashMap<>();

        public HotelCalendar(int capacity) {
            this.capacity = capacity;
        }

        // 同一天的退房和入住先合并。净变化为 0 时，无需保留这个日期。
        private void add(int day, long change) {
            long value = delta.getOrDefault(day, 0L) + change;
            if (value == 0) delta.remove(day);
            else delta.put(day, value);
        }

        // sign = +1 预订，sign = -1 撤销。两端总是成对修改。
        private void apply(Stay stay, int sign) {
            long rooms = (long) sign * stay.rooms();
            add(stay.checkIn(), rooms);
            add(stay.checkOut(), -rooms);
        }

        public boolean book(int id, int rooms, int checkIn, int checkOut) {
            if (id <= 0 || active.containsKey(id) || rooms <= 0
                    || checkIn < 0 || checkIn >= checkOut || checkOut > 1_000_000_000) {
                return false;
            }

            // 1. 暂时加入两个端点，先不登记订单。
            Stay candidate = new Stay(rooms, checkIn, checkOut);
            apply(candidate, 1);

            // 2. 前缀和是该日晚上已经占用的房间数。试订时可能超过 int 上限。
            long occupied = 0;
            boolean fits = true;
            for (long change : delta.values()) {
                occupied += change;
                if (occupied > capacity) {
                    fits = false;
                    break;
                }
            }

            // 3. 结束遍历后再修改 TreeMap。超量则撤销，否则登记。
            if (!fits) {
                apply(candidate, -1);
                return false;
            }
            active.put(id, candidate);
            return true;
        }

        public boolean cancel(int id) {
            // 删除并取回原订单。第二次取消时已经取不到了。
            Stay stay = active.remove(id);
            if (stay == null) return false;
            apply(stay, -1);
            return true;
        }
    }

    private static void check(int step, boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError("step " + step + ": expected " + expected + ", got " + actual);
        }
        System.out.println(step + " " + actual);
    }

    public static void main(String[] args) {
        // 前 12 步全在同一个日历上运行，后续操作能发现之前漏掉的回滚。
        HotelCalendar c = new HotelCalendar(3);
        check(1, c.book(101, 2, 20, 23), true);
        check(2, c.book(102, 1, 21, 22), true);
        check(3, c.book(103, 1, 20, 22), false);
        check(4, c.book(103, 1, 20, 21), true);
        check(5, c.book(104, 3, 23, 25), true);
        check(6, c.book(102, 1, 25, 26), false);
        check(7, c.cancel(102), true);
        check(8, c.cancel(102), false);
        check(9, c.book(102, 1, 21, 23), true);
        check(10, c.book(105, 1, 21, 22), false);
        check(11, c.cancel(104), true);
        check(12, c.book(106, 3, 23, 1_000_000_000), true);
        check(13, c.book(0, 1, 25, 26), false);
        check(14, c.book(107, 0, 25, 26), false);
        check(15, c.book(107, 1, 25, 25), false);

        // 极端容量下，试订产生的临时前缀和可能为 2^31。
        HotelCalendar large = new HotelCalendar(Integer.MAX_VALUE);
        check(16, large.book(1, Integer.MAX_VALUE, 0, 2), true);
        check(17, large.book(2, 1, 1, 2), false);
        check(18, large.cancel(1), true);
        check(19, large.book(2, Integer.MAX_VALUE, 1, 2), true);
    }
}
