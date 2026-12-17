# LeetCode 1981 · 最小化目标值与所选元素的差 / Minimize the Difference Between Target and Chosen Elements · Medium
# 配套笔记  ../LT_1981_动态规划_最小化目标值与所选元素的差.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],13] → 0
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #1547
# https://leetcode.cn/problems/minimize-the-difference-between-target-and-chosen-elements/
# 动态规划（分组背包）、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1981.Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1981.%20Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements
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

# 解法 1 · 动态规划（分组背包）
# 每行选一个数，使总和与 $target$ 的绝对差最小。指数枚举不可行；每行元素 $≤ 70$，行数 $≤ 70$，可达和可用集合滚动。 $f$ 为已选行之和的集合，新行对每个旧和加上该行每个值。最后在集合中取与 $target$ 最近者。 去重后状态远小于朴素乘积。
# 时间复杂度 O(m^2n × C)，空间复杂度 O(m × C)。其中 m 和 n 分别为矩阵的行数和列数；而 C 为矩阵元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1981.Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements/README.md
class SolutionV1:
    def minimizeTheDifference(self, mat: list[list[int]], target: int) -> int:
        f = [True]
        for row in mat:
            # 样例 1 中的一步  row=[1,2,3] → mx=3。
            mx = max(row)
            g = [False] * (len(f) + mx)
            for x in row:
                for j in range(x, len(f) + x):
                    g[j] |= f[j - x]
            f = g
        return min(abs(j - target) for j, ok in enumerate(f) if ok)

# 解法 2 · 记忆化、动态规划
# 时间 O(m · 70^2)，空间 O(m · 70^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1981.%20Minimize%20the%20Difference%20Between%20Target%20and%20Chosen%20Elements
class SolutionV2:
  def minimizeTheDifference(self, mat: list[list[int]], target: int) -> int:
    minSum = sum(min(row) for row in mat)
    if minSum >= target:  # No need to consider any larger combination.
      return minSum - target

    @functools.lru_cache(None)
    def dp(i: int, summ: int) -> int:
      if i == len(mat):
        return abs(summ - target)
      return min(dp(i + 1, summ + num) for num in mat[i])

    return dp(0, 0)

Solution = SolutionV1



# 解法 3 · 动态规划
# 时间 O(max_t * m * n), max_t is max_target，空间 O(max_t)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-the-difference-between-target-and-chosen-elements.cpp
# Time:  O(t * m * n), t is target
# Space: O(t)

class SolutionV3(object):
    def minimizeTheDifference(self, mat, target):
        """
        :type mat: List[List[int]]
        :type target: int
        :rtype: int
        """
        chosen_min = sum(min(row) for row in mat)
        # 边界自测  令 chosen_min 恰好等于 target，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if chosen_min >= target:
            return chosen_min-target
        dp = {0}
        for row in mat:
            dp = {total+x for total in dp for x in row if (total+x)-target < target-chosen_min}
        return min(abs(target-total) for total in dp)
