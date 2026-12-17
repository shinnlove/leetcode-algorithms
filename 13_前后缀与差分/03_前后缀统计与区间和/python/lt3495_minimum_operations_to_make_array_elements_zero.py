# LeetCode 3495 · 使数组元素都变为零的最少操作次数 / Minimum Operations to Make Array Elements Zero · Hard
# 配套笔记  ../LT_3495_前后缀与差分_使数组元素都变为零的最少操作次数.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,4]]] → 3
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1891
# https://leetcode.cn/problems/minimum-operations-to-make-array-elements-zero/
# 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3495.Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero/README.md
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

# 解法 1 · 前缀和
# 一次操作把范围内两个正数除以 $4$ 向下取整。 $l,r$ 达 $10^9$，询问 $10^5$，不能对区间逐个模拟。 单个 $x$ 变成 $0$ 的次数是满足 $4^p>x$ 的最小 $p$，按 $[4^{i-1},4^i)$ 分段。一次操作处理两个数，故区间总次数约为次数和的一半，但最慢的那个数仍可能单独卡住。 $f(x)$ 为 $[1,x]$ 的次数前缀和。对 $[l,r]$ 取 $max(⌈ s/2⌉,mx)$，其中 $s=f(r)-f(l-1)$， $mx$ 为 $r$ 自己的次数。
# 时间复杂度 O(q log M)，空间复杂度 O(1)。其中 q 是查询次数，而 M 是查询范围的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3495.Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero/README.md
class SolutionV1:
    def minOperations(self, queries: list[list[int]]) -> int:
        def f(x: int) -> int:
            res = 0
            p = i = 1
            # 1. 边界自测  令 p 恰好等于 x，仍会进入循环体。若改变比较符号，最小反例是什么？
            while p <= x:
                cnt = min(p * 4 - 1, x) - p + 1
                # 2. 样例 1 中的一步  res=0, cnt=2, i=1 → res=2。
                res += cnt * i
                i += 1
                p *= 4
            return res

        ans = 0
        for l, r in queries:
            s = f(r) - f(l - 1)
            mx = f(r) - f(r - 1)
            ans += max((s + 1) // 2, mx)
        return ans

Solution = SolutionV1
