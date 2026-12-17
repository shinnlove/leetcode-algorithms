# LeetCode 1085 · 最小元素各数位之和 / Sum of Digits in the Minimum Number · Easy
# 配套笔记  ../LT_1085_数学与数论_最小元素各数位之和.md
# 手算样例 1（参数列表 → 参考结果）  [[34,23,1,24,75,33,54,8]] → 0
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1950
# https://leetcode.cn/problems/sum-of-digits-in-the-minimum-number/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1085.Sum%20of%20Digits%20in%20the%20Minimum%20Number/README.md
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
# 只需最小值的数位和的奇偶：和为偶数返回 $1$，奇数返回 $0$。先线性找最小，再按位取模累加。 数位和 $s$ 的最低位即奇偶， $s\&1$ 为 $1$ 时返回 $0$，因此答案为 $s\&1\oplus 1$。 不必把数字转成字符串。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1085.Sum%20of%20Digits%20in%20the%20Minimum%20Number/README.md
class SolutionV1:
    def sumOfDigits(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[34,23,1,24,75,33,54,8] → x=1。
        x = min(nums)
        s = 0
        while x:
            s += x % 10
            x //= 10
        return s & 1 ^ 1

Solution = SolutionV1
