# LeetCode 1526 · 形成目标数组的子数组最少增加次数 / Minimum Number of Increments on Subarrays to Form a Target Array · Hard
# 配套笔记  ../LT_1526_动态规划_形成目标数组的子数组最少增加次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,1]] → 3
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1010
# https://leetcode.cn/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/
# 动态规划、线段树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1526.Minimum%20Number%20of%20Increments%20on%20Subarrays%20to%20Form%20a%20Target%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-increments-on-subarrays-to-form-a-target-array.md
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

# 解法 1 · 动态规划
# 每次可将一段连续下标同时加一，要把全零数组变成 $target$。 $n$ 与 $target[i]$ 均可达 $10^5$，不能按高度一层层模拟。 一次覆盖 $[i,j]$ 的操作，对前缀 $target[0..i]$ 而言，等价于在更短前缀的最优方案上，仅当 $target[i]$ 高于左侧时才多出高度差这么多次。因此 $f[i]=f[i-1]+max(0,target[i]-target[i-1])$，而 $f[0]=target[0]$。递推只用到前一项，压缩成一次相邻差扫描即可。 我们定义 $f[i]$ 表示得到 $target[0,..i]$ 的最少操作次数，初始时 $f[0] = target[0]$。 对于 $target[i]$，如果 $target[i] ≤ target[i-1]$，则 $f[i] = f[i-1]$；否则 $f[i] = f[i-1] + target[i] - target[i-1]$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 target 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1526.Minimum%20Number%20of%20Increments%20on%20Subarrays%20to%20Form%20a%20Target%20Array/README.md
class SolutionV1:
    def minNumberOperations(self, target: list[int]) -> int:
        return target[0] + sum(max(0, b - a) for a, b in pairwise(target))

# 解法 2 · 线段树
# The simulation approach is slow because finding the minimum in each range takes O(n) time. A segment tree allows O(log `n`) range minimum queries, speeding up the overall algorithm. The logic remains the same: divide at the minimum, but now we query the segment tree instead of scanning linearly. This reduces the total time from O(n^2) to O(n log `n`).
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-increments-on-subarrays-to-form-a-target-array.md
INFV2 = float('inf')

class SegmentTreeV2:
    def __init__(self, A):
        self.A = A[:]
        self.n = len(A)
        while (self.n & (self.n - 1)) != 0:
            self.A.append(INFV2)
            self.n += 1

        self.tree = [0] * (2 * self.n)
        self.build()

    def build(self):
        for i in range(self.n):
            self.tree[self.n + i] = i
        for j in range(self.n - 1, 0, -1):
            a = self.tree[j << 1]
            b = self.tree[(j << 1) | 1]
            self.tree[j] = a if self.A[a] <= self.A[b] else b

    def update(self, i, val):
        self.A[i] = val
        j = (self.n + i) >> 1
        while j >= 1:
            a = self.tree[j << 1]
            b = self.tree[(j << 1) | 1]
            self.tree[j] = a if self.A[a] <= self.A[b] else b
            j >>= 1

    def query(self, ql, qh):
        return self._query(1, 0, self.n - 1, ql, qh)

    def _query(self, node, l, h, ql, qh):
        if ql > h or qh < l:
            return -1
        if l >= ql and h <= qh:
            return self.tree[node]
        mid = (l + h) >> 1
        a = self._query(node << 1, l, mid, ql, qh)
        b = self._query((node << 1) | 1, mid + 1, h, ql, qh)

        if a == -1: return b
        if b == -1: return a
        return a if self.A[a] <= self.A[b] else b

class SolutionV2:
    def minNumberOperations(self, target: List[int]) -> int:
        seg = SegmentTreeV2(target)
        stack = [(0, len(target) - 1, 0)]
        res = 0

        while stack:
            l, r, h = stack.pop()
            if l > r:
                continue
            minIdx = seg.query(l, r)
            # 本轮对 res 的贡献是 target[minIdx] - h。手推时保留累加前后的两个值，检查是否多算了一次。
            res += target[minIdx] - h
            stack.append((l, minIdx - 1, target[minIdx]))
            stack.append((minIdx + 1, r, target[minIdx]))

        return res

Solution = SolutionV1



# 解法 3 · 模拟
# Think of building the target array as painting horizontal layers. Each operation increments a contiguous subarray by `1`, which is like painting one layer. We can recursively find the minimum element in a range, paint up to that height, then solve the left and right portions independently. The minimum element acts as a "floor" that separates the problem into independent subproblems. We paint `min_value - current_height` lay…
# 时间: O(n ^ 2) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-increments-on-subarrays-to-form-a-target-array.md
class SolutionV3:
    def minNumberOperations(self, target: List[int]) -> int:
        def rec(l, r, h):
            # 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
            if l > r:
                return 0

            minIdx = l
            for i in range(l + 1, r + 1):
                if target[i] < target[minIdx]:
                    minIdx = i

            res = target[minIdx] - h
            return res + rec(l, minIdx - 1, target[minIdx]) + rec(minIdx + 1, r, target[minIdx])

        return rec(0, len(target) - 1, 0)
