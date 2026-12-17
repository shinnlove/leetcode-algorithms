# LeetCode 2535 · 数组元素和与数字和的绝对差 / Difference Between Element Sum and Digit Sum of an Array · Easy
# 配套笔记  ../LT_2535_数学与数论_数组元素和与数字和的绝对差.md
# 手算样例 1（参数列表 → 参考结果）  [[1,15,6,3]] → 9
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1638
# https://leetcode.cn/problems/difference-between-element-sum-and-digit-sum-of-an-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2535.Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array/README.md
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

# 解法 1 · 模拟
# 元素和减去各位数字之和的绝对值。每个数拆位即可，无需额外结构。 遍历时累加原值到 $x$，同时除十取余累加到 $y$。元素和从不小于数字和，直接返回 $x-y$。
# 时间复杂度 O(n log_{10} M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2535.Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array/README.md
class SolutionV1:
    def differenceOfSum(self, nums: list[int]) -> int:
        x = y = 0
        for v in nums:
            # 样例 1 中的一步  x=0, v=1 → x=1。
            x += v
            while v:
                y += v % 10
                v //= 10
        return x - y

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2535.%20Difference%20Between%20Element%20Sum%20and%20Digit%20Sum%20of%20an%20Array
class SolutionV2:
  def differenceOfSum(self, nums: list[int]) -> int:
    elementSum = sum(nums)
    digitSum = self._getAllDigitSum(nums)
    return abs(elementSum - digitSum)

  def _getAllDigitSum(self, nums: list[int]) -> int:
    return sum(self._getDigitSum(num) for num in nums)

  def _getDigitSum(self, num: int) -> int:
    return sum(int(digit) for digit in str(num))
