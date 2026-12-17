# LeetCode 1822 · 数组元素积的符号 / Sign of the Product of an Array · Easy
# 配套笔记  ../LT_1822_数学与数论_数组元素积的符号.md
# 手算样例 1（参数列表 → 参考结果）  [[-1,-2,-3,-4,3,2,1]] → 1
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #879
# https://leetcode.cn/problems/sign-of-the-product-of-an-array/
# 直接遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1822.Sign%20of%20the%20Product%20of%20an%20Array/README.md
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

# 解法 1 · 直接遍历
# 乘积的符号只取决于是否出现 $0$ 以及负数的个数。若先算出全部乘积再取符号，中间结果可能溢出。 从左到右维护符号 $ans$，遇 $0$ 立即返回，遇负数则翻转 $ans$。遍历结束即得乘积符号，全程使用常数空间且无需乘法。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1822.Sign%20of%20the%20Product%20of%20an%20Array/README.md
class SolutionV1:
    def arraySign(self, nums: list[int]) -> int:
        ans = 1
        for v in nums:
            if v == 0:
                return 0
            # 边界自测  令 v 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if v < 0:
                ans *= -1
        return ans

Solution = SolutionV1
