// TR01 · 最早可入住日期 · Traveloka 模拟题
// 配套笔记  ../LT_TR01_前后缀与差分_最早可入住日期.md
#include <iostream>
#include <stdexcept>
#include <vector>

using std::vector;

int earliestCheckIn(const vector<vector<int>>& bookings, int capacity, int totalDays,
                    int roomsNeeded, int nights) {
    // 1. 差分数组记录每天的占用净变化。第 totalDays 天仍可能有人退房。
    vector<int> diff(totalDays + 1, 0);
    for (const auto& booking : bookings) {
        const int rooms = booking[0], checkIn = booking[1], checkOut = booking[2];
        diff[checkIn] += rooms;
        diff[checkOut] -= rooms;  // 退房日不占当晚库存。
    }

    int occupied = 0;
    int streak = 0;
    for (int day = 0; day < totalDays; ++day) {
        // 2. 对差分数组做前缀累加，恢复当晚实际占用的房间数。
        occupied += diff[day];

        // 3. 客人必须连住，任意一晚不足都会中断计数。
        if (capacity - occupied < roomsNeeded) {
            streak = 0;
            continue;
        }
        ++streak;

        // 4. 第一次住满指定晚数时，从最后一晚反推出最早入住日。
        if (streak == nights) {
            return day - nights + 1;
        }
    }
    return -1;
}

#ifndef TR_NO_MAIN
int main() {
    const vector<vector<int>> sample{{2, 0, 3}, {1, 1, 5}, {2, 4, 6}, {1, 6, 8}};
    const auto check = [](const vector<vector<int>>& bookings, int capacity, int days,
                          int rooms, int nights, int expected) {
        if (earliestCheckIn(bookings, capacity, days, rooms, nights) != expected) {
            throw std::runtime_error("最早入住日与期望值不符");
        }
    };
    check(sample, 4, 8, 2, 3, 5);
    check(sample, 4, 8, 2, 1, 0);
    check(sample, 4, 8, 3, 2, 6);
    check(sample, 4, 8, 3, 3, -1);
    check(sample, 4, 8, 1, 8, 0);
    check(sample, 4, 8, 4, 1, -1);
    check({}, 10, 30, 5, 7, 0);
    check({{1, 2, 4}, {2, 0, 2}}, 2, 4, 1, 2, 2);
    check({{1, 0, 1}, {1, 0, 1}}, 2, 1, 1, 1, -1);
    std::cout << "全部测试通过，示例结果为 " << earliestCheckIn(sample, 4, 8, 2, 3) << '\n';
}
#endif
