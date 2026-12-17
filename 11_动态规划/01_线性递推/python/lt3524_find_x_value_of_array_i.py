# LeetCode 3524 · 求出数组的 X 值 I / Find X Value of Array I · Medium
# 配套笔记  ../LT_3524_动态规划_求出数组的_X_值_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],3] → [9,2,4]
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1337
# https://leetcode.cn/problems/find-x-value-of-array-i/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3524.Find%20X%20Value%20of%20Array%20I/README.md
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

# 解法 1 · 动态规划
# 去掉前缀与后缀后剩下一段子数组，问乘积模 $k$ 等于各余数的子数组个数。 $n ≤ 10^5$ 而 $k ≤ 5$，应对余数做 DP 而非枚举子数组。 令 $f[i][r]$ 为以 $i$ 结尾、乘积模 $k$ 为 $r$ 的个数，由 $f[i-1]$ 乘上 $nums[i]$ 转移，并加上只含 $nums[i]$ 的新段。按余数累加即得 $result$。
# 时间复杂度 O(nk)，空间复杂度 O(k)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3524.Find%20X%20Value%20of%20Array%20I/README.md
class SolutionV1:
    def resultArray(self, nums: list[int], k: int) -> list[int]:
        # 样例 1 中的一步  k=3 → ans=[0,0,0]。
        ans = [0] * k
        f = [0] * k
        for x in nums:
            g = [0] * k
            for r, cnt in enumerate(f):
                g[r * x % k] += cnt
            g[x % k] += 1
            for r, cnt in enumerate(g):
                ans[r] += cnt
            f = g
        return ans

Solution = SolutionV1
