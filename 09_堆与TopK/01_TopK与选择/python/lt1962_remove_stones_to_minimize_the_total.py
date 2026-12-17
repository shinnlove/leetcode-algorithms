# LeetCode 1962 · 移除石子使总数最小 / Remove Stones to Minimize the Total · Medium
# 配套笔记  ../LT_1962_堆与TopK_移除石子使总数最小.md
# 手算样例 1（参数列表 → 参考结果）  [[5,4,9],2] → 12
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1563
# https://leetcode.cn/problems/remove-stones-to-minimize-the-total/
# 贪心 + 优先队列（大根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md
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

# 解法 1 · 贪心 + 优先队列（大根堆）
# 每次把某一堆减半向下取整，要让剩余总和最小，应总是操作当前最大堆。 $k$ 次选择用大根堆维护。 堆内存堆石数的相反数，每次把堆顶替换为减半后的值。 $k$ 次后求和取负。
# 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 piles 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1962.Remove%20Stones%20to%20Minimize%20the%20Total/README.md
class SolutionV1:
    def minStoneSum(self, piles: list[int], k: int) -> int:
        # 样例 1 中的一步  piles=[5,4,9] → pq=[-5,-4,-9]。
        pq = [-x for x in piles]
        heapify(pq)
        for _ in range(k):
            heapreplace(pq, pq[0] // 2)
        return -sum(pq)

Solution = SolutionV1
