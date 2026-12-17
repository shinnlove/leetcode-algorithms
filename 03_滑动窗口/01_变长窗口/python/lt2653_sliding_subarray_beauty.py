# LeetCode 2653 · 滑动子数组的美丽值 / Sliding Subarray Beauty · Medium
# 配套笔记  ../LT_2653_滑动窗口_滑动子数组的美丽值.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-1,-3,-2,3],3,2] → [-1,-2,-2]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1375
# https://leetcode.cn/problems/sliding-subarray-beauty/
# 滑动窗口、双优先队列（大小根堆） + 延迟删除、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2653.Sliding%20Subarray%20Beauty/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2653.%20Sliding%20Subarray%20Beauty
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

# 解法 1 · 滑动窗口
# 窗口第 $x$ 小若为负则输出该值，否则 $0$。值域仅 $[-50,50]$，不必对每个窗口排序。 $n ≤ 10^5$ 时 $O(nk log k)$ 偏紧。 用长度 $101$ 的计数数组维护窗口，查询时从负数一侧累加计数，首次达到 $x$ 即第 $x$ 小；若全非负则返回 $0$。
# 时间复杂度 O(50n)，空间复杂度 O(100)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2653.Sliding%20Subarray%20Beauty/README.md
class SolutionV1:
    def getSubarrayBeauty(self, nums: list[int], k: int, x: int) -> list[int]:
        def f(x: int) -> int:
            s = 0
            for i in range(50):
                # 1. 本轮对 s 的贡献是 cnt[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += cnt[i]
                if s >= x:
                    return i - 50
            return 0

        cnt = [0] * 101
        for v in nums[:k]:
            # 2. cnt 以 v + 50 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[v + 50] += 1
        ans = [f(x)]
        for i in range(k, len(nums)):
            # 3. cnt 以 nums[i] + 50 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[nums[i] + 50] += 1
            cnt[nums[i - k] + 50] -= 1
            # 4. 样例 1 中的一步  x=2, ans=[-1] → ans=[-1,-2]。
            ans.append(f(x))
        return ans

# 解法 2 · 双优先队列（大小根堆） + 延迟删除
# 方法一依赖狭小值域。对偶堆把较小的 $x$ 个数放在大根堆一侧，堆顶即候选美丽值，再以延迟删除处理滑出窗口的元素。 值域更大时仍可 $O(n log k)$ 维护第 $x$ 小，本题作为对计数法的结构替换。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2653.Sliding%20Subarray%20Beauty/README.md
class MedianFinderV2:
    def __init__(self, x: int):
        self.x = x
        self.small = []
        self.large = []
        self.delayed = defaultdict(int)
        self.small_size = 0
        self.large_size = 0

    def add_num(self, num: int):
        if self.small_size < self.x or num <= -self.small[0]:
            heappush(self.small, -num)
            self.small_size += 1
        else:
            heappush(self.large, num)
            self.large_size += 1
        self.rebalance()

    def find(self) -> float:
        return -self.small[0] if self.small_size == self.x else 0

    def remove_num(self, num: int):
        self.delayed[num] += 1
        if num <= -self.small[0]:
            self.small_size -= 1
            if num == -self.small[0]:
                self.prune(self.small)
        else:
            self.large_size -= 1
            if num == self.large[0]:
                self.prune(self.large)
        self.rebalance()

    def prune(self, pq: list[int]):
        sign = -1 if pq is self.small else 1
        while pq and sign * pq[0] in self.delayed:
            self.delayed[sign * pq[0]] -= 1
            if self.delayed[sign * pq[0]] == 0:
                self.delayed.pop(sign * pq[0])
            heappop(pq)

    def rebalance(self):
        if self.small_size > self.x:
            heappush(self.large, -heappop(self.small))
            self.small_size -= 1
            self.large_size += 1
            self.prune(self.small)
        elif self.small_size < self.x and self.large_size > 0:
            heappush(self.small, -heappop(self.large))
            self.large_size -= 1
            self.small_size += 1
            self.prune(self.large)


class SolutionV2:
    def getSubarrayBeauty(self, nums: list[int], k: int, x: int) -> list[int]:
        finder = MedianFinderV2(x)
        for i in range(k):
            if nums[i] < 0:
                finder.add_num(nums[i])
        ans = [finder.find()]
        for i in range(k, len(nums)):
            if nums[i] < 0:
                finder.add_num(nums[i])
            if nums[i - k] < 0:
                finder.remove_num(nums[i - k])
            ans.append(finder.find())
        return ans

# 解法 3 · 前缀和
# 时间 O(50n) = O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2653.%20Sliding%20Subarray%20Beauty
class SolutionV3:
  def getSubarrayBeauty(self, nums: list[int], k: int, x: int) -> list[int]:
    ans = []
    count = [0] * 50  # count[i] := the frequency of (i + 50)

    for i, num in enumerate(nums):
      if num < 0:
        # 1. count 以 num + 50 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[num + 50] += 1
      if i - k >= 0 and nums[i - k] < 0:
        # 2. count 以 nums[i - k] + 50 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        count[nums[i - k] + 50] -= 1
      if i + 1 >= k:
        ans.append(self._getXthSmallestNum(count, x))

    return ans

  def _getXthSmallestNum(self, count: list[int], x: int) -> int:
    prefix = 0
    for i in range(50):
      prefix += count[i]
      if prefix >= x:
        return i - 50
    return 0

Solution = SolutionV1
