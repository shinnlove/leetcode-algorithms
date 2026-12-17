# LeetCode 3914 · 使数组非递减需要的最小累计值 / Minimum Operations to Make Array Non Decreasing · Medium
# 配套笔记  ../LT_3914_贪心_使数组非递减需要的最小累计值.md
# 手算样例 1（参数列表 → 参考结果）  [[3,3,2,1]] → 2
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1523
# https://leetcode.cn/problems/minimum-operations-to-make-array-non-decreasing/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3914.Minimum%20Operations%20to%20Make%20Array%20Non%20Decreasing/README.md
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

# 解法 1 · 贪心
# 每次只允许把某个元素加一，使数组非降。从左到右若出现下降，后面的元素必须至少抬到前一个的高度，且抬高不会影响更左侧已满足的关系。 因此对每一对相邻元素 $(a,b)$，若 $a>b$，贡献恰为 $a-b$，否则为 $0$。把这些局部差额求和即为最少操作次数。 $n≤ 10^5$，一次线性扫描即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3914.Minimum%20Operations%20to%20Make%20Array%20Non%20Decreasing/README.md
class SolutionV1:
    def minOperations(self, nums: list[int]) -> int:
        return sum(max(a - b, 0) for a, b in pairwise(nums))

Solution = SolutionV1
