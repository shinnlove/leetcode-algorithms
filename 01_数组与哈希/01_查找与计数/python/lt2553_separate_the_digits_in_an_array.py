# LeetCode 2553 · 分割数组中数字的数位 / Separate the Digits in an Array · Easy
# 配套笔记  ../LT_2553_数组与哈希_分割数组中数字的数位.md
# 手算样例 1（参数列表 → 参考结果）  [[13,25,83,77]] → [1,3,2,5,8,3,7,7]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1251
# https://leetcode.cn/problems/separate-the-digits-in-an-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2553.Separate%20the%20Digits%20in%20an%20Array/README.md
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
# 按原顺序把每个整数拆成十进制数位。除十得到的是逆序数位，收集后反转再拼到答案即可。
# 时间复杂度 O(n log_{10} M)，空间复杂度 O(n log_{10} M)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2553.Separate%20the%20Digits%20in%20an%20Array/README.md
class SolutionV1:
    def separateDigits(self, nums: list[int]) -> list[int]:
        ans = []
        for x in nums:
            t = []
            while x:
                # 样例 1 中的一步  x=13, t=[] → t=[3]。
                t.append(x % 10)
                x //= 10
            ans.extend(t[::-1])
        return ans

Solution = SolutionV1
