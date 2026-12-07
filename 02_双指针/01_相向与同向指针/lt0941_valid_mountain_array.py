# LeetCode 941 · 有效的山脉数组 / Valid Mountain Array · Easy
# 02_双指针 / 01_相向与同向指针 · 全局 #546
# https://leetcode.cn/problems/valid-mountain-array/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0941.Valid%20Mountain%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/941.%20Valid%20Mountain%20Array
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
# 山脉须严格升再严格降，长度至少 $3$。从两端分别走到第一个不升/不降的位置，峰应重合且不能落在端点。左右指针各自只走一趟。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0941.Valid%20Mountain%20Array/README.md
class SolutionV1:
    def validMountainArray(self, arr: list[int]) -> bool:
        n = len(arr)
        if n < 3:
            return False
        i, j = 0, n - 1
        while i + 1 < n - 1 and arr[i] < arr[i + 1]:
            i += 1
        while j - 1 > 0 and arr[j - 1] > arr[j]:
            j -= 1
        return i == j

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return l > 0 and r < len(arr) - 1 and l == r` 给出了这一版最终取值的位置。
# 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/941.%20Valid%20Mountain%20Array
class SolutionV2:
  def validMountainArray(self, arr: list[int]) -> bool:
    if len(arr) < 3:
      return False

    l = 0
    r = len(arr) - 1

    while l + 1 < len(arr) and arr[l] < arr[l + 1]:
      l += 1
    while r > 0 and arr[r] < arr[r - 1]:
      r -= 1

    return l > 0 and r < len(arr) - 1 and l == r

Solution = SolutionV1
