# LeetCode 1851 · 包含每个查询的最小区间 / Minimum Interval to Include Each Query · Hard
# 配套笔记  ../LT_1851_高级查询数据结构_包含每个查询的最小区间.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,4],[2,4],[3,6],[4,4]],[2,3,4,5]] → [3,3,1,4]
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1238
# https://leetcode.cn/problems/minimum-interval-to-include-each-query/
# 排序 + 离线查询 + 优先队列（小根堆）、Min 线段树 (Lazy Propagation)、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1851.Minimum%20Interval%20to%20Include%20Each%20Query/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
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

# 解法 1 · 排序 + 离线查询 + 优先队列（小根堆）
# 每个询问求覆盖该点的最短区间长度。区间与询问均达 $10^5$，对每个点扫描全部区间不可行。 询问离线按坐标排序，区间按左端排序。用小根堆保存「已加入且可能覆盖当前询问」的 $(\text{长度},\text{右端})$：左端已越过询问的区间入堆，右端已不够的弹出。堆顶即为当前点的最短覆盖。
# 时间复杂度 O(n log n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 intervals 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1851.Minimum%20Interval%20to%20Include%20Each%20Query/README.md
class SolutionV1:
    def minInterval(self, intervals: list[list[int]], queries: list[int]) -> list[int]:
        n, m = len(intervals), len(queries)
        # 1. 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        intervals.sort()
        queries = sorted((x, i) for i, x in enumerate(queries))
        # 2. 样例 1 中的一步  m=4 → ans=[-1,-1,-1,-1]。
        ans = [-1] * m
        pq = []
        i = 0
        for x, j in queries:
            while i < n and intervals[i][0] <= x:
                a, b = intervals[i]
                heappush(pq, (b - a + 1, b))
                i += 1
            while pq and pq[0][1] < x:
                heappop(pq)
            if pq:
                ans[j] = pq[0][0]
        return ans

# 解法 2 · Min 线段树 (Lazy Propagation)
# For each query `q`, we need the length of the smallest interval `[l, r]` such that `l <= q <= r`. If no interval covers `q`, the answer is `-1`. This solution treats the number line as a set of discrete important points (all interval endpoints and all queries). Then it uses a segment tree that supports: - Range update: “For every point covered by this interval, the best (minimum) interval length might become smaller.” - Poi…
# 时间: O((n + m)log k) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
class SegmentTreeV2:
    def __init__(self, N):
        self.n = N
        self.tree = [float('inf')] * (4 * N)
        self.lazy = [float('inf')] * (4 * N)

    def propagate(self, treeidx, lo, hi):
        if self.lazy[treeidx] != float('inf'):
            self.tree[treeidx] = min(self.tree[treeidx], self.lazy[treeidx])
            if lo != hi:
                self.lazy[2 * treeidx + 1] = min(self.lazy[2 * treeidx + 1], self.lazy[treeidx])
                self.lazy[2 * treeidx + 2] = min(self.lazy[2 * treeidx + 2], self.lazy[treeidx])
            self.lazy[treeidx] = float('inf')

    def update(self, treeidx, lo, hi, left, right, val):
        self.propagate(treeidx, lo, hi)
        if lo > right or hi < left:
            return
        if lo >= left and hi <= right:
            self.lazy[treeidx] = min(self.lazy[treeidx], val)
            self.propagate(treeidx, lo, hi)
            return
        mid = (lo + hi) // 2
        self.update(2 * treeidx + 1, lo, mid, left, right, val)
        self.update(2 * treeidx + 2, mid + 1, hi, left, right, val)
        self.tree[treeidx] = min(self.tree[2 * treeidx + 1], self.tree[2 * treeidx + 2])

    def query(self, treeidx, lo, hi, idx):
        self.propagate(treeidx, lo, hi)
        if lo == hi:
            return self.tree[treeidx]
        mid = (lo + hi) // 2
        # 边界自测  令 idx 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if idx <= mid:
            return self.query(2 * treeidx + 1, lo, mid, idx)
        else:
            return self.query(2 * treeidx + 2, mid + 1, hi, idx)

    def update_range(self, left, right, val):
        self.update(0, 0, self.n - 1, left, right, val)

    def query_point(self, idx):
        return self.query(0, 0, self.n - 1, idx)

class SolutionV2:
    def minInterval(self, intervals: List[List[int]], queries: List[int]) -> List[int]:
        points = []
        for interval in intervals:
            points.append(interval[0])
            points.append(interval[1])
        for q in queries:
            points.append(q)

        # Compress the coordinates
        points = sorted(set(points))
        compress = {points[i]: i for i in range(len(points))}

        # Lazy Segment Tree
        segTree = SegmentTreeV2(len(points))

        for interval in intervals:
            start = compress[interval[0]]
            end = compress[interval[1]]
            length = interval[1] - interval[0] + 1
            segTree.update_range(start, end, length)

        ans = []
        for q in queries:
            idx = compress[q]

            # query for minSize
            res = segTree.query_point(idx)
            ans.append(res if res != float('inf') else -1)
        return ans

# 解法 3 · 枚举所有候选
# For each query value `q`, we want to find the smallest interval length among all intervals `[l, r]` that contain `q` (meaning `l <= q <= r`). If no interval contains `q`, we return `-1`. The brute force idea is very direct: - handle queries one by one - for a query, scan through every interval - whenever an interval covers the query, compute its length `r - l + 1` - keep the minimum length seen
# 时间: O(m * n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
class SolutionV3:
    def minInterval(self, intervals: List[List[int]], queries: List[int]) -> List[int]:
        n = len(intervals)
        res = []
        for q in queries:
            cur = -1
            for l, r in intervals:
                if l <= q <= r:
                    if cur == -1 or (r - l + 1) < cur:
                        cur = r - l + 1
            res.append(cur)
        return res

Solution = SolutionV1
