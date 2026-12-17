# LeetCode 2028 · 找出缺失的观测数据 / Find Missing Observations · Medium
# 配套笔记  ../LT_2028_数学与数论_找出缺失的观测数据.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,4,3],4,2] → [6,6]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1466
# https://leetcode.cn/problems/find-missing-observations/
# 构造
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2028.Find%20Missing%20Observations/README.md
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

# 解法 1 · 构造
# 缺失 $n$ 个骰子，每个在 $[1,6]$，且全体平均为 $mean$。总和被唯一确定，故只需判断缺失和 $s$ 是否落在 $[n,6n]$。 $n,m ≤ 10^5$，构造而非搜索。 可行时把 $s$ 尽量均分：先人人 $s//n$，再给前 $s \bmod n$ 个各加一，均不超过 $6$。
# 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别为缺失的数字个数和已知的数字个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2028.Find%20Missing%20Observations/README.md
class SolutionV1:
    def missingRolls(self, rolls: list[int], mean: int, n: int) -> list[int]:
        # 样例 1 中的一步  rolls=[3,2,4,3] → m=4。
        m = len(rolls)
        s = (n + m) * mean - sum(rolls)
        if s > n * 6 or s < n:
            return []
        ans = [s // n] * n
        for i in range(s % n):
            ans[i] += 1
        return ans

Solution = SolutionV1
