# LeetCode 2558 · 从数量最多的堆取走礼物 / Take Gifts From the Richest Pile · Easy
# 配套笔记  ../LT_2558_堆与TopK_从数量最多的堆取走礼物.md
# 手算样例 1（参数列表 → 参考结果）  [[25,64,9,4,100],4] → 29
# 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
# 09_堆与TopK / 05_优先队列模拟 · 全局 #1012
# https://leetcode.cn/problems/take-gifts-from-the-richest-pile/
# 优先队列（大根堆）、模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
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

# 解法 1 · 优先队列（大根堆）
# 每次把当前最多的一堆礼物改成 $⌊\sqrt{\,·\,}⌋$，共 $k$ 次，求剩余总和。每次扫描找最大堆， $k,n≤ 10^3$ 尚可，但堆能直接给出当前最大。 大根堆弹出堆顶、压回其平方根（向下取整），重复 $k$ 次后再求和。Python 用相反数模拟。 我们将数组 $gifts$ 转存到大根堆中，然后循环 $k$ 次，每次取出堆顶元素，将堆顶元素开根号的结果再放入堆中。 最后累加堆中所有元素之和作为答案。
# 时间复杂度 O(n + k log n)，空间复杂度 O(n)。其中 n 是数组 gifts 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2558.Take%20Gifts%20From%20the%20Richest%20Pile/README.md
class SolutionV1:
    def pickGifts(self, gifts: list[int], k: int) -> int:
        # 样例 1 中的一步  gifts=[25,64,9,4,100] → h=[-25,-64,-9,-4,-100]。
        h = [-v for v in gifts]
        heapify(h)
        for _ in range(k):
            heapreplace(h, -int(sqrt(-h[0])))
        return -sum(h)

# 解法 2 · 模拟
# The most straightforward approach simulates the process exactly as described. Each second, we find the pile with the most gifts, take gifts from it, and leave behind the floor of its square root. After `k` seconds, we sum up all remaining gifts. Finding the maximum each time requires scanning all piles.
# 时间: O(n * k) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/take-gifts-from-the-richest-pile.md
class SolutionV2:
    def pickGifts(self, gifts: List[int], k: int) -> int:
        for _ in range(k):
            maxIdx = 0
            for i in range(1, len(gifts)):
                if gifts[i] > gifts[maxIdx]:
                    maxIdx = i
            gifts[maxIdx] = int(sqrt(gifts[maxIdx]))
        return sum(gifts)

Solution = SolutionV1
