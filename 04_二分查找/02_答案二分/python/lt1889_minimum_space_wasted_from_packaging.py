# LeetCode 1889 · 装包裹的最小浪费空间 / Minimum Space Wasted From Packaging · Hard
# 配套笔记  ../LT_1889_二分查找_装包裹的最小浪费空间.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,5],[[4,8],[2,8]]] → 6
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1961
# https://leetcode.cn/problems/minimum-space-wasted-from-packaging/
# 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1889.Minimum%20Space%20Wasted%20From%20Packaging/README.md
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

# 解法 1 · 排序 + 二分查找
# 每个供应商提供一组箱子，箱子只能装不大于其尺寸的包裹且每个箱子至多一个包裹，求最小浪费空间。包裹与箱子都可达 $10^5$，对每个箱子扫描包裹不可行。 包裹排序后，对每个供应商的箱子也排序。用二分把能装进当前箱子、尚未装箱的包裹一次性切出，累加 $b×$ 个数。总空间减包裹总和即浪费，取各供应商的最小者。
# 时间复杂度 O(n log n + l log l + l log n)，空间复杂度 O(log n + log l)。其中 n 是包裹的数量，而 l 是所有箱子的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1889.Minimum%20Space%20Wasted%20From%20Packaging/README.md
class SolutionV1:
    def minWastedSpace(self, packages: list[int], boxes: list[list[int]]) -> int:
        mod = 10**9 + 7
        ans = inf
        # 1. 先使 packages 有序，后面的二分才能根据中点判断整侧元素。
        packages.sort()
        for box in boxes:
            # 2. 先使 box 有序，后面的二分才能根据中点判断整侧元素。
            box.sort()
            if packages[-1] > box[-1]:
                continue
            s = i = 0
            for b in box:
                # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                j = bisect_right(packages, b, lo=i)
                # 3. 样例 1 中的一步  s=0, j=2, i=0 → s=8。
                s += (j - i) * b
                i = j
            # 4. ans 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
            ans = min(ans, s)
        if ans == inf:
            return -1
        return (ans - sum(packages)) % mod

Solution = SolutionV1
