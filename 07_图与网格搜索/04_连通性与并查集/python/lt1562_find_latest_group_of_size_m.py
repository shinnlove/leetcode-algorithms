# LeetCode 1562 · 查找大小为 M 的最新分组 / Find Latest Group of Size M · Medium
# 配套笔记  ../LT_1562_图与网格搜索_查找大小为_M_的最新分组.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,1,2,4],1] → 4
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1792
# https://leetcode.cn/problems/find-latest-group-of-size-m/
# 并查集、动态维护区间端点的长度
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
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

# 解法 1 · 并查集
# 按 $arr$ 的顺序把 $0$ 变成 $1$，求最后一次出现长度为 $m$ 的连续 $1$ 段的时刻。 $n≤ 10^5$，每步重建全串不可行。 $m=n$ 时整段一次填满，答案为 $n$。 并查集维护当前 $1$ 连通块的大小。新点与左或右已填邻居合并前，若邻居块长度恰为 $m$，则该时刻仍有一段长度为 $m$（即将被合并破坏），记下步骤。合并后更新块大小。
# 时间复杂度 O(n log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
class SolutionV1:
    def findLatestStep(self, arr: list[int], m: int) -> int:
        def find(x):
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        def union(a, b):
            pa, pb = find(a), find(b)
            if pa == pb:
                return
            p[pa] = pb
            size[pb] += size[pa]

        n = len(arr)
        if m == n:
            return n
        # 2. 样例 1 中的一步  n=5 → vis=[False,False,False,False,False]。
        vis = [False] * n
        p = list(range(n))
        size = [1] * n
        ans = -1
        for i, v in enumerate(arr):
            v -= 1
            if v and vis[v - 1]:
                if size[find(v - 1)] == m:
                    ans = i
                union(v, v - 1)
            if v < n - 1 and vis[v + 1]:
                if size[find(v + 1)] == m:
                    ans = i
                union(v, v + 1)
            # 3. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
            vis[v] = True
        return ans

# 解法 2 · 动态维护区间端点的长度
# 并查集查找带来额外对数因子，而合并只发生在区间端点。在每个 $1$ 段的左右端记下长度，新点根据左右邻居的端点长度拼出新段，并写回新端点。判断与更新都是 $O(1)$，总时间线性。
# 时间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
class SolutionV2:
    def findLatestStep(self, arr: list[int], m: int) -> int:
        n = len(arr)
        if m == n:
            return n
        cnt = [0] * (n + 2)
        ans = -1
        for i, v in enumerate(arr):
            v -= 1
            l, r = cnt[v - 1], cnt[v + 1]
            if l == m or r == m:
                ans = i
            cnt[v - l] = cnt[v + r] = l + r + 1
        return ans

Solution = SolutionV1
