# LeetCode 2119 · 反转两次的数字 / A Number After a Double Reversal · Easy
# 配套笔记  ../LT_2119_数学与数论_反转两次的数字.md
# 手算样例 1（参数列表 → 参考结果）  [526] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1097
# https://leetcode.cn/problems/a-number-after-a-double-reversal/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2119.A%20Number%20After%20a%20Double%20Reversal/README.md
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

# 解法 1 · 数学
# 反转整数会丢掉前导零，因而第二次反转能否回到原数，取决于第一次是否丢掉了末尾零。对 $num$ 做两次真实反转即可验证，但数字范围虽不大，仍可直接看数位性质。 若 $num=0$，两次反转仍为 $0$。否则，第一次反转丢掉末尾零当且仅当 $num$ 含因子 $10$，即个位为 $0$。 因此当且仅当 $num=0$ 或 $num\bmod 10\neq 0$ 时答案为真。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2119.A%20Number%20After%20a%20Double%20Reversal/README.md
class SolutionV1:
    def isSameAfterReversals(self, num: int) -> bool:
        return num == 0 or num % 10 != 0

Solution = SolutionV1



# 解法 2 · Heuristic
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2119.%20A%20Number%20After%20a%20Double%20Reversal
class SolutionV2:
  def isSameAfterReversals(self, num: int) -> bool:
    def getReversed(num: int) -> int:
      reversed = 0
      while num > 0:
        # reversed 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
        reversed = reversed * 10 + num % 10
        num //= 10
      return reversed

    reversed1 = getReversed(num)
    reversed2 = getReversed(reversed1)
    return reversed2 == num
