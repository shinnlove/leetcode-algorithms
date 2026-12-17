# LeetCode 3551 · 数位和排序需要的最小交换次数 / Minimum Swaps to Sort by Digit Sum · Medium
# 配套笔记  ../LT_3551_数组与哈希_数位和排序需要的最小交换次数.md
# 手算样例 1（参数列表 → 参考结果）  [[37,100]] → 1
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #1447
# https://leetcode.cn/problems/minimum-swaps-to-sort-by-digit-sum/
# 排序 + 置换环
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3551.Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum/README.md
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

# 解法 1 · 排序 + 置换环
# 任意两个位置都可以交换。先求出目标序列，再逐个把错位元素换到目标位置，在样例上能够得到正确答案，但 $n$ 达到 $10^5$ 时，每一步重新扫描剩余元素会退化成平方时间。任意交换下，最少次数由当前排列到目标排列的循环分解决定：长度为 $\ell$ 的循环只需 $\ell-1$ 次即可归位，总数等于 $n$ 减去循环个数。目标序由 $(digitSum(x), x)$ 唯一确定，因此先排序建立每个值到目标下标的映射，再沿这条映射逐环访问；哈希表与遍历顺序都来自该置换本身。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3551.Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum/README.md
class SolutionV1:
    def minSwaps(self, nums: list[int]) -> int:
        def f(x: int) -> int:
            s = 0
            while x:
                # 样例 1 中的一步  s=0, x=37 → s=7。
                s += x % 10
                x //= 10
            return s

        n = len(nums)
        arr = sorted((f(x), x) for x in nums)
        d = {a[1]: i for i, a in enumerate(arr)}
        ans = n
        vis = [False] * n
        for i in range(n):
            if not vis[i]:
                ans -= 1
                j = i
                while not vis[j]:
                    vis[j] = True
                    j = d[nums[j]]
        return ans

# 解法 2 · 排序、哈希集合
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3551.%20Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum
class SolutionV2:
  def minSwaps(self, nums: list[int]) -> int:
    ans = 0
    seen = set()
    sortedNums = sorted(nums, key=lambda x: (self._getDigitSum(x), x))
    numToIndex = {num: i for i, num in enumerate(sortedNums)}

    for i, num in enumerate(nums):
      if i in seen or numToIndex[num] == i:
        continue
      cycleSize = 0
      j = i
      while j not in seen:
        seen.add(j)
        j = numToIndex[nums[j]]
        cycleSize += 1
      ans += max(cycleSize - 1, 0)
    return ans

  def _getDigitSum(self, num: int) -> int:
    return sum(int(digit) for digit in str(num))


Solution = SolutionV1
