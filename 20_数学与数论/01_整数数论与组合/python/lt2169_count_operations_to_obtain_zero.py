# LeetCode 2169 · 得到 0 的操作数 / Count Operations to Obtain Zero · Easy
# 配套笔记  ../LT_2169_数学与数论_得到_0_的操作数.md
# 手算样例 1（参数列表 → 参考结果）  [2,3] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1488
# https://leetcode.cn/problems/count-operations-to-obtain-zero/
# 模拟、数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2169.Count%20Operations%20to%20Obtain%20Zero/README.md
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
# 每次从较大数中减去较小数，直到一方为 $0$，这与辗转相减相同。数值不超过 $10^4$，直接模拟步数可接受。 循环中比较 $num1$ 与 $num2$，减去较小者并计数。 任一方为 $0$ 时返回计数。
# 时间复杂度 O(m)，空间复杂度 O(1)。其中 m 为 num1 和 num2 的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2169.Count%20Operations%20to%20Obtain%20Zero/README.md
class SolutionV1:
    def countOperations(self, num1: int, num2: int) -> int:
        ans = 0
        while num1 and num2:
            if num1 >= num2:
                # 1. 样例 1 中的一步  num1=2, num2=1 → num1=1。
                num1 -= num2
            else:
                num2 -= num1
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return ans

# 解法 2 · 数学
# 方法一在两数相差很大时会减许多次。辗转相减可改成辗转相除：一次加上商、把被减数换成余数。 步数降到 $O(log m)$，与欧几里得算法同阶。
# 时间复杂度 O(log m)，空间复杂度 O(1)。其中 m 为 num1 和 num2 的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2169.Count%20Operations%20to%20Obtain%20Zero/README.md
class SolutionV2:
    def countOperations(self, num1: int, num2: int) -> int:
        ans = 0
        while num1 and num2:
            # 边界自测  令 num1 恰好等于 num2，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if num1 >= num2:
                ans += num1 // num2
                num1 %= num2
            else:
                ans += num2 // num1
                num2 %= num1
        return ans

Solution = SolutionV1
