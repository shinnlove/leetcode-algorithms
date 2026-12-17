# LeetCode 551 · 学生出勤记录 I / Student Attendance Record I · Easy
# 配套笔记  ../LT_0551_字符串专项_学生出勤记录_I.md
# 手算样例 1（参数列表 → 参考结果）  ["PPALLP"] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1372
# https://leetcode.cn/problems/student-attendance-record-i/
# 字符串遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0551.Student%20Attendance%20Record%20I/README.md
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

# 解法 1 · 字符串遍历
# 合法记录至多一个 `'A'`，且不能有连续三个 `'L'`。扫描一遍计数即可，无需正则。 统计 `'A'` 的个数，并检查是否出现子串 `LLL`。两者同时满足则返回真。字符串长度不超过 $1000$，线性扫描足够。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0551.Student%20Attendance%20Record%20I/README.md
class SolutionV1:
    def checkRecord(self, s: str) -> bool:
        return s.count('A') < 2 and 'LLL' not in s

Solution = SolutionV1



# 解法 2 · 正则表达式
# 一直错的原因是没看清题，题目说的是不超过一个A或者两个连续的L，直接求解有点麻烦，可以用正则表达式。 .*匹配的是任意字符重复0次或者任意次，一行代码搞定。
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/551.%20Student%20Attendance%20Record%20I%20%E5%AD%A6%E7%94%9F%E5%87%BA%E5%8B%A4%E8%AE%B0%E5%BD%95%20I.md
class SolutionV2:
    def checkRecord(self, s):
        """
        :type s: str
        :rtype: bool
        """
        return not re.match(".*A.*A.*", s) and not re.match(".*LLL.*", s)
