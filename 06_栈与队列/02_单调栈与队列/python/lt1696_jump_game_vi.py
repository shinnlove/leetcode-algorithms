# LeetCode 1696 · 跳跃游戏 VI / Jump Game VI · Medium
# 配套笔记  ../LT_1696_栈与队列_跳跃游戏_VI.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-1,-2,4,-7,3],2] → 7
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1405
# https://leetcode.cn/problems/jump-game-vi/
# 动态规划 + 单调队列优化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1696.Jump%20Game%20VI/README.md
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

# 解法 1 · 动态规划 + 单调队列优化
# 从 $i$ 可跳到 $(i,i+k]$，得分累加落地值，求到终点的最大得分。朴素 $f[i]=nums[i]+max_{i-k ≤ j < i} f[j]$ 是 $O(nk)$， $n$ 达 $10^5$。 窗口最大值用单调递减队列存下标： $f[q[0]]$ 即最优前驱，队尾弹出不优的 $f$，队首丢掉滑出窗口的下标。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1696.Jump%20Game%20VI/README.md
class SolutionV1:
    def maxResult(self, nums: list[int], k: int) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=6 → f=[0,0,0,0,0,0]。
        f = [0] * n
        q = deque([0])
        for i in range(n):
            if i - q[0] > k:
                q.popleft()
            f[i] = nums[i] + f[q[0]]
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while q and f[q[-1]] <= f[i]:
                q.pop()
            q.append(i)
        return f[-1]

Solution = SolutionV1



# 解法 2 · 广度优先搜索、动态规划
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1696.%20Jump%20Game%20VI
class SolutionV2:
  def maxResult(self, nums: list[int], k: int) -> int:
    # Stores dp[i] within the bounds.
    maxQ = collections.deque([0])
    # dp[i] := the maximum score to consider nums[0..i]
    dp = [0] * len(nums)
    dp[0] = nums[0]

    for i in range(1, len(nums)):
      # Pop the index if it's out-of-bounds.
      if maxQ[0] + k < i:
        maxQ.popleft()
      dp[i] = dp[maxQ[0]] + nums[i]
      # Pop indices that won't be chosen in the future.
      while maxQ and dp[maxQ[-1]] <= dp[i]:
        maxQ.pop()
      maxQ.append(i)

    return dp[-1]
