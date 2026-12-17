# LeetCode 2438 · 二的幂数组中查询范围内的乘积 / Range Product Queries of Powers · Medium
# 配套笔记  ../LT_2438_前后缀与差分_二的幂数组中查询范围内的乘积.md
# 手算样例 1（参数列表 → 参考结果）  [15,[[0,1],[2,2],[0,3]]] → [2,4,64]
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1359
# https://leetcode.cn/problems/range-product-queries-of-powers/
# 位运算 + 模拟、暴力
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2438.Range%20Product%20Queries%20of%20Powers/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/89/b/README.md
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

# 解法 1 · 位运算 + 模拟
# $n$ 分解为升序的 $2$ 的幂，即其二进制中的各个置位。 $n ≤ 10^9$，用 $n\mathbin{\&}-n$ 反复取最低位即可得到 $powers$，长度不超过 $30$。 询问至多 $10^5$、区间长度至多 $30$，对每个 $[l,r]$ 直接连乘取模即可，不必前缀积。
# 时间复杂度 O(m log n)，空间复杂度 O(log n)。其中 m 为数组 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2438.Range%20Product%20Queries%20of%20Powers/README.md
class SolutionV1:
    def productQueries(self, n: int, queries: list[list[int]]) -> list[int]:
        powers = []
        while n:
            x = n & -n
            # 样例 1 中的一步  x=1, powers=[] → powers=[1]。
            powers.append(x)
            n -= x
        mod = 10**9 + 7
        ans = []
        for l, r in queries:
            x = 1
            for i in range(l, r + 1):
                x = x * powers[i] % mod
            ans.append(x)
        return ans

# 解法 2 · 暴力
# 把 $n$ 分解为若干不同的 $2$ 的幂之和，把这些 $2$ 的幂添加到数组 $powers$ 中。示例 1 的 $n=15=1+2+4+8$，分解得到的 $powers=[1,2,4,8]$。 如何快速分解？这可以用 $\text{lowbit}$ 计算，详见 从集合论到位运算，常见位运算技巧分类总结！ 对于每个询问，直接遍历 $powers$ 的子数组，计算元素积。 注意取模，为什么可以在中途取模，见 模运算的世界：当加减乘除遇上取模。
# 时间复杂度：O(mlog n)，其中 m 为 queries 的长度。 空间复杂度：O(log n)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/89/b/README.md
class SolutionV2:
    def productQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        MOD = 1_000_000_007
        # 例如二进制 1100 分解为 100 + 1000
        # 第一轮循环 lowbit(1100) = 100，然后 1100 ^ 100 = 1000
        # 第二轮循环 lowbit(1000) = 1000，然后 1000 ^ 1000 = 0，循环结束
        powers = []
        while n:
            lowbit = n & -n
            powers.append(lowbit)
            n ^= lowbit
        return [reduce(mul, powers[l: r + 1]) % MOD for l, r in queries]

Solution = SolutionV1



# 解法 3 · 位运算
# 时间 O(q)，空间 O(q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2438.%20Range%20Product%20Queries%20of%20Powers
class SolutionV3:
  def productQueries(self, n: int, queries: list[list[int]]) -> list[int]:
    MOD = 1_000_000_007
    MAX_BIT = 30
    ans = []
    pows = [1 << i for i in range(MAX_BIT) if n >> i & 1]

    for left, right in queries:
      prod = 1
      for i in range(left, right + 1):
        prod *= pows[i]
        prod %= MOD
      ans.append(prod)

    return ans
