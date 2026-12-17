# LeetCode 452 · 用最少数量的箭引爆气球 / Minimum Number of Arrows to Burst Balloons · Medium
# 配套笔记  ../LT_0452_区间与扫描线_用最少数量的箭引爆气球.md
# 气球共享射击点，边界接触仍可同箭。
# 手算样例 1（参数列表 → 参考结果）  [[[10,16],[2,8],[1,6],[7,12]]] → 2
# 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
# 12_区间与扫描线 / 02_调度与资源占用 · 全局 #191
# https://leetcode.cn/problems/minimum-number-of-arrows-to-burst-balloons/
# 排序 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0452.Minimum%20Number%20of%20Arrows%20to%20Burst%20Balloons/README.md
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

# 解法 1 · 排序 + 贪心
# 一支箭射穿所有覆盖该点的气球，求最少箭数。这与「用最少点刺穿所有区间」相同。 按右端升序：当前箭钉在上一个被射中气球的右端；下一个左端若超过该点，必须新射一箭并更新钉点。 钉在已选区间的右端，能覆盖尽可能多的后续气球；按右端排序保证这一贪心最优。 我们可以将所有气球按照右端点升序排序，然后从左到右遍历气球，维护当前的箭所能覆盖的最右端点 $last$，如果当前气球的左端点 $a$ 大于 $last$，说明当前箭无法覆盖当前气球，需要额外射出一支箭，那么答案加一，同时更新 $last$ 为当前气球的右端点 $b$。 遍历结束后，即可得到答案。 相似题目： - 757. 设置交集大小至少为 2
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为气球的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0452.Minimum%20Number%20of%20Arrows%20to%20Burst%20Balloons/README.md
class SolutionV1:
    def findMinArrowShots(self, points: list[list[int]]) -> int:
        ans, last = 0, -inf
        for a, b in sorted(points, key=lambda x: x[1]):
            if a > last:
                # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                last = b
        return ans

Solution = SolutionV1
