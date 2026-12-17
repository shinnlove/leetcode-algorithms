# LeetCode 2407 · 最长递增子序列 II / Longest Increasing Subsequence II · Hard
# 配套笔记  ../LT_2407_高级查询数据结构_最长递增子序列_II.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,1,4,3,4,5,8,15],3] → 5
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1544
# https://leetcode.cn/problems/longest-increasing-subsequence-ii/
# 线段树、动态规划 (自底向上)、动态规划 + 线段树 (Coordinate Compression)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2407.Longest%20Increasing%20Subsequence%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence-ii.md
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

# 解法 1 · 线段树
# 经典 LIS 为 $O(n^2)$， $n ≤ 10^5$ 无法通过，且本题还要求相邻差不超过 $k$。以值 $v$ 结尾的最长长度等于区间 $[v-k,v-1]$ 上的最大 $f$ 再加一，需要在值域上做区间最值查询与单点更新。 值域为 $[1,10^5]$，用线段树维护 $f[v]$ 的区间最大值：对每个 $v$ 先查询再更新，即可在 $O(n log V)$ 内完成。
# 时间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2407.Longest%20Increasing%20Subsequence%20II/README.md
class NodeV1:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTreeV1:
    def __init__(self, n):
        self.tr = [NodeV1() for _ in range(4 * n)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l = l
        self.tr[u].r = r
        if l == r:
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def modify(self, u, x, v):
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v = v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def pushup(self, u):
        self.tr[u].v = max(self.tr[u << 1].v, self.tr[u << 1 | 1].v)

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v = self.query(u << 1, l, r)
        if r > mid:
            # 1. v 是滚动维护的历史最大值。新候选 self.query(u << 1 | 1, l, r) 不能改进时保留原值。
            v = max(v, self.query(u << 1 | 1, l, r))
        return v


class SolutionV1:
    def lengthOfLIS(self, nums: list[int], k: int) -> int:
        tree = SegmentTreeV1(max(nums))
        ans = 1
        for v in nums:
            t = tree.query(1, v - k, v - 1) + 1
            # 2. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            ans = max(ans, t)
            tree.modify(1, v, t)
        return ans

# 解法 2 · 动态规划 (自底向上)
# This is the optimized version of the brute-force recursion. Instead of recomputing the LIS starting at every index again and again, we build the answer bottom-up. Key idea: - Let `dp[i]` = length of the longest valid increasing subsequence ending at index `i`. - To extend a subsequence ending at `j` to `i`, three things must hold: 1. `j < i` (comes before) 2. `nums[j] < nums[i]` (strictly increasing) 3. `nums[i] - nums[j] <…
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence-ii.md
class SolutionV2:
    def lengthOfLIS(self, nums: List[int], k: int) -> int:
        n, res = len(nums), 0
        dp = [1] * n
        for i in range(n):
            for j in range(i):
                if nums[j] >= nums[i]:
                    continue
                if nums[i] - nums[j] <= k:
                    # 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i] = max(dp[i], 1 + dp[j])
            res = max(res, dp[i])
        return res

# 解法 3 · 动态规划 + 线段树 (Coordinate Compression)
# The `O(n^2)` `dp` checks every previous index `j` for each `i`. We can speed this up by thinking in terms of values, not indices: Let `best[x]` = the best LIS length of a valid subsequence ending with value `x` (or at some value ≤ x). For a number `num`, the previous value we can come from must be in: - `(num - k) ... (num - 1)` (strictly smaller, and difference ≤ k) So we want: - `curr = 1 + max(best[v])` for all `v ∈ [num…
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence-ii.md
class SegmentTreeV3:
    def __init__(self, N):
        self.n = N
        while (self.n & (self.n - 1)) != 0:
            self.n += 1
        self.tree = [0] * (2 * self.n)

    def update(self, i, val):
        if val <= self.tree[self.n + i]:
            return
        self.tree[self.n + i] = val
        j = (self.n + i) >> 1
        while j >= 1:
            self.tree[j] = max(self.tree[j << 1], self.tree[j << 1 | 1])
            j >>= 1

    def query(self, ql, qh):
        l = ql + self.n
        r = qh + self.n + 1
        res = 0
        while l < r:
            if l & 1:
                # 1. res 是滚动维护的历史最大值。新候选 self.tree[l] 不能改进时保留原值。
                res = max(res, self.tree[l])
                l += 1
            if r & 1:
                r -= 1
                # 2. res 是滚动维护的历史最大值。新候选 self.tree[r] 不能改进时保留原值。
                res = max(res, self.tree[r])
            l >>= 1
            r >>= 1
        return res


class SolutionV3:
    def lengthOfLIS(self, nums: List[int], k: int) -> int:
        n = len(nums)
        mp = {}
        tmp = set([0])
        for num in nums:
            if num - k > 0:
                tmp.add(num - k)
            if num - 1 > 0:
                tmp.add(num - 1)
            tmp.add(num)

        index = 0
        for value in sorted(tmp):
            mp[value] = index
            index += 1

        ST = SegmentTreeV3(index)
        res = 0
        for num in nums:
            l = mp.get(num - k, 0)
            r = mp.get(num - 1, 0)
            curr = ST.query(l, r) + 1
            # 3. res 是滚动维护的历史最大值。新候选 curr 不能改进时保留原值。
            res = max(res, curr)
            ST.update(mp[num], curr)

        return res

Solution = SolutionV1
