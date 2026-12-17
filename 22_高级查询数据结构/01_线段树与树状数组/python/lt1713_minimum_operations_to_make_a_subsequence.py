# LeetCode 1713 · 得到子序列的最少操作次数 / Minimum Operations to Make a Subsequence · Hard
# 配套笔记  ../LT_1713_高级查询数据结构_得到子序列的最少操作次数.md
# 手算样例 1（参数列表 → 参考结果）  [[5,1,3],[9,4,2,3,4]] → 2
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1357
# https://leetcode.cn/problems/minimum-operations-to-make-a-subsequence/
# 最长递增子序列 + 树状数组、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1713.Minimum%20Operations%20to%20Make%20a%20Subsequence/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1713.%20Minimum%20Operations%20to%20Make%20a%20Subsequence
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

# 解法 1 · 最长递增子序列 + 树状数组
# 最少插入次数等于 $|target|$ 减去最长公共子序列长度。标准 LCS 为 $O(mn)$，两边长度均达 $10^5$，不可行。 $target$ 元素互异，因此 $arr$ 中出现在 $target$ 里的值可映射为 $target$ 下标。LCS 退化为该下标序列的最长递增子序列。 用树状数组维护「小于当前下标的最大 LIS」，每次查询 $x-1$ 再更新 $x$。答案为 $m$ 减去 LIS 长度。
# 但是，求最长公共子序列的时间复杂度为 O(mn)，无法通过本题，需要转变思路。 时间复杂度 O(n log m)，空间复杂度 O(m)。其中 m 和 n 分别为 target 和 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1713.Minimum%20Operations%20to%20Make%20a%20Subsequence/README.md
class BinaryIndexedTreeV1:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] = max(self.c[x], v)
            # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            x += x & -x

    def query(self, x: int) -> int:
        res = 0
        while x:
            # 2. res 是滚动维护的历史最大值。新候选 self.c[x] 不能改进时保留原值。
            res = max(res, self.c[x])
            x -= x & -x
        return res


class SolutionV1:
    def minOperations(self, target: list[int], arr: list[int]) -> int:
        # 3. 样例 1 中的一步  target=[5,1,3] → d={5:1,1:2,3:3}。
        d = {x: i for i, x in enumerate(target, 1)}
        nums = [d[x] for x in arr if x in d]
        m = len(target)
        tree = BinaryIndexedTreeV1(m)
        ans = 0
        for x in nums:
            v = tree.query(x - 1) + 1
            # 4. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
            ans = max(ans, v)
            tree.update(x, v)
        return len(target) - ans

# 解法 2 · 二分查找
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1713.%20Minimum%20Operations%20to%20Make%20a%20Subsequence
class SolutionV2:
  def minOperations(self, target: list[int], arr: list[int]) -> int:
    indices = []
    numToIndex = {num: i for i, num in enumerate(target)}

    for a in arr:
      if a in numToIndex:
        indices.append(numToIndex[a])

    return len(target) - self._lengthOfLIS(indices)

  # Same as 300. Longest Increasing Subsequence
  def _lengthOfLIS(self, nums: list[int]) -> int:
    # tails[i] := the minimum tail of all the increasing subsequences having
    # length i + 1
    tails = []
    for num in nums:
      if not tails or num > tails[-1]:
        tails.append(num)
      else:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        tails[bisect.bisect_left(tails, num)] = num
    return len(tails)


Solution = SolutionV1
