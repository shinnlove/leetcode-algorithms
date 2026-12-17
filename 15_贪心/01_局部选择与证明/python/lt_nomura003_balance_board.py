# Nomura003 · 平衡双色棋盘的最少替换次数 · Nomura 笔试复盘
# 配套笔记  ../LT_Nomura003_贪心_平衡双色棋盘的最少替换次数.md
# 推荐写法。用必填次数和第一行的差值直接计算最优解。
def solution(row1: str, row2: str) -> int:
    forced = 0  # 只有一个问号的列，每列必须填一格
    free = 0    # 两格都是问号的列，可以留空
    diff = 0    # 按列补完必填格后，第一行的红格数减白格数

    for top, bottom in zip(row1, row2):
        # 1. 两格都空时，本列已经平衡，先保留给最后调节行差值。
        if top == bottom == "?":
            free += 1
            continue

        # 2. 排除双问号后，两个字符相等只能是 RR 或 WW，无法修改。
        if top == bottom:
            return -1

        # 3. 单问号必须补成另一种颜色。只需推断上格的最终颜色。
        if top == "?":
            top = "W" if bottom == "R" else "R"
            forced += 1
        elif bottom == "?":
            forced += 1

        # 4. 此列上下颜色相反，第二行的差值始终是第一行的相反数。
        diff += 1 if top == "R" else -1

    # 5. 启用一个空列必须同时填两格，且最多消除 1 点行差值。
    need = abs(diff)
    return -1 if need > free else forced + 2 * need


# 保留逐行计数的思路。先数原来的问号，再减掉最后可以留下的问号。
def solutionByCounts(row1: str, row2: str) -> int:
    initial_questions_top = initial_questions_bottom = 0
    top_red = top_white = bottom_red = bottom_white = 0
    free = 0

    for top, bottom in zip(row1, row2):
        # 1. 先统计原始问号，避免漏掉接下来被强制填色的那一格。
        if top == "?":
            initial_questions_top += 1
        if bottom == "?":
            initial_questions_bottom += 1

        # 2. 保留空列，拒绝固定同色列，补出单问号列的唯一合法颜色。
        if top == bottom == "?":
            free += 1
            continue
        if top == bottom:
            return -1
        if top == "?":
            top = "W" if bottom == "R" else "R"
        elif bottom == "?":
            bottom = "W" if top == "R" else "R"

        # 3. 此时两个格子都有颜色，分别记录两行的红白数量。
        if top == "R":
            top_red += 1
        else:
            top_white += 1
        if bottom == "R":
            bottom_red += 1
        else:
            bottom_white += 1

    # 4. 空列在每行各提供一个空格。补齐红白差值后，其余空格可保留。
    remaining_top = free - abs(top_white - top_red)
    remaining_bottom = free - abs(bottom_white - bottom_red)
    if remaining_top < 0 or remaining_bottom < 0:
        return -1

    # 5. 每行填色次数 = 该行原有问号数 - 最终保留问号数。
    return (initial_questions_top - remaining_top) + (
        initial_questions_bottom - remaining_bottom
    )


if __name__ == "__main__":
    cases = [
        # 题目给出的五组样例。
        ("W?WR?", "R??W?", 3),
        ("R?R??", "??W??", 5),
        ("RR?", "?R?", -1),
        ("WWW??", "RRR??", -1),
        ("?RW?WR", "?WR?RW", 0),
        # 单列、全部留空、上下各有一格必填、空列刚好够用、固定同色。
        ("?", "?", 0),
        ("R", "W", -1),
        ("???", "???", 0),
        ("?W", "W?", 2),
        ("R?", "W?", 2),
        ("W?", "R?", 2),
        ("W", "W", -1),
    ]
    for i, (row1, row2, expected) in enumerate(cases):
        actual = solution(row1, row2)
        by_counts = solutionByCounts(row1, row2)
        if actual != expected or by_counts != expected:
            raise AssertionError(
                f"{row1} / {row2} expected {expected}, "
                f"solution={actual}, solutionByCounts={by_counts}"
            )
        if i == 0:
            print("Sample:", actual)
    print(f"All {len(cases)} tests passed for both solutions.")
