# LeetCode 1151 · 最少交换次数来组合所有的 1 / Minimum Swaps to Group All 1's Together · Medium
# 配套笔记  ../LT_1151_滑动窗口_最少交换次数来组合所有的_1.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1]] → 1
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1682
# https://leetcode.cn/problems/minimum-swaps-to-group-all-1s-together/
# 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1151.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together/README.md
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

# 解法 1 · 滑动窗口
# 全部 $1$ 最终要落入某一长度为 $k$ 的窗口， $k$ 为数组中 $1$ 的个数。窗口内 $0$ 的个数即需交换进来的 $1$ 的个数，等价于 $k$ 减窗口内 $1$ 的个数。滑动统计最大窗内 $1$ 数，答案为 $k$ 减该最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1151.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together/README.md
class SolutionV1:
    def minSwaps(self, data: list[int]) -> int:
        # 1. 样例 1 中的一步  data=[1,0,1,0,1] → k=3。
        k = data.count(1)
        mx = t = sum(data[:k])
        for i in range(k, len(data)):
            t += data[i]
            t -= data[i - k]
            # 2. mx 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            mx = max(mx, t)
        return k - mx

Solution = SolutionV1
