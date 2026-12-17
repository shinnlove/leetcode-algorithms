# LeetCode 3296 · 移山所需的最少秒数 / Minimum Number of Seconds to Make Mountain Height Zero · Medium
# 配套笔记  ../LT_3296_二分查找_移山所需的最少秒数.md
# 手算样例 1（参数列表 → 参考结果）  [4,[2,1,1]] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1162
# https://leetcode.cn/problems/minimum-number-of-seconds-to-make-mountain-height-zero/
# 二分查找、最小堆模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3296.Minimum%20Number%20of%20Seconds%20to%20Make%20Mountain%20Height%20Zero/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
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
# 工人 $i$ 降低 $h$ 层耗时 $wt_i· h(h+1)/2$，可并行，求使总降低量达到 $H$ 的最短时间。 $H≤ 10^5$、工人 $10^4$，枚举时间不可行。时间越大完成量越大，可二分。 $check(t)$ 对每个工人解不等式得到其在 $t$ 内最多降低的层数并求和。二分上界取足够大的常数（如 $10^{16}$），`bisect_left` 找最小可行 $t$。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 为工人的数量，而 M 为二分查找的右边界，本题中 M = 10^{16}。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3296.Minimum%20Number%20of%20Seconds%20to%20Make%20Mountain%20Height%20Zero/README.md
class SolutionV1:
    def minNumberOfSeconds(self, mountainHeight: int, workerTimes: list[int]) -> int:
        def check(t: int) -> bool:
            h = 0
            for wt in workerTimes:
                # 样例 1 中的一步  h=0, t=5000000000000000, wt=2 → h=70710677。
                h += int(sqrt(2 * t / wt + 1 / 4) - 1 / 2)
            return h >= mountainHeight

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(10**16), True, key=check)

# 解法 2 · 最小堆模拟
# 循环 $mountainHeight$ 次，每次选一个「工作后总用时」最短的工人，把山的高度降低 $1$。 注意工人们是同时工作的，这个算法不是贪心，是按照事件发生顺序的模拟。
# 时间复杂度：O(mountainHeightlog n)，其中 n 是 workerTimes 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/416/b/README.md
class SolutionV2:
    def minNumberOfSeconds(self, mountainHeight: int, workerTimes: List[int]) -> int:
        h = [(t, t, t) for t in workerTimes]
        heapify(h)

        for _ in range(mountainHeight):
            # 工作后总用时，当前工作（山高度降低 1）用时，workerTimes[i]
            total, cur, base = h[0]
            heapreplace(h, (total + cur + base, cur + base, base))
        return total  # 最后一个出堆的 total 即为答案

Solution = SolutionV1



# 解法 3 · 二分查找, quadratic equation
# 时间 O(nlogr), r = min(workerTimes) * (mountainHeight + 1) * mountainHeight / 2，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-seconds-to-make-mountain-height-zero.cpp
# Time:  O(nlogr), r = min(workerTimes) * (mountainHeight + 1) * mountainHeight / 2
# Space: O(1)

# binary search, quadratic equation
class SolutionV3(object):
    def minNumberOfSeconds(self, mountainHeight, workerTimes):
        """
        :type mountainHeight: int
        :type workerTimes: List[int]
        :rtype: int
        """
        def binary_search(left, right, check):
            while left <= right:
                # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = left + (right-left)//2
                if check(mid):
                    right = mid-1
                else:
                    # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid+1
            return left

        def check(target):
            # t * (1 + 2 + 3 + ... + x) <= target
            # t * (x+1)*x/2 <= target
            # x^2+x-2*target/t <= 0
            # x <= (-1+(1+8*target/t)**0.5)/2
            return sum(int((-1+(1+8*target/t)**0.5)/2) for t in workerTimes) >= mountainHeight
    
        mn = min(workerTimes)
        left, right = mn, mn*(mountainHeight+1)*mountainHeight//2
        return binary_search(left, right, check)


# Time:  O(hlogn)
# Space: O(n)
import heapq


# heap
