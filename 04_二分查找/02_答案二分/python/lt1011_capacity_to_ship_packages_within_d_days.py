# LeetCode 1011 · 在 D 天内送达包裹的能力 / Capacity To Ship Packages Within D Days · Medium
# 配套笔记  ../LT_1011_二分查找_在_D_天内送达包裹的能力.md
# 容量越大运输所需天数越少。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10],5] → 15
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #298
# https://leetcode.cn/problems/capacity-to-ship-packages-within-d-days/
# 二分查找、Linear Search
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1011.Capacity%20To%20Ship%20Packages%20Within%20D%20Days/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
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

# 解法 1 · 二分查找
# 运载能力的下界是最重包裹，上界是全部重量之和，在该范围内逐一验证所需天数， $n≤ 5× 10^4$ 且总和可达千万级，线性枚举不可行。 能力增大时所需天数不会增加，因此「能否在 $days$ 天内运完」对能力值单调，最小可行能力可以用二分定位。 对给定上限 $x$，按顺序把包裹装入当前船，超重则换一天。在 $[max w_i,\sum w_i]$ 上二分第一次使 $check$ 为真的位置。 我们注意到，如果运载能力 $x$ 能够在 $days$ 天内运送完所有包裹，那么运载能力 $x + 1$ 也能在 $days$ 天内运送完所有包裹。也即是说，随着运载能力的增加，运送天数只会减少，不会增加。这存在一个单调性，因此我们可以使用二分查找的方法来寻找最小的运载能力。
# 时间复杂度 O(n log Σ\limits_{i=0}^{n-1} weights[i])，空间复杂度 O(1)。其中 n 为包裹数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1011.Capacity%20To%20Ship%20Packages%20Within%20D%20Days/README.md
class SolutionV1:
    def shipWithinDays(self, weights: list[int], days: int) -> int:
        def check(mx):
            ws, cnt = 0, 1
            for w in weights:
                # 1. 样例 1 中的一步  ws=1, w=2 → ws=3。
                ws += w
                if ws > mx:
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    ws = w
            return cnt <= days

        left, right = max(weights), sum(weights) + 1
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return left + bisect_left(range(left, right), True, key=check)

# 解法 2 · 线性扫描
# The minimum possible ship capacity must be at least as large as the heaviest package (otherwise that package could never be shipped). Starting from this minimum value, we can try each capacity one by one, simulating the shipping process to see if all packages can be delivered within the given number of days. The first capacity that works is our answer.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
class SolutionV2:
    def shipWithinDays(self, weights: List[int], days: int) -> int:
        res = max(weights)
        while True:
            ships = 1
            cap = res
            for w in weights:
                if cap - w < 0:
                    ships += 1
                    cap = res
                cap -= w

            if ships <= days:
                return res

            # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            res += 1

Solution = SolutionV1



# 解法 3 · 递归调用实现
# Instead of checking every capacity linearly, we can use binary search because the problem has a monotonic property: if a capacity works, any larger capacity will also work. The search space ranges from the maximum package weight (minimum valid capacity) to the sum of all weights (shipping everything in one day). For each mid-point capacity, we check if it allows shipping within the day limit and adjust our search accordingly.
# 时间: O(n log n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/capacity-to-ship-packages-within-d-days.md
class SolutionV3:
    def shipWithinDays(self, weights: List[int], days: int) -> int:
        l, r = max(weights), sum(weights)
        res = r

        def canShip(cap):
            ships, currCap = 1, cap
            for w in weights:
                if currCap - w < 0:
                    ships += 1
                    if ships > days:
                        return False
                    currCap = cap

                currCap -= w
            return True

        while l <= r:
            cap = (l + r) // 2
            if canShip(cap):
                # res 是滚动维护的历史最小值。新候选 cap 不能改进时保留原值。
                res = min(res, cap)
                r = cap - 1
            else:
                l = cap + 1

        return res
