# LeetCode 3751 · 范围内总波动值 I / Total Waviness of Numbers in Range I · Medium
# 配套笔记  ../LT_3751_数学与数论_范围内总波动值_I.md
# 手算样例 1（参数列表 → 参考结果）  [120,130] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1310
# https://leetcode.cn/problems/total-waviness-of-numbers-in-range-i/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3751.Total%20Waviness%20of%20Numbers%20in%20Range%20I/README.md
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
# 区间上界只有 $10^5$，逐个数拆位统计峰谷即可。位数不足 $3$ 的波动值为 $0$；中间位与左右严格比较后累加，再对 $[num1,num2]$ 求和。
# 时间复杂度 O((num2 - num1 + 1) log num2)，空间复杂度 O(log num2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3751.Total%20Waviness%20of%20Numbers%20in%20Range%20I/README.md
class SolutionV1:
    def totalWaviness(self, num1: int, num2: int) -> int:
        def f(x: int) -> int:
            nums = []
            while x:
                # 1. 样例 1 中的一步  x=120, nums=[] → nums=[0]。
                nums.append(x % 10)
                x //= 10
            m = len(nums)
            if m < 3:
                return 0
            s = 0
            for i in range(1, m - 1):
                if nums[i] > nums[i - 1] and nums[i] > nums[i + 1]:
                    # 2. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += 1
                elif nums[i] < nums[i - 1] and nums[i] < nums[i + 1]:
                    s += 1
            return s

        return sum(f(x) for x in range(num1, num2 + 1))

Solution = SolutionV1
