# LeetCode 1636 · 按照频率将数组升序排序 / Sort Array by Increasing Frequency · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #735
# https://leetcode.cn/problems/sort-array-by-increasing-frequency/
# 数组或哈希表计数、堆、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1636.Sort%20Array%20by%20Increasing%20Frequency/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1636.%20Sort%20Array%20by%20Increasing%20Frequency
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

# 解法 1 · 数组或哈希表计数
# 排序关键字是频次升序、频次相同则数值降序。 $n ≤ 100$，先计数再自定义排序即可。 哈希表（或平移后的数组）得到 $cnt$，排序键取 $(cnt[x], -x)$。 用数组或者哈希表统计 `nums` 中每个数字出现的次数，由于题目中数字的范围是 $[-100, 100]$，我们可以直接创建一个大小为 $201$ 的数组来统计。 然后对 `nums` 按照数字出现次数升序排序，如果出现次数相同，则按照数字降序排序。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1636.Sort%20Array%20by%20Increasing%20Frequency/README.md
class SolutionV1:
    def frequencySort(self, nums: list[int]) -> list[int]:
        cnt = Counter(nums)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sorted(nums, key=lambda x: (cnt[x], -x))

# 解法 2 · 堆、哈希计数
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 统计 n 项频数再按频数和数值排序，O(n log n) 时间，辅助 O(n)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1636.%20Sort%20Array%20by%20Increasing%20Frequency
from dataclasses import dataclass


@dataclass(frozen=True)
class TV2:
  num: int
  freq: int

  def __lt__(self, other):
    if self.freq == other.freq:
      return self.num > other.num
    return self.freq < other.freq


class SolutionV2:
  def frequencySort(self, nums: list[int]) -> list[int]:
    ans = []
    heap = []

    for num, freq in collections.Counter(nums).items():
      heapq.heappush(heap, TV2(num, freq))

    while len(heap) > 0:
      num = heap[0].num
      # 取出当前优先级最高的候选，后续更新可能产生新的候选。
      freq = heapq.heappop(heap).freq
      ans.extend([num] * freq)

    return ans

Solution = SolutionV1
