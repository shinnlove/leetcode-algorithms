# TR07 · 酒店价格异常检测 · Traveloka 模拟题
# 配套笔记  ../LT_TR07_滑动窗口_酒店价格异常检测.md
from typing import List


def detectPriceAnomalies(prices: List[int], k: int) -> List[int]:
    # 没有一天拥有完整的 k 天历史。
    if len(prices) <= k:
        return []

    # 避免用 prices[:k] 复制一个新列表，保持常数额外空间。
    total = 0
    for i in range(k):
        total += prices[i]

    result = []
    for i in range(k, len(prices)):
        # 先比较，保证 total 是 [i-k, i) 的和。全程整数运算保留精确边界。
        scaled_price = 5 * k * prices[i]
        if scaled_price < 4 * total or scaled_price > 6 * total:
            result.append(i)

        # 最早一天离开，今天加入。异常价格同样参加后面的比较。
        total -= prices[i - k]
        total += prices[i]
    return result


if __name__ == "__main__":
    sample = [1000, 1000, 1000, 1200, 800, 700, 1100, 1040]
    cases = [
        (sample, 3, [4, 5, 6]),
        ([1000, 800], 1, []),
        ([1000, 1200], 1, []),
        ([1000, 799, 959, 1000], 1, [1, 2]),
        ([2, 3, 2, 3, 4], 2, [4]),
        ([500, 600], 2, []),
        ([500], 3, []),
        ([], 1, []),
        ([1_000_000_000, 1_000_000_000, 800_000_000, 700_000_000], 2, [3]),
        ([1_000_000_000] * 99_999 + [799_999_999], 99_999, [99_999]),
    ]
    for prices, k, expected in cases:
        actual = detectPriceAnomalies(prices, k)
        if actual != expected:
            raise AssertionError((k, expected, actual))
    print("Sample:", detectPriceAnomalies(sample, 3))
    print(f"TR07: {len(cases)} tests passed.")
