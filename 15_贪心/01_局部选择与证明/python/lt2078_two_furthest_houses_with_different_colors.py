# LeetCode 2078 · 两栋颜色不同且距离最远的房子 / Two Furthest Houses With Different Colors · Easy
# 配套笔记  ../LT_2078_贪心_两栋颜色不同且距离最远的房子.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1,6,1,1,1]] → 3
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #904
# https://leetcode.cn/problems/two-furthest-houses-with-different-colors/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2078.Two%20Furthest%20Houses%20With%20Different%20Colors/README.md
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

# 解法 1 · 贪心
# $n ≤ 100$，枚举所有异色对可行，但最优解必有一端在数组端点：若两端同色，则与该色不同的最左、最右房子分别与另一端组成候选。 先比较 $colors[0]$ 与 $colors[-1]$；相同则向内找到第一个异色下标，取较大跨度。 我们可以发现，如果第一栋房子和最后一栋房子颜色不同，那么它们之间的距离就是最大的距离，即 $n - 1$。 如果第一栋房子和最后一栋房子颜色相同，那么我们可以从左向右找到第一栋颜色不同的房子，记为 $i$，从右向左找到第一栋颜色不同的房子，记为 $j$，那么最大的距离就是 $max(n - i - 1, j)$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是房子的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2078.Two%20Furthest%20Houses%20With%20Different%20Colors/README.md
class SolutionV1:
    def maxDistance(self, colors: list[int]) -> int:
        # 样例 1 中的一步  colors=[1,1,1,6,1,1,1] → n=7。
        n = len(colors)
        if colors[0] != colors[-1]:
            return n - 1
        i, j = 1, n - 2
        while colors[i] == colors[0]:
            i += 1
        while colors[j] == colors[0]:
            j -= 1
        return max(n - i - 1, j)

Solution = SolutionV1
