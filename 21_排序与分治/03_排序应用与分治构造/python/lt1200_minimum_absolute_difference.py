# LeetCode 1200 · 最小绝对差 / Minimum Absolute Difference · Easy
# 配套笔记  ../LT_1200_排序与分治_最小绝对差.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,1,3]] → [[1,2],[2,3],[3,4]]
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #571
# https://leetcode.cn/problems/minimum-absolute-difference/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1200.Minimum%20Absolute%20Difference/README.md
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

# 解法 1 · 排序
# 若枚举全部数对计算绝对差，时间复杂度为 $O(n^2)$。 $n ≤ 10^5$ 时不可行。 注意到排序后任意两数之差不小于它们之间相邻对的差，因此全局最小绝对差只可能出现在相邻元素上。 为此先将 $arr$ 排序，一遍扫描相邻差得到最小值 $mi$，再收集所有差恰为 $mi$ 的相邻对。排序决定了候选集合，两次线性扫描分别求极值与收集答案。 根据题目描述，我们需要找出数组 $arr$ 中任意两个元素的最小绝对差，因此我们可以先对数组 $arr$ 排序，随后遍历相邻元素，得到最小绝对差 $mi$。 最后我们再遍历相邻元素，找出所有最小绝对差等于 $mi$ 的元素对。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1200.Minimum%20Absolute%20Difference/README.md
class SolutionV1:
    def minimumAbsDifference(self, arr: list[int]) -> list[list[int]]:
        # 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        arr.sort()
        mi = min(b - a for a, b in pairwise(arr))
        return [[a, b] for a, b in pairwise(arr) if b - a == mi]

Solution = SolutionV1
