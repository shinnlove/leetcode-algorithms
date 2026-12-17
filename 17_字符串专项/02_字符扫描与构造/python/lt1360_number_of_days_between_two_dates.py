# LeetCode 1360 · 日期之间隔几天 / Number of Days Between Two Dates · Easy
# 配套笔记  ../LT_1360_字符串专项_日期之间隔几天.md
# 手算样例 1（参数列表 → 参考结果）  ["2019-06-29","2019-06-30"] → 1
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1210
# https://leetcode.cn/problems/number-of-days-between-two-dates/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1360.Number%20of%20Days%20Between%20Two%20Dates/README.md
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
# 两个合法日期相差的天数。直接按月累加容易漏闰年。把两天都换成距 $1971$-$01$-$01$ 的天数：先按年累加 $365$ 或 $366$，再按月查表（二月视闰年），最后加日，两者相减取绝对。
# 时间复杂度 O(y + m)，空间复杂度 O(1)。其中 y 表示给定的日期距离 `1971-01-01` 的年数，而 m 表示给定的日期的月数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1360.Number%20of%20Days%20Between%20Two%20Dates/README.md
class SolutionV1:
    def daysBetweenDates(self, date1: str, date2: str) -> int:
        def isLeapYear(year: int) -> bool:
            return year % 4 == 0 and (year % 100 != 0 or year % 400 == 0)

        def daysInMonth(year: int, month: int) -> int:
            days = [
                31,
                28 + int(isLeapYear(year)),
                31,
                30,
                31,
                30,
                31,
                31,
                30,
                31,
                30,
                31,
            ]
            return days[month - 1]

        def calcDays(date: str) -> int:
            year, month, day = map(int, date.split("-"))
            days = 0
            for y in range(1971, year):
                # 样例 1 中的一步  days=0, y=1971 → days=365。
                days += 365 + int(isLeapYear(y))
            for m in range(1, month):
                days += daysInMonth(year, m)
            days += day
            return days

        return abs(calcDays(date1) - calcDays(date2))

Solution = SolutionV1
