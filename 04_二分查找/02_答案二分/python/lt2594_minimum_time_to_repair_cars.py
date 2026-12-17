# LeetCode 2594 · 修车的最少时间 / Minimum Time to Repair Cars · Medium
# 配套笔记  ../LT_2594_二分查找_修车的最少时间.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,3,1],10] → 16
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #688
# https://leetcode.cn/problems/minimum-time-to-repair-cars/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2594.Minimum%20Time%20to%20Repair%20Cars/README.md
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
# 第 $i$ 名工人修 $x$ 辆车耗时 $r_i x^2$，工人并行，求修完 $cars$ 辆的最短时间。分配方案很多，时间范围达 $r· cars^2$。 时间越长能修的车越多，故对 $t$ 二分。时刻 $t$ 时工人 $r$ 能修 $⌊\sqrt{t/r}⌋$ 辆，总和达到 $cars$ 则可行。 $bisect\_left$ 给出最小 $t$。 我们注意到，修车时间越长，修理的汽车数目也越多。因此，我们可以将修车时间作为二分查找的目标，二分查找修车时间的最小值。 我们定义二分查找的左右边界分别为 $left=0$, $right=ranks[0] × cars × cars$。接下来二分枚举修车时间 $mid$，每个机械工可以修理的汽车数目为 $⌊ \sqrt{\frac{mid}{r}} ⌋$，其中 $⌊ x ⌋$ 表示向下取整。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 为机械工的数量，而 M 为二分查找的上界。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2594.Minimum%20Time%20to%20Repair%20Cars/README.md
class SolutionV1:
    def repairCars(self, ranks: list[int], cars: int) -> int:
        def check(t: int) -> bool:
            return sum(int(sqrt(t // r)) for r in ranks) >= cars

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(ranks[0] * cars * cars), True, key=check)

Solution = SolutionV1



# 解法 2 · 频数表, 二分查找
# 时间 O(mx * log(mn * c^2)) = O(mx * (logc + log(mn))), c = cars, mx = max(ranks), mn = min(ranks)，空间 O(mx)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-repair-cars.cpp
# Time:  O(mx * log(mn * c^2)) = O(mx * (logc + log(mn))), c = cars, mx = max(ranks), mn = min(ranks)
# Space: O(mx)

import collections


# freq table, binary search
class SolutionV2(object):
    def repairCars(self, ranks, cars):
        """
        :type ranks: List[int]
        :type cars: int
        :rtype: int
        """
        def check(x):
            return sum(int((x//k)**0.5)*v for k, v in cnt.items()) >= cars

        cnt = collections.Counter(ranks)
        left, right = 1, min(cnt.keys())*cars**2
        while left <= right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left+(right-left)//2
            if check(mid):
                right = mid-1
            else:
                # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid+1
        return left


# Time:  O(c * log(mx)), c = cars, mx = max(ranks)
# Space: O(mx)
import collections
import heapq


# freq table, heap, simulation



# 解法 3 · 频数表, 堆, 模拟
# 时间 O(c * log(mx)), c = cars, mx = max(ranks)，空间 O(mx)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-repair-cars.cpp
import collections
class SolutionV3(object):
    def repairCars(self, ranks, cars):
        """
        :type ranks: List[int]
        :type cars: int
        :rtype: int
        """
        cnt = collections.Counter(ranks)
        min_heap = [(r*1**2, 1) for r in cnt.keys()]
        heapq.heapify(min_heap)
        # 边界自测  令 cars 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while cars > 0:
            t, k = heapq.heappop(min_heap)
            r = t//k**2
            cars -= cnt[r]
            k += 1
            heapq.heappush(min_heap, (r*k**2, k))
        return t
