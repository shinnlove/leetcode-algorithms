# LeetCode 1950 · 所有子数组最小值中的最大值 / Maximum of Minimum Values in All Subarrays · Medium
# 配套笔记  ../LT_1950_栈与队列_所有子数组最小值中的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,2,4]] → [4,2,1,0]
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1718
# https://leetcode.cn/problems/maximum-of-minimum-values-in-all-subarrays/
# 单调栈、滑动窗口 (Monotonic Deque)、并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1950.Maximum%20of%20Minimum%20Values%20in%20All%20Subarrays/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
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

# 解法 1 · 单调栈
# 对每个长度 $k$ 求所有窗口最小值的最大值。滑动窗口最值再取 $max$ 为 $O(n)$ 每个 $k$，总 $O(n^2)$。 以 $nums[i]$ 为最小值的最长区间由其左右严格更小的位置决定，该区间长度 $m$ 意味着 $nums[i]$ 可充当所有 $≤ m$ 的答案候选。 单调栈求左右边界，写入 $ans[m-1]$，再从大到小用 $ans[i+1]$ 更新 $ans[i]$，因为更长窗口的最优值也可用于更短窗口。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1950.Maximum%20of%20Minimum%20Values%20in%20All%20Subarrays/README.md
class SolutionV1:
    def findMaximums(self, nums: list[int]) -> list[int]:
        n = len(nums)
        # 1. 样例 1 中的一步  n=4 → left=[-1,-1,-1,-1]。
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, x in enumerate(nums):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and nums[stk[-1]] >= x:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] >= nums[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        ans = [0] * n
        for i in range(n):
            m = right[i] - left[i] - 1
            ans[m - 1] = max(ans[m - 1], nums[i])
        for i in range(n - 2, -1, -1):
            ans[i] = max(ans[i], ans[i + 1])
        return ans

# 解法 2 · 滑动窗口 (Monotonic Deque)
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
class SolutionV2:
    def findMaximums(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n
        for k in range(1, n + 1):
            q = deque()
            for r in range(n):
                while q and nums[q[-1]] >= nums[r]:
                    q.pop()
                q.append(r)
                if q[0] <= r - k:
                    q.popleft()
                if r >= k - 1:
                    res[k - 1] = max(res[k - 1], nums[q[0]])
        return res

# 解法 3 · 并查集
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
class DSUV3:
    def __init__(self, n):
        self.parent = list(range(n))
        self.size = [1] * n

    def find(self, node):
        cur = node
        while cur != self.parent[cur]:
            self.parent[cur] = self.parent[self.parent[cur]]
            cur = self.parent[cur]
        return cur

    def union(self, u, v):
        pu = self.find(u)
        pv = self.find(v)
        if pu == pv:
            return False
        if self.size[pv] > self.size[pu]:
            pu, pv = pv, pu
        self.parent[pv] = pu
        self.size[pu] += self.size[pv]
        return True

    def getSize(self, node):
        return self.size[self.find(node)]


class SolutionV3:
    def findMaximums(self, nums: List[int]) -> List[int]:
        n = len(nums)
        order = sorted(range(n), key=lambda i: -nums[i])
        dsu = DSUV3(n)
        active = [False] * n
        res = [0] * n
        filled = 0
        for i in order:
            active[i] = True
            if i > 0 and active[i - 1]:
                dsu.union(i, i - 1)
            if i < n - 1 and active[i + 1]:
                dsu.union(i, i + 1)
            size = dsu.getSize(i)
            # 边界自测  令 filled 恰好等于 size，不会进入循环体。若改变比较符号，最小反例是什么？
            while filled < size:
                res[filled] = nums[i]
                filled += 1
        return res

Solution = SolutionV1
