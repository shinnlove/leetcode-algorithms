# LeetCode 1056 · 易混淆数 / Confusing Number · Easy
# 配套笔记  ../LT_1056_数学与数论_易混淆数.md
# 手算样例 1（参数列表 → 参考结果）  [6] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1979
# https://leetcode.cn/problems/confusing-number/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1056.Confusing%20Number/README.md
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

# 解法 1 · 逐项维护状态
# 旋转后可得到合法数字的数位只有 $0,1,6,8,9$，且 $6$ 与 $9$ 互换。从低到高检查并同时构造旋转结果，即可判断是否「易混淆」。 映射表 $d$ 给出每位旋转后的值，非法位立即失败。把映射值从低到高拼成 $y$，相当于把原数旋转 $180^\circ$。 $y\neq n$ 时成立；前导零自然消在整数里。
# 按位旋转 d 个十进制数字，时间 O(d)，数字累加版辅助 O(1)，构造字符串时为 O(d)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1056.Confusing%20Number/README.md
class SolutionV1:
    def confusingNumber(self, n: int) -> bool:
        x, y = n, 0
        d = [0, 1, -1, -1, -1, -1, 9, -1, 8, 6]
        while x:
            # 1. 样例 1 中的一步  x=6 → x=0, v=6。
            x, v = divmod(x, 10)
            if d[v] < 0:
                return False
            # 2. y 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
            y = y * 10 + d[v]
        return y != n

Solution = SolutionV1



# 解法 2 · Invert and Reverse
# A confusing number looks different when rotated 180 degrees. Only digits `0`, `1`, `6`, `8`, and `9` remain valid after rotation (`6` becomes `9` and vice versa). We invert each digit, reverse the result, and check if it differs from the original.
# 时间: O(L) 空间: O(L) extra space used
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/confusing-number.md
class SolutionV2:
    def confusingNumber(self, n: int) -> bool:
        # Use 'invertMap' to invert each valid digit.
        invert_map = {"0":"0", "1":"1", "8":"8", "6":"9", "9":"6"}
        rotated_number = []

        # Iterate over each digit of 'n'.
        for ch in str(n):
            if ch not in invert_map:
                return False

            # Append the inverted digit of 'ch' to the end of 'rotated_number'.
            rotated_number.append(invert_map[ch])

        rotated_number = "".join(rotated_number)

        # Check if the reversed 'rotated_number' equals 'n'.
        return int(rotated_number[::-1]) != n
