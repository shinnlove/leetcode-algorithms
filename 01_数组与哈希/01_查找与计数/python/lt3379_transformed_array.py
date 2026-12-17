# LeetCode 3379 · 转换数组 / Transformed Array · Easy
# 配套笔记  ../LT_3379_数组与哈希_转换数组.md
# 手算样例 1（参数列表 → 参考结果）  [[3,-2,1,1]] → [1,1,1,3]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1514
# https://leetcode.cn/problems/transformed-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3379.Transformed%20Array/README.md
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
# 从 $i$ 出发按 $nums[i]$ 的符号移动 $|nums[i]|$ 步（环形），写入落点的值。 $n ≤ 100$，直接算下标。 步数对 $n$ 取模时注意负数： $(i + x \bmod n + n) \bmod n$ 即可。 结果数组与原数组分离，避免覆盖尚未使用的 $nums[i]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3379.Transformed%20Array/README.md
class SolutionV1:
    def constructTransformedArray(self, nums: list[int]) -> list[int]:
        # 样例 1 中的一步  nums=[3,-2,1,1] → n=4。
        n = len(nums)
        return [nums[(i + x % n + n) % n] for i, x in enumerate(nums)]

Solution = SolutionV1
