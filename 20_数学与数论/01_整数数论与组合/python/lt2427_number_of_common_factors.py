# LeetCode 2427 · 公因子的数目 / Number of Common Factors · Easy
# 配套笔记  ../LT_2427_数学与数论_公因子的数目.md
# 手算样例 1（参数列表 → 参考结果）  [12,6] → 4
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1303
# https://leetcode.cn/problems/number-of-common-factors/
# 枚举、枚举优化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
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

# 解法 1 · 枚举
# 公因子必整除 $\gcd(a,b)$。 $a,b ≤ 1000$，枚举 $[1,g]$ 判断是否整除 $g$ 即可，不必分别检查 $a$ 与 $b$。
# 时间复杂度 O(min(a, b))，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
class SolutionV1:
    def commonFactors(self, a: int, b: int) -> int:
        # 样例 1 中的一步  a=12, b=6 → g=6。
        g = gcd(a, b)
        return sum(g % x == 0 for x in range(1, g + 1))

# 解法 2 · 枚举优化
# 方法一已线性扫到 $g$。因子成对出现，枚举到 $\sqrt{g}$ 即可同时计入 $x$ 与 $g/x$（平方时只计一次），时间降为 $O(\sqrt{g})$。
# 时间复杂度 O(√{min(a, b)})，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2427.Number%20of%20Common%20Factors/README.md
class SolutionV2:
    def commonFactors(self, a: int, b: int) -> int:
        g = gcd(a, b)
        ans, x = 0, 1
        while x * x <= g:
            if g % x == 0:
                # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                ans += x * x < g
            x += 1
        return ans

Solution = SolutionV1



# 解法 3 · 数学
# 时间 O(log(min(a, b)) + sqrt(gcd))，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-common-factors.cpp
# Time:  O(log(min(a, b)) + sqrt(gcd))
# Space: O(1)

# math
class SolutionV3(object):
    def commonFactors(self, a, b):
        """
        :type a: int
        :type b: int
        :rtype: int
        """
        def gcd(a, b):  # Time: O(log(min(a, b)))
            while b:
                a, b = b, a%b
            return a
        
        g = gcd(a, b)
        result = 0
        x = 1
        while x*x <= g:
            if g%x == 0:
                result += 1 if g//x == x else 2
            x += 1
        return result
