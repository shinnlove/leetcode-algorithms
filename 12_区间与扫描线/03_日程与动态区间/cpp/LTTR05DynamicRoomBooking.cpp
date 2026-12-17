// TR05 · 实时预订与取消订单 · Traveloka 模拟题
// 配套笔记  ../LT_TR05_区间与扫描线_实时预订与取消订单.md
#include <iostream>
#include <limits>
#include <map>
#include <stdexcept>
#include <string>

class HotelCalendar {
    struct Stay {
        int rooms, checkIn, checkOut;
    };

    int capacity;
    std::map<int, long long> delta;
    std::map<int, Stay> active;

    void add(int day, long long change) {
        // 合并同日净变化，删除已经归零的端点。
        delta[day] += change;
        if (delta[day] == 0) delta.erase(day);
    }

    void apply(const Stay& stay, int sign) {
        // 预订和撤销互为逆操作，每次都修改两个端点。
        long long rooms = static_cast<long long>(sign) * stay.rooms;
        add(stay.checkIn, rooms);
        add(stay.checkOut, -rooms);
    }

public:
    explicit HotelCalendar(int capacity) : capacity(capacity) {}

    bool book(int id, int rooms, int checkIn, int checkOut) {
        if (id <= 0 || active.count(id) || rooms <= 0 || checkIn < 0
                || checkIn >= checkOut || checkOut > 1'000'000'000) {
            return false;
        }

        // 1. 试订时先不写入 active。
        Stay candidate{rooms, checkIn, checkOut};
        apply(candidate, 1);

        // 2. map 按日期升序遍历。使用 64 位累加器容纳试订峰值。
        long long occupied = 0;
        bool fits = true;
        for (const auto& entry : delta) {
            occupied += entry.second;
            if (occupied > capacity) {
                fits = false;
                break;
            }
        }

        // 3. 遍历结束后再删除或插入端点，避免迭代器失效。
        if (!fits) {
            apply(candidate, -1);
            return false;
        }
        active.emplace(id, candidate);
        return true;
    }

    bool cancel(int id) {
        // 仅有效订单可以释放库存。取消一定不会增加任何一晚的占用量。
        auto it = active.find(id);
        if (it == active.end()) return false;
        apply(it->second, -1);
        active.erase(it);
        return true;
    }
};

#ifndef TR_NO_MAIN
static void check(int step, bool actual, bool expected) {
    if (actual != expected) {
        throw std::runtime_error("Unexpected result at step " + std::to_string(step));
    }
    std::cout << step << ' ' << std::boolalpha << actual << '\n';
}

int main() {
    // 同一个日历连续操作，观察失败回滚、相邻区间、重复取消和编号复用。
    HotelCalendar c(3);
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
    check(12, c.book(106, 3, 23, 1'000'000'000), true);
    check(13, c.book(0, 1, 25, 26), false);
    check(14, c.book(107, 0, 25, 26), false);
    check(15, c.book(107, 1, 25, 25), false);

    // 极端容量下，试订产生的临时前缀和可能为 2^31。
    constexpr int limit = std::numeric_limits<int>::max();
    HotelCalendar large(limit);
    check(16, large.book(1, limit, 0, 2), true);
    check(17, large.book(2, 1, 1, 2), false);
    check(18, large.cancel(1), true);
    check(19, large.book(2, limit, 1, 2), true);
    return 0;
}
#endif
