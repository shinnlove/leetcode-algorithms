# LeetCode 455 · 分发饼干 / Assign Cookies · Easy
# 配套笔记  ../LT_0455_贪心_分发饼干.md
# 排序后用最小满足胃口的饼干。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[1,1]] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #349
# https://leetcode.cn/problems/assign-cookies/
# 排序 + 双指针、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0455.Assign%20Cookies/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/assign-cookies.md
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

# 解法 1 · 排序 + 双指针
# 一块饼干最多满足一个孩子，希望满足人数最多。应把小饼干留给胃口小的孩子，否则大饼干被小胃口浪费。 两数组排序后，指针扫饼干：太小就换下一块，够大则同时前进。饼干用尽则返回已满足人数。 排序后双指针保证每块饼干都尽量分给当前最容易满足的孩子。 根据题目描述，我们应该优先将饼干分配给胃口值小的孩子，这样可以尽可能满足更多的孩子。
# 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。其中 m 和 n 分别为数组 g 和 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0455.Assign%20Cookies/README.md
class SolutionV1:
    def findContentChildren(self, g: list[int], s: list[int]) -> int:
        # 先把 g 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        g.sort()
        s.sort()
        j = 0
        for i, x in enumerate(g):
            while j < len(s) and s[j] < g[i]:
                j += 1
            if j >= len(s):
                return i
            j += 1
        return len(g)

# 解法 2 · 枚举所有候选
# For each child, we want to find the smallest cookie that can satisfy them. Using the smallest sufficient cookie for each child leaves larger cookies available for greedier children. We iterate through children, and for each one, scan all cookies to find the smallest one that works. Once a cookie is used, we mark it as unavailable.
# 时间: O(n * m + m log m) 空间: O(1) or O(m) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/assign-cookies.md
class SolutionV2:
    def findContentChildren(self, g: List[int], s: List[int]) -> int:
        # 1. 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        s.sort()
        res = 0

        for i in g:
            minIdx = -1
            for j in range(len(s)):
                if s[j] < i:
                    continue

                if minIdx == -1 or s[minIdx] > s[j]:
                    minIdx = j

            if minIdx != -1:
                s[minIdx] = -1
                # 2. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1

        return res

Solution = SolutionV1
