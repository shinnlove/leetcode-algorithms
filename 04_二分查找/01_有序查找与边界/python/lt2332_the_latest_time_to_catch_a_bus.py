# LeetCode 2332 · 坐上公交的最晚时间 / The Latest Time to Catch a Bus · Medium
# 配套笔记  ../LT_2332_二分查找_坐上公交的最晚时间.md
# 手算样例 1（参数列表 → 参考结果）  [[10,20],[2,17,18,19],2] → 16
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1411
# https://leetcode.cn/problems/the-latest-time-to-catch-a-bus/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2332.The%20Latest%20Time%20to%20Catch%20a%20Bus/README.md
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

# 解法 1 · 模拟
# 要在不与他人撞车的前提下最晚到达。车辆与乘客均可达 $10^5$，须先排序再线性模拟上车。 按发车时刻依次让已到达乘客上车，记下末班剩余空位。若有空位则从末班时刻往前避开已有乘客；否则从最后上车者的时刻往前找空隙。
# 时间复杂度 O(n log n + m log m)，空间复杂度 O(log n + log m)。其中 n 和 m 分别是公交车和乘客的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2332.The%20Latest%20Time%20to%20Catch%20a%20Bus/README.md
class SolutionV1:
    def latestTimeCatchTheBus(
        self, buses: list[int], passengers: list[int], capacity: int
    ) -> int:
        # 1. 先使 buses 有序，后面的二分才能根据中点判断整侧元素。
        buses.sort()
        passengers.sort()
        j = 0
        for t in buses:
            # 2. 样例 1 中的一步  capacity=2 → c=2。
            c = capacity
            while c and j < len(passengers) and passengers[j] <= t:
                c, j = c - 1, j + 1
        j -= 1
        ans = buses[-1] if c else passengers[j]
        while ~j and passengers[j] == ans:
            ans, j = ans - 1, j - 1
        return ans

Solution = SolutionV1
