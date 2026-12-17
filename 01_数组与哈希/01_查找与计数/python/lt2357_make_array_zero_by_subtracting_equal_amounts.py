# LeetCode 2357 · 使数组中所有元素都等于零 / Make Array Zero by Subtracting Equal Amounts · Easy
# 配套笔记  ../LT_2357_数组与哈希_使数组中所有元素都等于零.md
# 手算样例 1（参数列表 → 参考结果）  [[1,5,0,3,5]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1102
# https://leetcode.cn/problems/make-array-zero-by-subtracting-equal-amounts/
# 哈希表或数组、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2357.Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2357.%20Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts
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

# 解法 1 · 哈希表或数组
# 每次选一个正数 $x$ 并从所有 $≥ x$ 的元素中减去 $x$，等价于消去一种正值。 $n ≤ 100$，统计不同正数即可。 零不被操作改变，也不产生新的正值种类。答案等于集合 $\{x \in nums: x>0\}$ 的大小。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2357.Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts/README.md
class SolutionV1:
    def minimumOperations(self, nums: list[int]) -> int:
        return len({x for x in nums if x})

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2357.%20Make%20Array%20Zero%20by%20Subtracting%20Equal%20Amounts
class SolutionV2:
  def minimumOperations(self, nums: list[int]) -> int:
    return len(set(nums) - {0})

Solution = SolutionV1
