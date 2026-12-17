# LeetCode 228 · 汇总区间 / Summary Ranges · Easy
# 配套笔记  ../LT_0228_区间与扫描线_汇总区间.md
# 整数连续段压缩为区间字符串。
# 手算样例 1（参数列表 → 参考结果）  [[0,1,2,4,5,7]] → ["0->2","4->5","7"]
# 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
# 12_区间与扫描线 / 01_合并插入与交集 · 全局 #178
# https://leetcode.cn/problems/summary-ranges/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0228.Summary%20Ranges/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/228.%20Summary%20Ranges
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

# 解法 1 · 双指针
# 数组已有序且无重复，连续段即相邻差为 $1$ 的最长区间。一次扫描即可切分。 双指针 $i,j$ 标出一段，直到 $nums[j+1]\neq nums[j]+1$，再格式化为单点或 $a{\to}b$。 我们可以用双指针 $i$ 和 $j$ 找出每个区间的左右端点。 遍历数组，当 $j + 1 < n$ 且 $nums[j + 1] = nums[j] + 1$ 时，指针 $j$ 向右移动，否则区间 $[i, j]$ 已经找到，将其加入答案，然后将指针 $i$ 移动到 $j + 1$ 的位置，继续寻找下一个区间。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0228.Summary%20Ranges/README.md
class SolutionV1:
    def summaryRanges(self, nums: list[int]) -> list[str]:
        def f(i: int, j: int) -> str:
            return str(nums[i]) if i == j else f'{nums[i]}->{nums[j]}'

        i = 0
        n = len(nums)
        ans = []
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            j = i
            while j + 1 < n and nums[j + 1] == nums[j] + 1:
                # 2. 样例 1 中的一步  j=0 → j=1。
                j += 1
            ans.append(f(i, j))
            i = j + 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/228.%20Summary%20Ranges
class SolutionV2:
  def summaryRanges(self, nums: list[int]) -> list[str]:
    ans = []

    i = 0
    while i < len(nums):
      begin = nums[i]
      while i < len(nums) - 1 and nums[i] == nums[i + 1] - 1:
        i += 1
      end = nums[i]
      if begin == end:
        ans.append(str(begin))
      else:
        ans.append(str(begin) + "->" + str(end))
      i += 1

    return ans

Solution = SolutionV1
