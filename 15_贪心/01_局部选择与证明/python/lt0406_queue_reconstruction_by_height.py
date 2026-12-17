# LeetCode 406 · 根据身高重建队列 / Queue Reconstruction by Height · Medium
# 配套笔记  ../LT_0406_贪心_根据身高重建队列.md
# 手算样例 1（参数列表 → 参考结果）  [[[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]] → [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #609
# https://leetcode.cn/problems/queue-reconstruction-by-height/
# 题解实现、二分查找 + 线段树、二分查找 + Binary Indexed Tree (Fenwick Tree)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0406.Queue%20Reconstruction%20by%20Height/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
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

# 解法 1 · 排序后按前方人数插入
# $people[i]=[h,k]$ 表示前面恰有 $k$ 个身高不小于 $h$ 的人。若先排矮的，后插入的高的人会改变已在队列中的人的 $k$。 按身高降序、 $k$ 升序插入：队列里已有的人都更高或等高，把新人插到下标 $k$，恰好满足「前面有 $k$ 个更高或等身高的人」，且不会破坏已放置者的相对计数。 高的人先就位，矮的人插入时对更高者不可见，这是操作顺序成立的原因。
# 排序 O(n log n)，数组内按位置插入累计 O(n²)，存储 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0406.Queue%20Reconstruction%20by%20Height/README.md
class SolutionV1:
    def reconstructQueue(self, people: list[list[int]]) -> list[list[int]]:
        people.sort(key=lambda x: (-x[0], x[1]))
        ans = []
        for p in people:
            # 样例 1 中的一步  p[1]=0, ans=[] → ans=[[7,0]]。
            ans.insert(p[1], p)
        return ans

# 解法 2 · 二分查找 + 线段树
# The ascending-order approach requires finding the `(k + 1)`th empty slot, which takes `O(n)` time per person. We can speed this up using a segment tree that tracks the count of empty slots in ranges. Binary search combined with range queries lets us find the target slot in `O(log n)` time.
# 时间: O(nlog ^ 2 n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
class SegmentTreeV2:
    def __init__(self, N):
        self.n = N
        while (self.n & (self.n - 1)) != 0:
            self.n += 1
        self.build(N)

    def build(self, N):
        self.tree = [0] * (2 * self.n)
        for i in range(N):
            self.tree[self.n + i] = 1
        for i in range(self.n - 1, 0, -1):
            self.tree[i] = self.tree[i << 1] + self.tree[i << 1 | 1]

    def update(self, i, val):
        self.tree[self.n + i] = val
        j = (self.n + i) >> 1
        while j >= 1:
            self.tree[j] = self.tree[j << 1] + self.tree[j << 1 | 1]
            j >>= 1

    def query(self, l, r):
        res = 0
        l += self.n
        r += self.n + 1
        while l < r:
            if l & 1:
                # 1. 本轮对 res 的贡献是 self.tree[l]。手推时保留累加前后的两个值，检查是否多算了一次。
                res += self.tree[l]
                l += 1
            if r & 1:
                r -= 1
                # 2. 本轮对 res 的贡献是 self.tree[r]。手推时保留累加前后的两个值，检查是否多算了一次。
                res += self.tree[r]
            l >>= 1
            r >>= 1
        return res

class SolutionV2:
    def reconstructQueue(self, people: List[List[int]]) -> List[List[int]]:
        n = len(people)
        people.sort(key=lambda x: (x[0], -x[1]))
        res = [[] for _ in range(n)]

        segTree = SegmentTreeV2(n)
        for p in people:
            l, r = 0, n - 1
            idx = 0
            while l <= r:
                mid = (l + r) >> 1
                cnt = segTree.query(0, mid)
                if cnt > p[1]:
                    idx = mid
                    r = mid - 1
                else:
                    l = mid + 1

            res[idx] = p
            segTree.update(idx, 0)

        return res

# 解法 3 · 二分查找 + Binary Indexed Tree (Fenwick Tree)
# Similar to the segment tree approach, but using a Binary Indexed Tree (Fenwick Tree) for prefix sum queries. The BIT supports efficient point updates and prefix queries, making it well-suited for tracking empty slot counts. We still use binary search to find the target position.
# 时间: O(nlog ^ 2 n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
class BITV3:
    def __init__(self, N):
        self.n = N + 1
        self.tree = [0] * self.n
        for i in range(self.n - 1):
            self.update(i, 1)

    def update(self, index, val):
        index += 1
        while index < self.n:
            self.tree[index] += val
            index += index & -index

    def prefix_sum(self, index):
        total_sum = 0
        # 边界自测  令 index 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while index > 0:
            total_sum += self.tree[index]
            index -= index & -index
        return total_sum

    def query(self, left, right):
        return self.prefix_sum(right + 1) - self.prefix_sum(left)

class SolutionV3:
    def reconstructQueue(self, people: List[List[int]]) -> List[List[int]]:
        n = len(people)
        people.sort(key=lambda x: (x[0], -x[1]))
        res = [[] for _ in range(n)]

        bit = BITV3(n)
        for p in people:
            l, r = 0, n - 1
            idx = 0
            while l <= r:
                mid = (l + r) >> 1
                cnt = bit.query(0, mid)
                if cnt > p[1]:
                    idx = mid
                    r = mid - 1
                else:
                    l = mid + 1

            res[idx] = p
            bit.update(idx, -1)

        return res

Solution = SolutionV1
