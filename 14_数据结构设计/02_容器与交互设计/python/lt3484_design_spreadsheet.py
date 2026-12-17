# LeetCode 3484 · 设计电子表格 / Design Spreadsheet · Medium
# 配套笔记  ../LT_3484_数据结构设计_设计电子表格.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1816
# https://leetcode.cn/problems/design-spreadsheet/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3484.Design%20Spreadsheet/README.md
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

# 解法 1 · 哈希表
# 单元格按引用读写，公式固定为 $=X+Y$，其中 $X,Y$ 是引用或整数。调用次数 $10^4$，用哈希表即可，不必开完整网格。 未赋值的引用视为 $0$，重置即删除键。 $getValue$ 去掉等号后按 $+$ 拆开：数字段直接转换，引用段用 $d.get(cell,0)$。
# 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为公式的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3484.Design%20Spreadsheet/README.md
class SpreadsheetV1:
    def __init__(self, rows: int):
        self.d = {}

    def setCell(self, cell: str, value: int) -> None:
        self.d[cell] = value

    def resetCell(self, cell: str) -> None:
        self.d.pop(cell, None)

    def getValue(self, formula: str) -> int:
        ans = 0
        for cell in formula[1:].split("+"):
            ans += int(cell) if cell[0].isdigit() else self.d.get(cell, 0)
        return ans


# Your SpreadsheetV1 object will be instantiated and called as such:
# obj = SpreadsheetV1(rows)
# obj.setCell(cell,value)
# obj.resetCell(cell)
# param_3 = obj.getValue(formula)

Spreadsheet = SpreadsheetV1
