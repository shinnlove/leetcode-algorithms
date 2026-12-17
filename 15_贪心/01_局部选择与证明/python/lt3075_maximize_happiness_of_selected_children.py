# LeetCode 3075 · 幸福值最大化的选择方案 / Maximize Happiness of Selected Children · Medium
# 配套笔记  ../LT_3075_贪心_幸福值最大化的选择方案.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1461
# https://leetcode.cn/problems/maximize-happiness-of-selected-children/
# 贪心 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3075.Maximize%20Happiness%20of%20Selected%20Children/README.md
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

# 解法 1 · 贪心 + 排序
# 每次选一个孩子，其余未选者幸福值减 $1$（不低于 $0$）。 $n ≤ 2 × 10^5$，选 $k$ 个。 后选的人会被前面的选择连减多次，因此应先选当前幸福值更大者，第 $i$ 个被选者实际贡献 $max(h-i,0)$。 降序排序后取前 $k$ 项按上式求和。
# 时间复杂度 O(n log n + k)，空间复杂度 O(log n)。其中 n 是数组 happiness 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3075.Maximize%20Happiness%20of%20Selected%20Children/README.md
class SolutionV1:
    def maximumHappinessSum(self, happiness: list[int], k: int) -> int:
        # 样例 1 中的一步  happiness=[1,2,3] → happiness=[3,2,1]。
        happiness.sort(reverse=True)
        ans = 0
        for i, x in enumerate(happiness[:k]):
            x -= i
            ans += max(x, 0)
        return ans

Solution = SolutionV1
