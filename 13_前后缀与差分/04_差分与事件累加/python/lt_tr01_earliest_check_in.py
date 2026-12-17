# TR01 · 最早可入住日期 · Traveloka 模拟题
# 配套笔记  ../LT_TR01_前后缀与差分_最早可入住日期.md
def earliestCheckIn(bookings: list, capacity: int, totalDays: int,
                    roomsNeeded: int, nights: int) -> int:
    # 1. 每笔订单只在两个日期改变占用量。多留一格，接住最后一天的退房。
    diff = [0] * (totalDays + 1)
    for rooms, check_in, check_out in bookings:
        diff[check_in] += rooms
        diff[check_out] -= rooms  # 退房当天不占当晚的房间。

    occupied = 0
    streak = 0
    for day in range(totalDays):
        # 2. 累加截至当晚的净变化，得到实际占用量。
        occupied += diff[day]

        # 3. 只累计末尾连续够住的晚数，中间一旦断开就重新计数。
        if capacity - occupied < roomsNeeded:
            streak = 0
            continue
        streak += 1

        # 4. day 也是入住的一晚，故起点为 day - (nights - 1)。
        if streak == nights:
            return day - nights + 1
    return -1


def main():
    sample = [[2, 0, 3], [1, 1, 5], [2, 4, 6], [1, 6, 8]]
    cases = [
        (sample, 4, 8, 2, 3, 5),
        (sample, 4, 8, 2, 1, 0),
        (sample, 4, 8, 3, 2, 6),
        (sample, 4, 8, 3, 3, -1),
        (sample, 4, 8, 1, 8, 0),
        (sample, 4, 8, 4, 1, -1),
        ([], 10, 30, 5, 7, 0),
        ([[1, 2, 4], [2, 0, 2]], 2, 4, 1, 2, 2),
        ([[1, 0, 1], [1, 0, 1]], 2, 1, 1, 1, -1),
    ]
    for bookings, capacity, days, rooms, nights, expected in cases:
        actual = earliestCheckIn(bookings, capacity, days, rooms, nights)
        if actual != expected:
            raise AssertionError(f"期望 {expected}，实际 {actual}")
    print("全部测试通过，示例结果为", earliestCheckIn(sample, 4, 8, 2, 3))


if __name__ == "__main__":
    main()
