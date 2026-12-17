# Nomura002 · 篮球移入连续箱位的最少次数 · Nomura 笔试复盘
# 配套笔记  ../LT_Nomura002_滑动窗口_篮球移入连续箱位的最少次数.md
def solutionBySpan(A: list) -> int:
    # 方法一：把“连续三个球的最小跨度”推广到 k 个球。
    positions = sorted(A)  # 返回排序副本，保持原输入不变。
    n = len(positions)

    def can_keep(k: int) -> bool:
        # 选定左端后，紧挨着取满 k 个球能让跨度最小。
        for left in range(n - k + 1):
            right = left + k - 1
            # 箱号两端都算在内，实际需要的箱子数是跨度加一。
            # 找到一组跨度 < n，就证明最小跨度也 < n。
            if positions[right] - positions[left] < n:
                return True
        return False

    # 能保留 k 个就一定能保留更少的球，故可二分最大的可行 k。
    low, high = 1, n
    while low < high:
        k = (low + high + 1) // 2  # 向上取整，确保只剩两个值时仍能缩小范围。
        if can_keep(k):
            low = k
        else:
            high = k - 1
    return n - low  # 其余的球各搬一次。


def solution(A: list) -> int:
    # 方法二：目标区间有 n 个箱子，直接找出能覆盖的最多球数。
    positions = sorted(A)
    n = len(positions)
    left = 0
    max_kept = 0
    for right in range(n):
        # 右端加入新球后，若跨度过大，就从左端逐个移出。
        # 以后右端只会更远，已经移出的左端无需再考察。
        while positions[right] - positions[left] >= n:
            left += 1

        # 用下标差求球数。两端都包含在窗口里，所以要加一。
        max_kept = max(max_kept, right - left + 1)
    return n - max_kept


def movePlan(A: list) -> list:
    """返回 (源箱号, 目标箱号) 列表，保留所有已在目标区间内的球。"""
    positions = sorted(A)
    n = len(positions)
    left = kept = 0
    start = 1
    for right, box in enumerate(positions):
        while box - positions[left] >= n:
            left += 1
        # 1. 记录第一个最优窗口。若右端越界，向左平移到合法范围。
        if right - left + 1 > kept:
            kept = right - left + 1
            start = min(positions[left], 1_000_000_000 - n + 1)

    # 2. 窗口内的球不动，按源箱号列出要移入的球。
    outside = [x for x in positions if x < start or x >= start + n]

    # 3. 顺序扫描目标区间，跳过已有球的箱子，每个空位只使用一次。
    plan = []
    i = 0
    for target in range(start, start + n):
        while i < n and positions[i] < target:
            i += 1
        if i == n or positions[i] != target:
            plan.append((outside[len(plan)], target))
    return plan


def main():
    sample = [6, 4, 1, 7, 10]
    cases = [
        (sample, 2),
        ([1, 3, 8, 10, 12, 13, 17, 19], 4),
        ([2, 5, 9, 14, 15], 3),
        ([2, 5, 9, 13, 15, 17], 3),
        ([2, 7, 9, 11, 15, 17, 18, 21, 22], 4),
        ([2, 1], 0),
        ([1, 3, 5], 1),
        ([1, 2, 4, 5, 7], 1),
        ([42], 0),
        ([1_000_000_000, 1, 999_999_999], 1),
        ([1, 4, 7], 2),
    ]
    for boxes, expected in cases:
        original = boxes.copy()
        for solve in (solutionBySpan, solution):
            actual = solve(boxes)
            if boxes != original:
                raise AssertionError(f"{solve.__name__} 修改了输入")
            if actual != expected:
                raise AssertionError(f"{solve.__name__} 对 {boxes} 期望 {expected}，实际 {actual}")
    # 两端都有球需要移入、已连续、窗口贴近最大箱号。
    for boxes, expected in [
        (sample, [(1, 5), (10, 8)]),
        ([2, 1], []),
        ([1_000_000_000, 1, 999_999_999], [(1, 999_999_998)]),
    ]:
        if movePlan(boxes) != expected:
            raise AssertionError(f"搬移计划不正确 {boxes}")
    print(f"两种解法全部测试通过，示例最少搬动 {solution(sample)} 次")


if __name__ == "__main__":
    main()
