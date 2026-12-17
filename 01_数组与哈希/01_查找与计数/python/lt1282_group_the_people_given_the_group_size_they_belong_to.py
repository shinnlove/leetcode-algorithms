# LeetCode 1282 · 用户分组 / Group the People Given the Group Size They Belong To · Medium
# 配套笔记  ../LT_1282_数组与哈希_用户分组.md
# 手算样例 1（参数列表 → 参考结果）  [[3,3,3,3,3,1,3]] → [[5],[0,1,2],[3,4,6]]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1561
# https://leetcode.cn/problems/group-the-people-given-the-group-size-they-belong-to/
# 哈希表或数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1282.Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To/README.md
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

# 解法 1 · 哈希表或数组
# 同一组大小的人必须恰好填满若干组。 $n ≤ 500$，按 $groupSize$ 把人收集到哈希表，再把每张名单切成该大小的连续片段。题目保证有解，切分即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 groupSizes 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1282.Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To/README.md
class SolutionV1:
    def groupThePeople(self, groupSizes: list[int]) -> list[list[int]]:
        g = defaultdict(list)
        for i, v in enumerate(groupSizes):
            # 样例 1 中的一步  i=0, g={}, v=3 → g[3]=[0]。
            g[v].append(i)
        return [v[j : j + i] for i, v in g.items() for j in range(0, len(v), i)]

Solution = SolutionV1
