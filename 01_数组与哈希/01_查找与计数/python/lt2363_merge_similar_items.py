# LeetCode 2363 · 合并相似的物品 / Merge Similar Items · Easy
# 配套笔记  ../LT_2363_数组与哈希_合并相似的物品.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],[4,5],[3,8]],[[3,1],[1,5]]] → [[1,6],[3,9],[4,5]]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1992
# https://leetcode.cn/problems/merge-similar-items/
# 哈希表或数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2363.Merge%20Similar%20Items/README.md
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

# 解法 1 · 哈希表或数组
# 两份清单按价值合并重量。价值范围与长度均不超过 $1000$，哈希累计后排序即可。 遍历两份 $(value,weight)$ 累加到计数器，再按价值升序输出键值对。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是 items1 和 items2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2363.Merge%20Similar%20Items/README.md
class SolutionV1:
    def mergeSimilarItems(
        self, items1: list[list[int]], items2: list[list[int]]
    ) -> list[list[int]]:
        cnt = Counter()
        for v, w in chain(items1, items2):
            # 样例 1 中的一步  v=1, w=1 → cnt[1]=1。
            cnt[v] += w
        return [[v, w] for v, w in sorted(cnt.items())]

Solution = SolutionV1
