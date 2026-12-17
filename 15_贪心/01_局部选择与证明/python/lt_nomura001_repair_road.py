# Nomura001 · 修补道路的最少次数 · Nomura 笔试复盘
# 配套笔记  ../LT_Nomura001_贪心_修补道路的最少次数.md
def solutionByPainting(s: str) -> int:
    # 方案一，只创建一次可修改的列表，时间 O(n)，额外空间 O(n)。
    road = list(s)
    n = len(road)
    patches = 0
    for i in range(n):
        if road[i] != "X":
            continue

        # 末尾不足三格时，将补丁往左挪到恰好覆盖最后三格的位置。
        start = min(i, n - 3)
        for j in range(start, start + 3):
            road[j] = "."
        patches += 1
    return patches


def solution(S: str) -> int:
    # 方案二，直接跳过修好的路段。时间 O(n)，额外空间 O(1)。
    n = len(S)
    patches = 0
    i = 0

    # 每次读字符前，i 左边所有的坑都已修好。
    while i < n:
        if S[i] == ".":
            # 好路向前走一格。
            i += 1
        else:
            # 遇到第一个未修的坑，尽量往右覆盖三格。
            patches += 1
            # 若靠近路尾，实际补丁向左挪到合法位置，扫描直接结束。
            i += 3
    return patches


def _check(road: str, expected: int) -> None:
    painted = solutionByPainting(road)
    actual = solution(road)
    if painted != expected or actual != expected:
        raise AssertionError(
            f"length {len(road)}, expected {expected}, painting {painted}, jump {actual}"
        )


if __name__ == "__main__":
    _check(".X..X", 2)
    _check("X.XXXXX.X.", 3)
    _check("XX.XXX..", 2)
    _check("XXXX", 2)
    _check("...", 0)
    _check("..X", 1)
    _check("X.X", 1)
    _check("...XX", 1)
    _check("XXX", 1)
    # 十万格全是坑，最后一块需要与前一块重叠。
    _check("X" * 100000, 33334)
    print(f"Nomura001 OK | .X..X -> painting {solutionByPainting('.X..X')}, jump {solution('.X..X')}")
