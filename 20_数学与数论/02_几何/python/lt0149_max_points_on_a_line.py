# LeetCode 149 · 直线上最多的点数 / Max Points on a Line · Hard
# 配套笔记  ../LT_0149_数学与数论_直线上最多的点数.md
# 用约分后的斜率对计数，处理垂直线与符号。
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,3]]] → 3
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #232
# https://leetcode.cn/problems/max-points-on-a-line/
# 暴力枚举、枚举 + 哈希表、数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0149.Max%20Points%20on%20a%20Line/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-points-on-a-line.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 暴力枚举
# 求共线点的最大个数。点互不相同， $n$ 较小，枚举两点确定直线再扫其余点是否共线，用叉积避免除法，时间 $O(n^3)$ 可以过。 我们可以枚举任意两个点 $(x_1, y_1), (x_2, y_2)$，把这两个点连成一条直线，那么此时这条直线上的点的个数就是 2，接下来我们再枚举其他点 $(x_3, y_3)$，判断它们是否在同一条直线上，如果在，那么直线上的点的个数就加 1，如果不在，那么直线上的点的个数不变。找出所有直线上的点的个数的最大值，即为答案。
# 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 是数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0149.Max%20Points%20on%20a%20Line/README.md
class SolutionV1:
    def maxPoints(self, points: list[list[int]]) -> int:
        n = len(points)
        ans = 1
        for i in range(n):
            x1, y1 = points[i]
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                x2, y2 = points[j]
                cnt = 2
                for k in range(j + 1, n):
                    # 2. 样例 1 中的一步  points[2]=[3,3], k=2 → x3=3, y3=3。
                    x3, y3 = points[k]
                    a = (y2 - y1) * (x3 - x1)
                    b = (y3 - y1) * (x2 - x1)
                    cnt += a == b
                # 3. ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                ans = max(ans, cnt)
        return ans

# 解法 2 · 枚举 + 哈希表
# 方法一是 $O(n^3)$。固定一点后，其余点按与它的斜率分组，同一斜率即共线。斜率用约分后的 $(\Delta y,\Delta x)$ 作键，避免浮点误差。对每个点 $O(n)$ 统计，总时间 $O(n^2)$。 我们可以枚举一个点 $(x_1, y_1)$，把其他所有点 $(x_2, y_2)$ 与 $(x_1, y_1)$ 连成的直线的斜率存入哈希表中，斜率相同的点在同一条直线上，哈希表的键为斜率，值为直线上的点的个数。找出哈希表中的最大值，即为答案。为了避免精度问题，我们可以将斜率 $\frac{y_2 - y_1}{x_2 - x_1}$ 进行约分，约分的方法是求最大公约数，然后分子分母同时除以最大公约数，将求得的分子分母作为哈希表的键。 相似题目： - 面试题 16.14. 最佳直线
# 时间复杂度 O(n^2 log m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 points 的长度和数组 points 所有横纵坐标差的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0149.Max%20Points%20on%20a%20Line/README.md
class SolutionV2:
    def maxPoints(self, points: list[list[int]]) -> int:
        def gcd(a, b):
            return a if b == 0 else gcd(b, a % b)

        n = len(points)
        ans = 1
        for i in range(n):
            x1, y1 = points[i]
            cnt = Counter()
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                x2, y2 = points[j]
                dx, dy = x2 - x1, y2 - y1
                g = gcd(dx, dy)
                k = (dx // g, dy // g)
                cnt[k] += 1
                # 2. ans 是滚动维护的历史最大值。新候选 cnt[k] + 1 不能改进时保留原值。
                ans = max(ans, cnt[k] + 1)
        return ans

# 解法 3 · 数学
# Points are collinear if they share the same slope when measured from a common reference point. For each pair of points, we compute the slope and then check how many other points lie on that same line. By fixing two points and iterating through all remaining points to count matches, we can find the maximum number of collinear points. This triple nested loop is simple but has cubic time complexity.
# 时间: O(n ^ 3) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-points-on-a-line.md
class SolutionV3:
    def maxPoints(self, points: List[List[int]]) -> int:
        n = len(points)
        if n <= 2:
            return n

        def get_slope(p1, p2):
            if p1[0] == p2[0]:
                return float("inf")
            return (p2[1] - p1[1]) / (p2[0] - p1[0])

        res = 1
        for i in range(n):
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                slope = get_slope(points[i], points[j])
                cnt = 2
                for k in range(j + 1, n):
                    if slope == get_slope(points[i], points[k]):
                        # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += 1
                res = max(res, cnt)

        return res

Solution = SolutionV1
