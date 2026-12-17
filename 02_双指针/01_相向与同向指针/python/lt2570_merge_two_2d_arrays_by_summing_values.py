# LeetCode 2570 · 合并两个二维数组 - 求和法 / Merge Two 2D Arrays by Summing Values · Easy
# 配套笔记  ../LT_2570_双指针_合并两个二维数组_-_求和法.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[4,5]],[[1,4],[3,2],[4,1]]] → [[1,6],[2,3],[3,2],[4,6]]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1069
# https://leetcode.cn/problems/merge-two-2d-arrays-by-summing-values/
# 计数 + 枚举、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2570.Merge%20Two%202D%20Arrays%20by%20Summing%20Values/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2570.%20Merge%20Two%202D%20Arrays%20by%20Summing%20Values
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

# 解法 1 · 计数 + 枚举
# 两个已按 $id$ 升序的二元组数组合并，相同 $id$ 的值相加。双指针归并可行，但 $id≤ 1000$，用计数器累加后再按键排序更直接。
# 时间复杂度 O(n + m)，空间复杂度 O(M)。其中 n 和 m 分别是两个数组的长度；而 M 是两个数组中数字的最大值，本题中 M = 1000。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2570.Merge%20Two%202D%20Arrays%20by%20Summing%20Values/README.md
class SolutionV1:
    def mergeArrays(
        self, nums1: list[list[int]], nums2: list[list[int]]
    ) -> list[list[int]]:
        cnt = Counter()
        for i, v in nums1 + nums2:
            # 样例 1 中的一步  i=1, v=2 → cnt[1]=2。
            cnt[i] += v
        return [[i, v] for i, v in sorted(cnt.items())]

# 解法 2 · 逐项维护状态
# 时间 O(／nums1／ + ／nums2／)，空间 O(1000) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2570.%20Merge%20Two%202D%20Arrays%20by%20Summing%20Values
class SolutionV2:
  def mergeArrays(self, nums1: list[list[int]],
                  nums2: list[list[int]]) -> list[list[int]]:
    count = [0] * (1001)
    self._addCount(nums1, count)
    self._addCount(nums2, count)
    return [[i, c] for i, c in enumerate(count) if c > 0]

  def _addCount(self, nums: list[list[int]], count: list[int]) -> None:
    for id_, val in nums:
      count[id_] += val

Solution = SolutionV1
