# LeetCode 937 · 重新排列日志文件 / Reorder Data in Log Files · Medium
# 配套笔记  ../LT_0937_字符串专项_重新排列日志文件.md
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1364
# https://leetcode.cn/problems/reorder-data-in-log-files/
# 自定义排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0937.Reorder%20Data%20in%20Log%20Files/README.md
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

# 解法 1 · 自定义排序
# 字母日志按内容再按标识符排序，数字日志保持原相对顺序且整体在后。用稳定的自定义键：字母日志键为 $(0,content,id)$，数字日志键为 $(1,)$，一次排序即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是日志的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0937.Reorder%20Data%20in%20Log%20Files/README.md
class SolutionV1:
    def reorderLogFiles(self, logs: list[str]) -> list[str]:
        def f(log: str):
            id_, rest = log.split(" ", 1)
            return (0, rest, id_) if rest[0].isalpha() else (1,)

        return sorted(logs, key=f)

Solution = SolutionV1
