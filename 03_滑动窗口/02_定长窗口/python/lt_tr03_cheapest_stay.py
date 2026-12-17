# TR03 · 连续入住的最低价格 · Traveloka 模拟题
# 配套笔记  ../LT_TR03_滑动窗口_连续入住的最低价格.md
def cheapestStay(prices: list, nights: int) -> list:
    # 1. 没有完整的入住区间时，先返回约定的失败结果。
    if nights <= 0 or nights > len(prices):
        return [-1, -1]

    # 2. 手动累加首个窗口，不创建切片，可以保持额外空间为常数。
    window = 0
    for day in range(nights):
        window += prices[day]
    best_day, min_cost = 0, window

    # 3. 从第二个窗口起，每次移出一晚、加入一晚。
    for right in range(nights, len(prices)):
        window -= prices[right - nights]
        window += prices[right]

        # 4. 新入住日紧跟在被移出的那一晚之后。同价保留先找到的日期。
        if window < min_cost:
            min_cost = window
            best_day = right - nights + 1
    return [best_day, min_cost]


def main():
    sample = [15000, 11000, 9000, 13000, 9000, 9000, 18000]
    cases = [
        (sample, 3, [2, 31000]),
        ([100, 800, 100], 2, [0, 900]),
        ([800, 0, 0, 400], 1, [1, 0]),
        ([400, 300, 200], 3, [0, 900]),
        ([400, 300, 200], 2, [1, 500]),
        ([700, 800], 3, [-1, -1]),
        ([], 1, [-1, -1]),
        (sample, 0, [-1, -1]),
        (sample, -1, [-1, -1]),
        ([10**9] * 100_000, 100_000, [0, 10**14]),
    ]
    for prices, nights, expected in cases:
        actual = cheapestStay(prices, nights)
        if actual != expected:
            raise AssertionError(f"期望 {expected}，实际 {actual}")
    print("全部测试通过，示例结果为", cheapestStay(sample, 3))


if __name__ == "__main__":
    main()
