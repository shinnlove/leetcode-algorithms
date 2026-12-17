# LeetCode 3577 · 统计计算机解锁顺序排列数 / Count the Number of Computer Unlocking Permutations · Medium
# 配套笔记  ../LT_3577_数学与数论_统计计算机解锁顺序排列数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 2
# 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
# 20_数学与数论 / 03_组合计数与模运算 · 全局 #1258
# https://leetcode.cn/problems/count-the-number-of-computer-unlocking-permutations/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3577.Count%20the%20Number%20of%20Computer%20Unlocking%20Permutations/README.md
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

# 解法 1 · 脑筋急转弯
# 编号 $0$ 已解锁，其它机器只能被复杂度严格更小且已解锁的机器打开。若存在 $i>0$ 使 $complexity[i] ≤ complexity[0]$，则该机永远无法解锁。 否则 $0$ 能打开其余所有机器，解锁顺序是 $\{1,\ldots,n-1\}$ 的任意排列，共 $(n-1)!$ 种。一边扫描一边累乘即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 complexity 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3577.Count%20the%20Number%20of%20Computer%20Unlocking%20Permutations/README.md
class SolutionV1:
    def countPermutations(self, complexity: list[int]) -> int:
        mod = 10**9 + 7
        ans = 1
        for i in range(1, len(complexity)):
            if complexity[i] <= complexity[0]:
                return 0
            # 样例 1 中的一步  ans=1, i=1, mod=1000000007 → ans=1。
            ans = ans * i % mod
        return ans


Solution = SolutionV1
