# LeetCode 1176 · 健身计划评估 / Diet Plan Performance · Easy
# 配套笔记  ../LT_1176_滑动窗口_健身计划评估.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],1,3,3] → 0
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1956
# https://leetcode.cn/problems/diet-plan-performance/
# 前缀和、滑动窗口、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1176.Diet%20Plan%20Performance/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/diet-plan-performance.md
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

# 解法 1 · 前缀和
# 连续 $k$ 天热量与上下界比较后加减分。前缀和使任意窗口和 $s[i+k]-s[i]$ 为 $O(1)$，枚举起点即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 calories 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1176.Diet%20Plan%20Performance/README.md
class SolutionV1:
    def dietPlanPerformance(
        self, calories: list[int], k: int, lower: int, upper: int
    ) -> int:
        s = list(accumulate(calories, initial=0))
        ans, n = 0, len(calories)
        for i in range(n - k + 1):
            # 1. 样例 1 中的一步  s[1]=1, i=0, k=1 → t=1。
            t = s[i + k] - s[i]
            if t < lower:
                ans -= 1
            elif t > upper:
                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

# 解法 2 · 滑动窗口
# 方法一额外使用 $O(n)$ 前缀数组。定长窗口只需维护当前和：右端加入、左端减去，空间降为常数，判定规则不变。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 calories 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1176.Diet%20Plan%20Performance/README.md
class SolutionV2:
    def dietPlanPerformance(
        self, calories: list[int], k: int, lower: int, upper: int
    ) -> int:
        def check(s):
            if s < lower:
                return -1
            if s > upper:
                return 1
            return 0

        s, n = sum(calories[:k]), len(calories)
        ans = check(s)
        for i in range(k, n):
            s += calories[i] - calories[i - k]
            # 本轮对 ans 的贡献是 check(s)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += check(s)
        return ans

# 解法 3 · 枚举所有候选
# 时间: O(n * k) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/diet-plan-performance.md
class SolutionV3:
    def dietPlanPerformance(self, calories: List[int], k: int, lower: int, upper: int) -> int:
        res = 0
        for i in range(len(calories) - k + 1):
            total = 0
            for j in range(i, i + k):
                # 1. 本轮对 total 的贡献是 calories[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                total += calories[j]
            if total < lower:
                res -= 1
            elif total > upper:
                # 2. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1
        return res

Solution = SolutionV1
