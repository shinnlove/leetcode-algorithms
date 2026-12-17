# LeetCode 2154 · 将找到的值乘以 2 / Keep Multiplying Found Values by Two · Easy
# 配套笔记  ../LT_2154_数组与哈希_将找到的值乘以_2.md
# 手算样例 1（参数列表 → 参考结果）  [[5,3,6,1,12],3] → 24
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1541
# https://leetcode.cn/problems/keep-multiplying-found-values-by-two/
# 哈希表、逐项迭代、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2154.Keep%20Multiplying%20Found%20Values%20by%20Two/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2154.%20Keep%20Multiplying%20Found%20Values%20by%20Two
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

# 解法 1 · 哈希表
# 只要 $original$ 仍在数组中就乘 $2$。数组长度与值域有限，乘二很快超出集合。线性查找每次 $O(n)$，最坏乘若干次仍可接受，但哈希可把存在性降到均摊 $O(1)$。 把 $nums$ 放入集合，循环左移 $original$ 直到不在集合中。 答案即最终的 $original$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2154.Keep%20Multiplying%20Found%20Values%20by%20Two/README.md
class SolutionV1:
    def findFinalValue(self, nums: list[int], original: int) -> int:
        # 样例 1 中的一步  nums=[5,3,6,1,12] → s={1,3,5,6,12}。
        s = set(nums)
        while original in s:
            original <<= 1
        return original

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2154.%20Keep%20Multiplying%20Found%20Values%20by%20Two
class SolutionV2:
  def findFinalValue(self, nums: list[int], original: int) -> int:
    seen = [False] * 1001

    for num in nums:
      seen[num] = True

    while original < 1001 and seen[original]:
      original *= 2

    return original

# 解法 3 · 哈希集合
# 建哈希集合 O(n)，每次将值倍增，至多 O(log(M+1)) 轮，期望总 O(n+log(M+1))，空间 O(n)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2154.%20Keep%20Multiplying%20Found%20Values%20by%20Two
class SolutionV3:
  def findFinalValue(self, nums: list[int], original: int) -> int:
    numsSet = set(nums)
    while original in numsSet:
      original *= 2
    return original

Solution = SolutionV1
