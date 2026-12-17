# LeetCode 1673 · 找出最具竞争力的子序列 / Find the Most Competitive Subsequence · Medium
# 配套笔记  ../LT_1673_贪心_找出最具竞争力的子序列.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,2,6],2] → [2,6]
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1567
# https://leetcode.cn/problems/find-the-most-competitive-subsequence/
# 栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1673.Find%20the%20Most%20Competitive%20Subsequence/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1673.%20Find%20the%20Most%20Competitive%20Subsequence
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

# 解法 1 · 栈
# 长度为 $k$ 的最有竞争力子序列即字典序最小的长度为 $k$ 的子序列。 $n$ 达 $10^5$，用单调栈：栈顶更大且后面还够凑满 $k$ 个就弹出。 栈长不足 $k$ 时压入当前值，扫完栈中即答案。
# 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1673.Find%20the%20Most%20Competitive%20Subsequence/README.md
class SolutionV1:
    def mostCompetitive(self, nums: list[int], k: int) -> list[int]:
        stk = []
        n = len(nums)
        for i, v in enumerate(nums):
            while stk and stk[-1] > v and len(stk) + n - i > k:
                stk.pop()
            if len(stk) < k:
                # 样例 1 中的一步  v=3, stk=[] → stk=[3]。
                stk.append(v)
        return stk

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1673.%20Find%20the%20Most%20Competitive%20Subsequence
class SolutionV2:
  def mostCompetitive(self, nums: list[int], k: int) -> list[int]:
    ans = []

    for i, num in enumerate(nums):
      # If |ans| - 1 + |nums[i..n)| >= k, then it means we still have enough
      # numbers, and we can safely pop an element from ans.
      while ans and ans[-1] > nums[i] and len(ans) - 1 + len(nums) - i >= k:
        ans.pop()
      if len(ans) < k:
        ans.append(nums[i])

    return ans

Solution = SolutionV1
