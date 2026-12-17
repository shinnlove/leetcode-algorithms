# LeetCode 1840 · 最高建筑高度 / Maximum Building Height · Hard
# 配套笔记  ../LT_1840_数学与数论_最高建筑高度.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[2,1],[4,1]]] → 2
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1206
# https://leetcode.cn/problems/maximum-building-height/
# 排序 + 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1840.Maximum%20Building%20Height/README.md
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

# 解法 1 · 排序 + 数学
# 相邻楼高度差至多为 $1$，若干位置还有上限，求可能出现的最大高度。楼数 $n$ 可达 $10^9$，不能逐栋模拟。 限制点把数轴分成 $O(m)$ 段。先按编号排序，再左右各传一遍「高度差不能超过距离」，得到每个限制点的真实上界。两限制点之间最优轮廓先升后降，峰高由两端上界与间距的闭式给出，取最大即可。
# 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为限制条件的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1840.Maximum%20Building%20Height/README.md
class SolutionV1:
    def maxBuilding(self, n: int, restrictions: list[list[int]]) -> int:
        r = restrictions
        # 1. 样例 1 中的一步  r=[[2,1],[4,1]] → r=[[2,1],[4,1],[1,0]]。
        r.append([1, 0])
        # 2. 直接重排 r 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        r.sort()
        if r[-1][0] != n:
            r.append([n, n - 1])
        m = len(r)
        for i in range(1, m):
            r[i][1] = min(r[i][1], r[i - 1][1] + r[i][0] - r[i - 1][0])
        for i in range(m - 2, 0, -1):
            r[i][1] = min(r[i][1], r[i + 1][1] + r[i + 1][0] - r[i][0])
        ans = 0
        for i in range(m - 1):
            t = (r[i][1] + r[i + 1][1] + r[i + 1][0] - r[i][0]) // 2
            # 3. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            ans = max(ans, t)
        return ans

Solution = SolutionV1
