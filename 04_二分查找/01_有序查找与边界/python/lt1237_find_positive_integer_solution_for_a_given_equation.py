# LeetCode 1237 · 找出给定方程的正整数解 / Find Positive Integer Solution for a Given Equation · Medium
# 配套笔记  ../LT_1237_二分查找_找出给定方程的正整数解.md
# 手算样例 1（参数列表 → 参考结果）  [1,5] → [[1,4],[2,3],[3,2],[4,1]]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1790
# https://leetcode.cn/problems/find-positive-integer-solution-for-a-given-equation/
# 枚举 + 二分查找、双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1237.Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1237.%20Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation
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

# 解法 1 · 枚举 + 二分查找
# $f$ 对两个自变量均严格递增， $z ≤ 100$ 且解在 $1\ldots 1000$。双重线性枚举最坏 $10^6$ 次调用，可以接受但可再降。固定 $x$ 后 $f(x,·)$ 单调，可在 $y$ 上二分定位等于 $z$ 的位置。 对每个 $x$ 二分 $y$，命中则记录。单调性把内层从线性变成对数。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 是 z 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1237.Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation/README.md
"""
This is the custom function interface.
You should not implement it, or speculate about its implementation
class CustomFunction:
    # Returns f(x, y) for any given positive integers x and y.
    # Note that f(x, y) is increasing with respect to both x and y.
    # i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
    def f(self, x, y):

"""


class SolutionV1:
    def findSolution(self, customfunction: "CustomFunction", z: int) -> list[list[int]]:
        ans = []
        for x in range(1, z + 1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            y = 1 + bisect_left(
                range(1, z + 1), z, key=lambda y: customfunction.f(x, y)
            )
            if customfunction.f(x, y) == z:
                # 样例 1 中的一步  x=1, y=4, ans=[] → ans=[[1,4]]。
                ans.append([x, y])
        return ans

# 解法 2 · 双指针
# 每个 $x$ 各做一次二分，调用次数仍带对数因子。从 $(1,1000)$ 出发：值偏小只能增大 $x$（再减小 $y$ 会更小），值偏大只能减小 $y$。相等则收入并同时移动两端。总调用 $O(z)$ 级，利用了双单调性。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是 z 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1237.Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation/README.md
"""
   This is the custom function interface.
   You should not implement it, or speculate about its implementation
   class CustomFunction:
       # Returns f(x, y) for any given positive integers x and y.
       # Note that f(x, y) is increasing with respect to both x and y.
       # i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
       def f(self, x, y):

"""


class SolutionV2:
    def findSolution(self, customfunction: "CustomFunction", z: int) -> list[list[int]]:
        ans = []
        x, y = 1, 1000
        while x <= 1000 and y:
            t = customfunction.f(x, y)
            # 边界自测  令 t 恰好等于 z，不会进入这一分支。若改变比较符号，最小反例是什么？
            if t < z:
                x += 1
            elif t > z:
                y -= 1
            else:
                ans.append([x, y])
                x, y = x + 1, y - 1
        return ans

# 解法 3 · 逐项维护状态
# 坐标上限 M=1000。逐行二分最多 O(M log M) 次函数调用；阶梯走法 O(M) 次。除结果外辅助 O(1)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1237.%20Find%20Positive%20Integer%20Solution%20for%20a%20Given%20Equation
class SolutionV3:
  def findSolution(self, customfunction: 'CustomFunction', z: int) -> list[list[int]]:
    ans = []
    x = 1
    y = 1000

    while x <= 1000 and y >= 1:
      f = customfunction.f(x, y)
      # 边界自测  令 f 恰好等于 z，不会进入这一分支。若改变比较符号，最小反例是什么？
      if f < z:
        x += 1
      elif f > z:
        y -= 1
      else:
        ans.append([x, y])
        x += 1
        y -= 1

    return ans

Solution = SolutionV1
