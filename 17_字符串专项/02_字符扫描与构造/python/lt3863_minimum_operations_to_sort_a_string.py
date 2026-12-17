# LeetCode 3863 · 将一个字符串排序的最小操作次数 / Minimum Operations to Sort a String · Medium
# 配套笔记  ../LT_3863_字符串专项_将一个字符串排序的最小操作次数.md
# 手算样例 1（参数列表 → 参考结果）  ["dog"] → 1
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1998
# https://leetcode.cn/problems/minimum-operations-to-sort-a-string/
# 分类讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3863.Minimum%20Operations%20to%20Sort%20a%20String/README.md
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

# 解法 1 · 分类讨论
# 每次只能排序一个真子串，求使整串非降的最少次数。 $|s| ≤ 10^5$，不能模拟多次排序。 一次操作可排好任意真子串，故答案只取决于最小、最大字符能否被一次或两次「搬到端点」。 已有序则 $0$；长度为 $2$ 且无序则无法选真子串覆盖全部，为 $-1$。最小已在首或最大已在尾，一次即可；二者之一在中间则两次；否则三次。 分类讨论覆盖全部情形，线性检查。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3863.Minimum%20Operations%20to%20Sort%20a%20String/README.md
class SolutionV1:
    def minOperations(self, s: str) -> int:
        if all(a <= b for a, b in pairwise(s)):
            return 0
        if len(s) == 2:
            return -1
        mn, mx = min(s), max(s)
        if s[0] == mn or s[-1] == mx:
            return 1
        if any(c in [mn, mx] for c in s[1:-1]):
            return 2
        return 3

Solution = SolutionV1
