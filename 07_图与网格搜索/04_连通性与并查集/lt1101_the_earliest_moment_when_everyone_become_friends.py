# LeetCode 1101 · 彼此熟识的最早时间 / The Earliest Moment When Everyone Become Friends · Medium
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1555
# https://leetcode.cn/problems/the-earliest-moment-when-everyone-become-friends/
# 排序 + 并查集、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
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

# 解法 1 · 排序 + 并查集
# 问题等价于求最早时刻使 $n$ 人落在同一连通块。日志按时间乱序给出，因此须先按时间戳排序再依次处理。 每次结交若两人尚属不同集合，则用并查集合并并把连通块计数减一；查找与合并均可摊到近常数。计数减至 $1$ 时全体已互通，返回该条日志的时间；若扫完仍多于一块则返回 $-1$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为日志的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
class SolutionV1:
    def earliestAcq(self, logs: list[list[int]], n: int) -> int:
        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        p = list(range(n))
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        for t, x, y in sorted(logs):
            if find(x) == find(y):
                continue
            p[find(x)] = find(y)
            n -= 1
            if n == 1:
                return t
        return -1

# 解法 2 · 并查集与排序
# 方法一将路径压缩写在主循环里，未按集合大小合并。方法二抽出带路径压缩与按大小合并的 `UnionFind`，`union` 仅在真正合并时返回真，主过程只维护连通块个数。判定「全体成为朋友」的时机与方法一相同，树高更受控。
# n 个顶点、m 条边，先排序后并查集合并。O(m log(m+1)+mα(n)) 时间，O(m+n) 辅助上界。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
class UnionFindV2:
    __slots__ = ('p', 'size')

    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x: int) -> int:
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class SolutionV2:
    def earliestAcq(self, logs: list[list[int]], n: int) -> int:
        uf = UnionFindV2(n)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        for t, x, y in sorted(logs):
            # 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
            if uf.union(x, y):
                n -= 1
                if n == 1:
                    return t
        return -1

Solution = SolutionV1
