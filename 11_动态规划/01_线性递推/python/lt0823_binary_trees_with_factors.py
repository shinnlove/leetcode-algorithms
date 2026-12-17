# LeetCode 823 · 带因子的二叉树 / Binary Trees With Factors · Medium
# 11_动态规划 / 01_线性递推 · 全局 #1560
# https://leetcode.cn/problems/binary-trees-with-factors/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0823.Binary%20Trees%20With%20Factors/README.md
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

# 解法 1 · 动态规划
# 以数组中的数为结点、且孩子之积等于父结点，统计可构成的带标号二叉树。数组长度 $≤ 1000$，值互不相同，应按值从小到大构造，以便孩子先于父亲算完。 令 $f[i]$ 为以 $arr[i]$ 为根的方案数，枚举左孩子 $b$，若 $a/b$ 也在数组中则累加 $f[b]· f[c]$。每个结点至少有一种单结点树，最后对 $f$ 求和取模。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0823.Binary%20Trees%20With%20Factors/README.md
class SolutionV1:
    def numFactoredBinaryTrees(self, arr: list[int]) -> int:
        mod = 10**9 + 7
        n = len(arr)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr.sort()
        idx = {v: i for i, v in enumerate(arr)}
        f = [1] * n
        for i, a in enumerate(arr):
            for j in range(i):
                b = arr[j]
                if a % b == 0 and (c := (a // b)) in idx:
                    f[i] = (f[i] + f[j] * f[idx[c]]) % mod
        return sum(f) % mod

Solution = SolutionV1



# 解法 2 · 动态规划、排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/823.%20Binary%20Trees%20With%20Factors
class SolutionV2:
  def numFactoredBinaryTrees(self, arr: list[int]) -> int:
    MOD = 1_000_000_007
    n = len(arr)
    # dp[i] := the number of binary trees with arr[i] as the root
    dp = [1] * n
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    arr.sort()
    numToIndex = {a: i for i, a in enumerate(arr)}

    for i, root in enumerate(arr):  # arr[i] is the root
      for j in range(i):
        if root % arr[j] == 0:  # arr[j] is the left subtree
          right = root // arr[j]
          if right in numToIndex:
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[i] += dp[j] * dp[numToIndex[right]]
            dp[i] %= MOD

    return sum(dp) % MOD
