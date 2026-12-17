# LeetCode 3741 · 三个相等元素之间的最小距离 II / Minimum Distance Between Three Equal Elements II · Medium
# 配套笔记  ../LT_3741_数组与哈希_三个相等元素之间的最小距离_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,1,1,3]] → 6
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1938
# https://leetcode.cn/problems/minimum-distance-between-three-equal-elements-ii/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3741.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20II/README.md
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
# 与上一题同一公式，只是 $n$ 到了 $10^5$。相邻三项仍然最优，按值分组后线性扫描每条下标列表即可，不必枚举所有三元组。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3741.Minimum%20Distance%20Between%20Three%20Equal%20Elements%20II/README.md
class SolutionV1:
    def minimumDistance(self, nums: list[int]) -> int:
        g = defaultdict(list)
        for i, x in enumerate(nums):
            # 1. 样例 1 中的一步  i=0, g={}, x=1 → g[1]=[0]。
            g[x].append(i)
        ans = inf
        for ls in g.values():
            for h in range(len(ls) - 2):
                i, k = ls[h], ls[h + 2]
                # 2. ans 是滚动维护的历史最小值。新候选 (k - i) * 2 不能改进时保留原值。
                ans = min(ans, (k - i) * 2)
        return -1 if ans == inf else ans

Solution = SolutionV1
