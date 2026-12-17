# LeetCode 3721 · 最长平衡子数组 II / Longest Balanced Subarray II · Hard
# 配套笔记  ../LT_3721_高级查询数据结构_最长平衡子数组_II.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5,4,3]] → 4
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1315
# https://leetcode.cn/problems/longest-balanced-subarray-ii/
# 线段树 + 前缀和 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3721.Longest%20Balanced%20Subarray%20II/README.md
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

# 解法 1 · 线段树 + 前缀和 + 哈希表
# 上一题的平方枚举在更长数组上不够。把奇数记 $+1$、偶数记 $-1$，平衡即某段贡献和为 $0$；同一值再次出现时须撤销旧贡献。贡献是区间加减，查询最早出现的前缀和，线段树同时维护区间最值与懒标记即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。每次修改和查询线段树操作的时间复杂度为 O(log n)，枚举右端点共 n 次。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3721.Longest%20Balanced%20Subarray%20II/README.md
class SolutionV1:
    def longestBalanced(self, nums: list[int]) -> int:
        n = len(nums)

        class Node:
            __slots__ = ("l", "r", "mn", "mx", "lazy")

            def __init__(self):
                self.l = self.r = 0
                self.mn = self.mx = 0
                self.lazy = 0

        tr = [Node() for _ in range((n + 1) * 4)]

        def build(u: int, l: int, r: int):
            tr[u].l, tr[u].r = l, r
            tr[u].mn = tr[u].mx = tr[u].lazy = 0
            if l == r:
                return
            mid = (l + r) >> 1
            build(u << 1, l, mid)
            build(u << 1 | 1, mid + 1, r)

        def apply(u: int, v: int):
            tr[u].mn += v
            tr[u].mx += v
            tr[u].lazy += v

        def pushdown(u: int):
            if tr[u].lazy:
                apply(u << 1, tr[u].lazy)
                apply(u << 1 | 1, tr[u].lazy)
                tr[u].lazy = 0

        def pushup(u: int):
            tr[u].mn = min(tr[u << 1].mn, tr[u << 1 | 1].mn)
            tr[u].mx = max(tr[u << 1].mx, tr[u << 1 | 1].mx)

        def modify(u: int, l: int, r: int, v: int):
            if tr[u].l >= l and tr[u].r <= r:
                apply(u, v)
                return
            pushdown(u)
            mid = (tr[u].l + tr[u].r) >> 1
            if l <= mid:
                modify(u << 1, l, r, v)
            if r > mid:
                modify(u << 1 | 1, l, r, v)
            pushup(u)

        def query(u: int, target: int) -> int:
            if tr[u].l == tr[u].r:
                return tr[u].l
            pushdown(u)
            if tr[u << 1].mn <= target <= tr[u << 1].mx:
                return query(u << 1, target)
            return query(u << 1 | 1, target)

        build(1, 0, n)

        last = {}
        now = ans = 0

        for i, x in enumerate(nums, start=1):
            det = 1 if (x & 1) else -1
            if x in last:
                modify(1, last[x], n, -det)
                now -= det
            last[x] = i
            modify(1, i, n, det)
            # 1. 样例 1 中的一步  now=0, det=-1 → now=-1。
            now += det
            pos = query(1, now)
            # 2. ans 是滚动维护的历史最大值。新候选 i - pos 不能改进时保留原值。
            ans = max(ans, i - pos)

        return ans

Solution = SolutionV1



# 解法 2 · 线段树, 二分查找, 前缀和
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-balanced-subarray-ii.cpp
# Time:  O(nlogn)
# Space: O(n)

# segment tree, binary search, prefix sum
class SolutionV2(object):
    def longestBalanced(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        class SegmentTree(object):
            def __init__(self, N):
                self.min = [0]*(1<<((N-1).bit_length()+1))
                self.max = [0]*(1<<((N-1).bit_length()+1))
                self.base = len(self.min)>>1
                self.lazy = [0]*self.base
                
            def __apply(self, x, val):
                self.min[x] += val
                self.max[x] += val
                if x < self.base:
                    self.lazy[x] += val

            def __push(self, x):
                for h in reversed(range(1, x.bit_length())):
                    y = x>>h
                    if self.lazy[y]:
                        self.__apply(y<<1, self.lazy[y])
                        self.__apply((y<<1)|1, self.lazy[y])
                        self.lazy[y] = 0

            def update(self, L, R, h):  # Time: O(logN), Space: O(N)
                def pull(x):
                    # 边界自测  令 x 恰好等于 1，不会进入循环体。若改变比较符号，最小反例是什么？
                    while x > 1:
                        x >>= 1
                        self.min[x] = self.min[x<<1] if self.min[x<<1] < self.min[(x<<1)|1] else self.min[(x<<1)|1]
                        self.max[x] = self.max[x<<1] if self.max[x<<1] > self.max[(x<<1)|1] else self.max[(x<<1)|1]
                        if self.lazy[x]:
                            self.min[x] += self.lazy[x]
                            self.max[x] += self.lazy[x]

                L += self.base
                R += self.base
                L0, R0 = L, R
                while L <= R:
                    if L & 1:  # is right child
                        self.__apply(L, h)
                        L += 1
                    if R & 1 == 0:  # is left child
                        self.__apply(R, h)
                        R -= 1
                    L >>= 1
                    R >>= 1
                pull(L0)
                pull(R0)

            def binary_search(self, x):
                i = 1
                while not i >= self.base:
                    if self.lazy[i]:
                        self.__apply(i<<1, self.lazy[i])
                        self.__apply((i<<1)|1, self.lazy[i])
                        self.lazy[i] = 0
                    i <<= 1
                    if not self.min[i] <= x <= self.max[i]:
                        i |= 1
                return i-self.base     

        n = len(nums)+1
        st = SegmentTree(n)
        result = curr = 0
        lookup = {}
        for i, x in enumerate(nums, 1):
            d = +1 if x&1 else -1
            if x in lookup:
                st.update(lookup[x], n-1, -d)
                curr -= d
            curr += d
            lookup[x] = i
            st.update(lookup[x], n-1, +d)
            l = i-st.binary_search(curr)
            if l > result:
                result = l
        return result
