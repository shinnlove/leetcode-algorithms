# LeetCode 3635 · 最早完成陆地和水上游乐设施的时间 II / Earliest Finish Time for Land and Water Rides II · Medium
# 配套笔记  ../LT_3635_二分查找_最早完成陆地和水上游乐设施的时间_II.md
# 手算样例 1（参数列表 → 参考结果）  [[2,8],[4,1],[6],[3]] → 9
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1005
# https://leetcode.cn/problems/earliest-finish-time-for-land-and-water-rides-ii/
# 枚举 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3635.Earliest%20Finish%20Time%20for%20Land%20and%20Water%20Rides%20II/README.md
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

# 解法 1 · 枚举 + 贪心
# 约束与上一题相同，规模更大，但最优结构不变：先玩的类别只需结束最早的一项，第二类再线性枚举。 对两种顺序分别计算 $minEnd$ 以及随后的 $min(max(s,minEnd)+d)$，取较小者。 无需对设施两两配对，时间仍与两类数量之和成正比。 我们可以考虑两种游乐设施的顺序，先玩陆地游乐设施再玩水上游乐设施，或者先玩水上游乐设施再玩陆地游乐设施。 对于每种顺序，我们先计算出第一种游乐设施的最早结束时间 $minEnd$，然后枚举第二种游乐设施，计算出第二种游乐设施的最早结束时间 $max(minEnd, startTime) + duration$，其中 $startTime$ 是第二种游乐设施的开始时间。我们取所有可能的最早结束时间的最小值作为答案。 最后，我们返回两种顺序的答案中的最小值。
# 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别是陆地游乐设施和水上游乐设施的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3635.Earliest%20Finish%20Time%20for%20Land%20and%20Water%20Rides%20II/README.md
class SolutionV1:
    def earliestFinishTime(
        self,
        landStartTime: list[int],
        landDuration: list[int],
        waterStartTime: list[int],
        waterDuration: list[int],
    ) -> int:
        def calc(a1, t1, a2, t2):
            min_end = min(a + t for a, t in zip(a1, t1))
            return min(max(a, min_end) + t for a, t in zip(a2, t2))

        # 样例 1 中的一步  landStartTime=[2,8], landDuration=[4,1] → x=9。
        x = calc(landStartTime, landDuration, waterStartTime, waterDuration)
        y = calc(waterStartTime, waterDuration, landStartTime, landDuration)
        return min(x, y)

Solution = SolutionV1
