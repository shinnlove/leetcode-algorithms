# LeetCode 1072 · 按列翻转得到最大值等行数 / Flip Columns For Maximum Number of Equal Rows · Medium
# 配套笔记  ../LT_1072_数组与哈希_按列翻转得到最大值等行数.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,1]]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1655
# https://leetcode.cn/problems/flip-columns-for-maximum-number-of-equal-rows/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1072.Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows/README.md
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
# 翻转若干列后，相同的行会变成全 $0$ 或全 $1$。两行能同时被翻成相等，当且仅当它们相同或互为取反。 $m,n≤ 300$，应按模式计数而不是枚举 $2^n$ 种翻转。 把每行规范化为「首元素为 $0$」的形式：若以 $1$ 开头则整行取反。这样互反的两行落入同一键。 哈希表统计规范化元组的出现次数，最大值即为答案。
# 时间复杂度 O(mn)，空间复杂度 O(m)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1072.Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows/README.md
class SolutionV1:
    def maxEqualRowsAfterFlips(self, matrix: list[list[int]]) -> int:
        cnt = Counter()
        for row in matrix:
            t = tuple(row) if row[0] == 0 else tuple(x ^ 1 for x in row)
            # cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[t] += 1
        return max(cnt.values())

Solution = SolutionV1
