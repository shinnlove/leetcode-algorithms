# LeetCode 2485 · 找出中枢整数 / Find the Pivot Integer · Easy
# 配套笔记  ../LT_2485_前后缀与差分_找出中枢整数.md
# 手算样例 1（参数列表 → 参考结果）  [8] → 6
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #767
# https://leetcode.cn/problems/find-the-pivot-integer/
# 枚举、数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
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
# $n ≤ 1000$，中枢 $x$ 满足 $1+…+x=x+…+n$。枚举 $x$ 比较两边乘积形式 $(1+x)x$ 与 $(x+n)(n-x+1)$ 即可。 我们可以直接在 $[1,..n]$ 的范围内枚举 $x$，判断以下等式是否成立。若成立，则 $x$ 为中枢整数，直接返回 $x$ 即可。 $$ (1 + x) × x = (x + n) × (n - x + 1) $$
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的正整数 n。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
class SolutionV1:
    def pivotInteger(self, n: int) -> int:
        for x in range(1, n + 1):
            if (1 + x) * x == (x + n) * (n - x + 1):
                return x
        return -1

# 解法 2 · 数学
# 方法一已线性枚举。等式化简为 $x^2=n(n+1)/2$，故检查该三角形数是否完全平方： $x=⌊\sqrt{y}⌋$ 且 $x^2=y$。常数时间。 我们可以将上述等式进行变形，得到： $$ n × (n + 1) = 2 × x^2 $$ 即： $$ x = \sqrt{\frac{n × (n + 1)}{2}} $$ 如果 $x$ 为整数，则 $x$ 为中枢整数，否则不存在中枢整数。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
class SolutionV2:
    def pivotInteger(self, n: int) -> int:
        y = n * (n + 1) // 2
        x = int(sqrt(y))
        return x if x * x == y else -1

Solution = SolutionV1
