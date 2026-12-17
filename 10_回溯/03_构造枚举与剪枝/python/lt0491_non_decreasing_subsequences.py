# LeetCode 491 · 非递减子序列 / Non-decreasing Subsequences · Medium
# 配套笔记  ../LT_0491_回溯_非递减子序列.md
# 手算样例 1（参数列表 → 参考结果）  [[4,6,7,7]] → [[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1559
# https://leetcode.cn/problems/non-decreasing-subsequences/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0491.Non-decreasing%20Subsequences/README.md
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

# 解法 1 · DFS
# 所有长度至少为 $2$ 的非严格递增子序列，且结果不能重复。数组未排序，不能先排序再选。 DFS 到下标 $u$：若 $nums[u]≥ last$ 则可选入；仅当 $nums[u]\ne last$ 才走「不选」分支。后者避免「跳过一个值再选相同值」与「选了再继续」重复。 $last$ 初值为足够小的哨兵，保证第一个数总能被选。长度大于 $1$ 才收录。
# 子序列最多 2ⁿ 个。枚举并复制每个结果，保守 O(n·2ⁿ) 时间，返回 O(n·2ⁿ)，搜索路径 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0491.Non-decreasing%20Subsequences/README.md
class SolutionV1:
    def findSubsequences(self, nums: list[int]) -> list[list[int]]:
        def dfs(u, last, t):
            if u == len(nums):
                if len(t) > 1:
                    # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans.append(t[:])
                return
            if nums[u] >= last:
                # 2. 样例 1 中的一步  nums[0]=4, u=0, t=[] → t=[4]。
                t.append(nums[u])
                dfs(u + 1, nums[u], t)
                t.pop()
            if nums[u] != last:
                dfs(u + 1, last, t)

        ans = []
        dfs(0, -1000, [])
        return ans

Solution = SolutionV1



# 解法 2 · 深度优先搜索、哈希集合
# 以 dfs(i + 1, path + [nums[i]]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n · 2^n)，空间 O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/491.%20Increasing%20Subsequences
class SolutionV2:
  def findSubsequences(self, nums: list[int]) -> list[list[int]]:
    ans = []

    def dfs(s: int, path: list[int]) -> None:
      if len(path) > 1:
        ans.append(path)

      used = set()

      for i in range(s, len(nums)):
        if nums[i] in used:
          continue
        if not path or nums[i] >= path[-1]:
          used.add(nums[i])
          dfs(i + 1, path + [nums[i]])

    dfs(0, [])
    return ans
