# LeetCode 2297 · 跳跃游戏 VIII / Jump Game VIII · Medium
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1720
# https://leetcode.cn/problems/jump-game-viii/
# 单调栈 + 动态规划、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2297.Jump%20Game%20VIII/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2297.%20Jump%20Game%20IX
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

# 解法 1 · 单调栈 + 动态规划
# 从 $i$ 只能跳到「下一个 $≥ nums[i]$」或「下一个 $< nums[i]$」的位置，求到达终点的最小花费。 $n$ 较大时不能对每个 $i$ 向右扫描。这两个后继正是单调栈能在线性时间内求出的。 从右往左分别维护严格递增、非严格递减的栈，得到邻接表 $g[i]$。再按 $i$ 从小到大松弛 $f[j] = min(f[j], f[i]+costs[j])$。边数 $O(n)$，最短路即一遍 DP。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2297.Jump%20Game%20VIII/README.md
class SolutionV1:
    def minCost(self, nums: list[int], costs: list[int]) -> int:
        n = len(nums)
        g = defaultdict(list)
        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] < nums[i]:
                stk.pop()
            if stk:
                g[i].append(stk[-1])
            stk.append(i)

        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] >= nums[i]:
                stk.pop()
            if stk:
                g[i].append(stk[-1])
            stk.append(i)

        f = [inf] * n
        f[0] = 0
        for i in range(n):
            for j in g[i]:
                f[j] = min(f[j], f[i] + costs[j])
        return f[n - 1]

# 解法 2 · 动态规划
# 完整实现位于本题的 Python 文件。返回处 `return dp[-1]` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2297.%20Jump%20Game%20IX
class SolutionV2:
  def minCost(self, nums: list[int], costs: list[int]) -> int:
    # dp[i] := the minimum cost to jump to i
    dp = [math.inf] * len(nums)
    maxStack = []
    minStack = []

    # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
    dp[0] = 0

    for i, num in enumerate(nums):
      while maxStack and num >= nums[maxStack[-1]]:
        dp[i] = min(dp[i], dp[maxStack.pop()] + costs[i])
      while minStack and num < nums[minStack[-1]]:
        dp[i] = min(dp[i], dp[minStack.pop()] + costs[i])
      maxStack.append(i)
      minStack.append(i)

    return dp[-1]

Solution = SolutionV1
