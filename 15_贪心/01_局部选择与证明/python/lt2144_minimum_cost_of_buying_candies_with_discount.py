# LeetCode 2144 · 打折购买糖果的最小开销 / Minimum Cost of Buying Candies With Discount · Easy
# 配套笔记  ../LT_2144_贪心_打折购买糖果的最小开销.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 5
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1246
# https://leetcode.cn/problems/minimum-cost-of-buying-candies-with-discount/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2144.Minimum%20Cost%20of%20Buying%20Candies%20With%20Discount/README.md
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
# 每买两颗可免费获得一颗不超过二者较便宜者的糖。为让免费糖尽可能贵，应优先把贵的糖放进付费位置。枚举分组是多余的。 按价格降序排列后，每三颗中的第三颗免费，总开销为全部价格减去这些位置。 排序后用切片 $cost[2::3]$ 求和并从总和中减去。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是糖果数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2144.Minimum%20Cost%20of%20Buying%20Candies%20With%20Discount/README.md
class SolutionV1:
    def minimumCost(self, cost: list[int]) -> int:
        # 样例 1 中的一步  cost=[1,2,3] → cost=[3,2,1]。
        cost.sort(reverse=True)
        return sum(cost) - sum(cost[2::3])

Solution = SolutionV1
