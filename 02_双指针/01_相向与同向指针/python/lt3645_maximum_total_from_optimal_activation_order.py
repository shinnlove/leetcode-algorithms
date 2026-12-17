# LeetCode 3645 · 最优激活顺序得到的最大总和 / Maximum Total from Optimal Activation Order · Medium
# 配套笔记  ../LT_3645_双指针_最优激活顺序得到的最大总和.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,8],[2,1,3]] → 16
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1215
# https://leetcode.cn/problems/maximum-total-from-optimal-activation-order/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3645.Maximum%20Total%20from%20Optimal%20Activation%20Order/README.md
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

# 解法 1 · 排序与哈希计数
# 激活一个元素会占用一个「额度」 $limit$，且同时处于激活状态的个数不能超过该额度。同类 $limit$ 互相竞争。 按 $limit$ 分组后，一组内至多保留 $limit$ 个最大价值：额度就是组的容量。 各组独立，排序后取后缀 $lim$ 个求和。不同额度之间没有交叉约束。
# 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3645.Maximum%20Total%20from%20Optimal%20Activation%20Order/README.md
class SolutionV1:
    def maxTotal(self, value: list[int], limit: list[int]) -> int:
        g = defaultdict(list)
        for v, lim in zip(value, limit):
            # 1. 样例 1 中的一步  v=3, g={}, lim=2 → g[2]=[3]。
            g[lim].append(v)
        ans = 0
        for lim, vs in g.items():
            # 2. 先把 vs 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
            vs.sort()
            ans += sum(vs[-lim:])
        return ans

Solution = SolutionV1



# 解法 2 · 排序, 贪心
# 与首解相比，省去散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-from-optimal-activation-order.cpp
# Time:  O(nlogn)
# Space: O(n)

# sort, greedy
class SolutionV2(object):
    def maxTotal(self, value, limit):
        """
        :type value: List[int]
        :type limit: List[int]
        :rtype: int
        """
        idxs = list(range(len(value)))
        idxs.sort(key=lambda x: (limit[x], -value[x]))
        result = cnt = prev = 0
        for i in idxs:
            l, v = limit[i], value[i]
            if l != prev:
                cnt = 0
                prev = l
            if cnt < l:
                result += v
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
        return result
