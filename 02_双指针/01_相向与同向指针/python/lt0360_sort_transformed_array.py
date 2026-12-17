# LeetCode 360 · 有序转化数组 / Sort Transformed Array · Medium
# 配套笔记  ../LT_0360_双指针_有序转化数组.md
# 手算样例 1（参数列表 → 参考结果）  [[-4,-2,2,4],1,3,5] → [3,9,15,33]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1029
# https://leetcode.cn/problems/sort-transformed-array/
# 数学 + 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0360.Sort%20Transformed%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/360.%20Sort%20Transformed%20Array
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

# 解法 1 · 数学 + 双指针
# $nums$ 已排序，对 $ax^2+bx+c$ 后再排序。直接计算再 $O(n log n)$ 排序即可，但二次函数在有序定义域上单调性已知。 $a>0$ 开口向上，两端较大，从答案尾部填较大值； $a≤ 0$ 则两端较小，从头部填较小值。双指针向内收，一次线性完成。 根据数学知识可知，二次函数的图像是一条抛物线，当 $a \gt 0$ 时，抛物线开口向上，顶点为最小值；当 $a \lt 0$ 时，抛物线开口向下，顶点为最大值。 由于数组 $nums$ 已经排好序，我们可以使用双指针分别指向数组的两端，根据 $a$ 的正负决定从结果数组的头部还是尾部开始填充较大（或较小）的值。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0360.Sort%20Transformed%20Array/README.md
class SolutionV1:
    def sortTransformedArray(
        self, nums: list[int], a: int, b: int, c: int
    ) -> list[int]:
        def f(x: int) -> int:
            return a * x * x + b * x + c

        n = len(nums)
        i, j = 0, n - 1
        # 1. 样例 1 中的一步  n=4 → ans=[0,0,0,0]。
        ans = [0] * n
        for k in range(n):
            y1, y2 = f(nums[i]), f(nums[j])
            # 2. 边界自测  令 a 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if a > 0:
                if y1 > y2:
                    ans[n - k - 1] = y1
                    i += 1
                else:
                    ans[n - k - 1] = y2
                    j -= 1
            else:
                if y1 > y2:
                    ans[k] = y2
                    j -= 1
                else:
                    ans[k] = y1
                    i += 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/360.%20Sort%20Transformed%20Array
class SolutionV2:
  def sortTransformedArray(
      self,
      nums: list[int],
      a: int,
      b: int,
      c: int,
  ) -> list[int]:
    n = len(nums)
    upward = a > 0
    ans = [0] * n

    # The concavity of f only depends on a's sign.
    def f(x: int, a: int, b: int, c: int) -> int:
      return (a * x + b) * x + c

    quad = [f(num, a, b, c) for num in nums]

    i = n - 1 if upward else 0
    l = 0
    r = n - 1
    # 当 l 和 r 指向同一位置，仍要处理这个位置。
    while l <= r:
      if upward:  # is the maximum in the both ends
        if quad[l] > quad[r]:
          ans[i] = quad[l]
          l += 1
        else:
          ans[i] = quad[r]
          r -= 1
        i -= 1
      else:  # is the minimum in the both ends
        if quad[l] < quad[r]:
          ans[i] = quad[l]
          l += 1
        else:
          ans[i] = quad[r]
          r -= 1
        i += 1

    return ans

Solution = SolutionV1
