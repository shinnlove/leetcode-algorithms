# LeetCode 3158 · 求出出现两次数字的 XOR 值 / Find the XOR of Numbers Which Appear Twice · Easy
# 配套笔记  ../LT_3158_位运算_求出出现两次数字的_XOR_值.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,1,3]] → 1
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1535
# https://leetcode.cn/problems/find-the-xor-of-numbers-which-appear-twice/
# 计数、位运算、哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-xor-of-numbers-which-appear-twice.cpp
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

# 解法 1 · 计数
# 只把出现恰好两次的数异或起来。值域很小，计数后筛选即可。 一次遍历统计频次，再把频次为 $2$ 的键异或。空则得到 $0$。 用 `Counter` 后 `reduce(xor, ...)` 得到答案，时间为线性。
# 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值或数组 nums 不同数字的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md
class SolutionV1:
    def duplicateNumbersXOR(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[1,2,1,3] → cnt={1:2,2:1,3:1}。
        cnt = Counter(nums)
        return reduce(xor, [x for x, v in cnt.items() if v == 2], 0)

# 解法 2 · 位运算
# 方法一使用哈希表，在 $1≤ nums[i]≤ 50$ 时空间可再压到常数。 一个 $64$ 位掩码足以标记每个值是否出现过；第二次见到便异或进答案。 遍历时若 $mask$ 第 $x$ 位已立则 $ans\oplus=x$，否则置位。无需额外数组。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3158.Find%20the%20XOR%20of%20Numbers%20Which%20Appear%20Twice/README.md
class SolutionV2:
    def duplicateNumbersXOR(self, nums: list[int]) -> int:
        ans = mask = 0
        for x in nums:
            # 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
            if mask >> x & 1:
                ans ^= x
            else:
                mask |= 1 << x
        return ans

# 解法 3 · 哈希表
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-xor-of-numbers-which-appear-twice.cpp
# Time:  O(n)
# Space: O(n)

# hash table
class SolutionV3(object):
    def duplicateNumbersXOR(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        return reduce(lambda x, y: x^y, nums, 0)^reduce(lambda x, y: x^y, set(nums), 0)


# Time:  O(n)
# Space: O(n)
import collections


# freq table

Solution = SolutionV1
