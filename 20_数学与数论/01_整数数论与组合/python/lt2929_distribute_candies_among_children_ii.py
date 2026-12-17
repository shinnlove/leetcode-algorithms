# LeetCode 2929 · 给小朋友们分糖果 II / Distribute Candies Among Children II · Medium
# 配套笔记  ../LT_2929_数学与数论_给小朋友们分糖果_II.md
# 手算样例 1（参数列表 → 参考结果）  [5,2] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #858
# https://leetcode.cn/problems/distribute-candies-among-children-ii/
# 组合数学 + 容斥原理、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2929.Distribute%20Candies%20Among%20Children%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/distribute-candies-among-children-ii.md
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

# 解法 1 · 组合数学 + 容斥原理
# 约束升至 $n,limit ≤ 10^6$，枚举两个变量已达 $O(n)$，在部分语言中偏紧。容斥公式与 I、III 相同，组合数 $C_{m}^{2}=m(m-1)/2$ 可 $O(1)$ 计算。 因此仍先判 $n>3· limit$，再对无约束、单人越界、双人越界三项做加减。无需循环。 根据题目描述，我们需要将 $n$ 个糖果分给 $3$ 个小孩，每个小孩分到的糖果数在 $[0, limit]$ 之间。 这实际上等价于把 $n$ 个球放入 $3$ 个盒子中。由于盒子可以为空，我们可以再增加 $3$ 个虚拟球，然后再利用隔板法，即一共有 $n + 3$ 个球，我们在其中 $n + 3 - 1$ 个位置插入 $2$ 个隔板，从而将实际的 $n$ 个球分成 $3$ 组，并且允许盒子为空，因此初始方案数为 $C_{n + 2}^2$。 我们需要在这些方案中，排除掉存在盒子分到的小球数超过 $limit$ 的方案。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2929.Distribute%20Candies%20Among%20Children%20II/README.md
class SolutionV1:
    def distributeCandies(self, n: int, limit: int) -> int:
        if n > 3 * limit:
            return 0
        ans = comb(n + 2, 2)
        # 边界自测  令 n 恰好等于 limit，不会进入这一分支。若改变比较符号，最小反例是什么？
        if n > limit:
            ans -= 3 * comb(n - limit + 1, 2)
        if n - 2 >= 2 * limit:
            ans += 3 * comb(n - 2 * limit, 2)
        return ans

# 解法 2 · 枚举所有候选
# The most straightforward approach is to try every possible combination of candies for the three children. We iterate through all values for child A, child B, and child C (each from `0` to the `limit`), and count only those combinations where the total equals exactly `n` candies. While simple to understand, this method checks many invalid combinations.
# 时间: O(l ^ 3) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/distribute-candies-among-children-ii.md
class SolutionV2:
    def distributeCandies(self, n: int, limit: int) -> int:
        res = 0
        for a in range(limit + 1):
            for b in range(limit + 1):
                for c in range(limit + 1):
                    if a + b + c == n:
                        # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += 1
        return res

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2929.%20Distribute%20Candies%20Among%20Children%20II
class SolutionV3:
  def distributeCandies(self, n: int, limit: int) -> int:
    def ways(n: int) -> int:
      """Returns the number of ways to distribute n candies to 3 children."""
      # 边界自测  令 n 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if n < 0:
        return 0
      # Stars and bars method:
      # e.g. '**|**|*' means to distribute 5 candies to 3 children, where
      # stars (*) := candies and bars (|) := dividers between children.
      return math.comb(n + 2, 2)

    limitPlusOne = limit + 1
    oneChildExceedsLimit = ways(n - limitPlusOne)
    twoChildrenExceedLimit = ways(n - 2 * limitPlusOne)
    threeChildrenExceedLimit = ways(n - 3 * limitPlusOne)
    # Principle of Inclusion-Exclusion (PIE)
    return (ways(n)
            - 3 * oneChildExceedsLimit
            + 3 * twoChildrenExceedLimit
            - threeChildrenExceedLimit)
