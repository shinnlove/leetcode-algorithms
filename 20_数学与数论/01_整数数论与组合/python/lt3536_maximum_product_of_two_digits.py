# LeetCode 3536 · 两个数字的最大乘积 / Maximum Product of Two Digits · Easy
# 配套笔记  ../LT_3536_数学与数论_两个数字的最大乘积.md
# 手算样例 1（参数列表 → 参考结果）  [31] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #972
# https://leetcode.cn/problems/maximum-product-of-two-digits/
# 找到最大和次大数字、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3536.Maximum%20Product%20of%20Two%20Digits/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3536.%20Maximum%20Product%20of%20Two%20Digits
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

# 解法 1 · 找到最大和次大数字
# 两位数字之积在选取最大与次大时最大，与数位顺序无关。拆位维护 $a ≥ b$ 两个变量即可，不必把数字存进数组再排序。 遍历 $O(log n)$ 位后返回 $a · b$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是输入数字的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3536.Maximum%20Product%20of%20Two%20Digits/README.md
class SolutionV1:
    def maxProduct(self, n: int) -> int:
        a = b = 0
        while n:
            n, x = divmod(n, 10)
            # 边界自测  令 a 恰好等于 x，不会进入这一分支。若改变比较符号，最小反例是什么？
            if a < x:
                a, b = x, a
            elif b < x:
                b = x
        return a * b

# 解法 2 · 排序
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3536.%20Maximum%20Product%20of%20Two%20Digits
class SolutionV2:
  def maxProduct(self, n: int) -> int:
    s = sorted(str(n))
    return int(s[-1]) * int(s[-2])

Solution = SolutionV1



# 解法 3 · 频数表, 贪心
# 时间 O(d + 10)，空间 O(10)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-of-two-digits.cpp
# Time:  O(d + 10)
# Space: O(10)

# freq table, greedy
class SolutionV3(object):
    def maxProduct(self, n):
        """
        :type n: int
        :rtype: int
        """
        MAX_COUNT = 2
        def count(n):
            cnt = [0]*10
            while n:
                n, r = divmod(n, 10)
                cnt[r] += 1
            return cnt

        cnt = count(n)
        result = 1
        c = MAX_COUNT
        for d in reversed(range(9+1)):
            if c == 0:
                break
            while cnt[d] and c:
                cnt[d] -= 1
                c -= 1
                result *= d
        return result
