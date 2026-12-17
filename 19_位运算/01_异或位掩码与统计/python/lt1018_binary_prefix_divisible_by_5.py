# LeetCode 1018 · 可被 5 整除的二进制前缀 / Binary Prefix Divisible By 5 · Easy
# 配套笔记  ../LT_1018_位运算_可被_5_整除的二进制前缀.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,1]] → [true,false,false]
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1304
# https://leetcode.cn/problems/binary-prefix-divisible-by-5/
# 模拟、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1018.Binary%20Prefix%20Divisible%20By%205/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1018.%20Binary%20Prefix%20Divisible%20By%205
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

# 解法 1 · 模拟
# 每个前缀对应的整数可直接算出再判断能否被 $5$ 整除，但 $n≤ 10^5$ 时数值高达 $2^{10^5}$，不能真的保存。可整除性只需要模 $5$。 新前缀等于旧值左移一位再或上当前位，即 $x≤ftarrow (2x+v)\bmod 5$。 按此递推每个前缀的余数，余数为 $0$ 则该前缀合法。
# 时间复杂度 O(n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1018.Binary%20Prefix%20Divisible%20By%205/README.md
class SolutionV1:
    def prefixesDivBy5(self, nums: list[int]) -> list[bool]:
        ans = []
        x = 0
        for v in nums:
            x = (x << 1 | v) % 5
            # 样例 1 中的一步  x=0, ans=[] → ans=[True]。
            ans.append(x == 0)
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1018.%20Binary%20Prefix%20Divisible%20By%205
class SolutionV2:
  def prefixesDivBy5(self, nums: list[int]) -> list[bool]:
    ans = []
    curr = 0

    for num in nums:
      curr = (curr * 2 + num) % 5
      ans.append(curr % 5 == 0)

    return ans

Solution = SolutionV1
