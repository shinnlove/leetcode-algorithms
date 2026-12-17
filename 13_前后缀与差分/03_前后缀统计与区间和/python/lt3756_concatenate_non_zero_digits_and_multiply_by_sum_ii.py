# LeetCode 3756 · 连接非零数字并乘以其数字和 II / Concatenate Non-Zero Digits and Multiply by Sum II · Medium
# 配套笔记  ../LT_3756_前后缀与差分_连接非零数字并乘以其数字和_II.md
# 手算样例 1（参数列表 → 参考结果）  ["10203004",[[0,7],[1,3],[4,6]]] → [12340,4,9]
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1388
# https://leetcode.cn/problems/concatenate-non-zero-digits-and-multiply-by-sum-ii/
# 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3756.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20II/README.md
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
# 询问多达 $10^5$，不能对每个区间重做拼接。预计算数字和、非零个数以及把非零数字连成的前缀整数；区间 $[l,r]$ 的 $x$ 可由两端前缀与 $10^{n_0}$ 相减得到，再乘区间数字和。
# 时间复杂度 O(n + q)，空间复杂度 O(n)。其中 n 为字符串长度， q 为查询次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3756.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20II/README.md
mxV1 = 10**5 + 1
modV1 = 10**9 + 7
pow10V1 = [1] * mxV1
for i in range(1, mxV1):
    pow10V1[i] = pow10V1[i - 1] * 10 % modV1


class SolutionV1:
    def sumAndMultiply(self, s: str, queries: list[list[int]]) -> list[int]:
        n = len(s)
        # 样例 1 中的一步  n=8 → sum_d=[0,0,0,0,0,0,0,0,0]。
        sum_d = [0] * (n + 1)
        cnt_n0 = [0] * (n + 1)
        p = [0] * (n + 1)
        for i, d in enumerate(map(int, s), 1):
            sum_d[i] = sum_d[i - 1] + d
            cnt_n0[i] = cnt_n0[i - 1] + int(d > 0)
            p[i] = (p[i - 1] * 10 + d) % modV1 if d else p[i - 1]

        ans = []
        for l, r in queries:
            n0 = cnt_n0[r + 1] - cnt_n0[l]
            sd = sum_d[r + 1] - sum_d[l]
            x = p[r + 1] - p[l] * pow10V1[n0] % modV1
            ans.append(x * sd % modV1)
        return ans

Solution = SolutionV1
