# LeetCode 975 · 奇偶跳 / Odd Even Jump · Hard
# 配套笔记  ../LT_0975_高级查询数据结构_奇偶跳.md
# 手算样例 1（参数列表 → 参考结果）  [[10,13,12,14,15]] → 2
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1141
# https://leetcode.cn/problems/odd-even-jump/
# 有序集合 + 记忆化搜索、有序集合 + 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 有序集合 + 记忆化搜索
# 奇数跳去右侧不小于当前值的最小者，偶数跳去不大于当前值的最大者，问有多少起点能到终点。从每个位置模拟跳跃会重复经过同一状态。从右往左用有序集合记下已出现的值与下标，即可 $O(log n)$ 求出下一步 $g[i][0/1]$。能否到达只取决于 $(i,\text{奇偶})$，记忆化搜索即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
class SolutionV1:
    def oddEvenJumps(self, arr: list[int]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, k: int) -> bool:
            if i == n - 1:
                return True
            if g[i][k] == -1:
                return False
            return dfs(g[i][k], k ^ 1)

        n = len(arr)
        # 2. 样例 1 中的一步  n=5 → g=[[0,0],[0,0],[0,0],[0,0],[0,0]]。
        g = [[0] * 2 for _ in range(n)]
        sd = SortedDict()
        for i in range(n - 1, -1, -1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = sd.bisect_left(arr[i])
            g[i][1] = sd.values()[j] if j < len(sd) else -1
            # 3. 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
            j = sd.bisect_right(arr[i]) - 1
            g[i][0] = sd.values()[j] if j >= 0 else -1
            sd[arr[i]] = i
        return sum(dfs(i, 1) for i in range(n))

# 解法 2 · 有序集合 + 动态规划
# 奇数跳去右侧不小于当前值的最小者，偶数跳去不大于当前值的最大者，问有多少起点能到终点。 $n$ 可以到 $2 × 10^4$。全部元素相等时，每一步都落到紧邻的下一个下标，调用链长度就是 $n$，会超出默认递归上限。 从右往左扫描时，有序集合里只有更靠右的下标，所以下一步 $g[i][0/1]$ 要么是更大的下标，要么是 $-1$。 能否到达只取决于 $(i,\text{奇偶})$，并且只依赖更靠右的位置。令 $f[i][k]$ 表示从 $i$ 出发、下一次按奇偶 $k$ 跳能否到终点。 $f[n-1]$ 的两格都为真， $i$ 从 $n-2$ 递减到 $0$，有后继就把 $f[i][k]$ 设成后继上相反奇偶的结果。起点统计 $f[i][1]$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
class SolutionV2:
    def oddEvenJumps(self, arr: list[int]) -> int:
        n = len(arr)
        g = [[-1] * 2 for _ in range(n)]
        sd = SortedDict()
        for i in range(n - 1, -1, -1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = sd.bisect_left(arr[i])
            g[i][1] = sd.values()[j] if j < len(sd) else -1
            # 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
            j = sd.bisect_right(arr[i]) - 1
            g[i][0] = sd.values()[j] if j >= 0 else -1
            sd[arr[i]] = i
        f = [[False] * 2 for _ in range(n)]
        f[-1][0] = f[-1][1] = True
        for i in range(n - 2, -1, -1):
            for k in range(2):
                j = g[i][k]
                if j != -1:
                    f[i][k] = f[j][k ^ 1]
        return sum(f[i][1] for i in range(n))

Solution = SolutionV1



# 解法 3 · 排序、栈
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/odd-even-jump.cpp
# Time:  O(nlogn)
# Space: O(n)

class SolutionV3(object):
    def oddEvenJumps(self, A):
        """
        :type A: List[int]
        :rtype: int
        """
        def findNext(idx):
            result = [None]*len(idx)
            stack = []
            for i in idx:
                while stack and stack[-1] < i:
                    result[stack.pop()] = i
                stack.append(i)
            return result
        
        idx = sorted(range(len(A)), key = lambda i: A[i])
        next_higher = findNext(idx)
        idx.sort(key = lambda i: -A[i])
        next_lower = findNext(idx)

        odd, even = [False]*len(A), [False]*len(A)
        odd[-1], even[-1] = True, True
        for i in reversed(range(len(A)-1)):
            if next_higher[i]:
                odd[i] = even[next_higher[i]]
            if next_lower[i]:
                even[i] = odd[next_lower[i]]
        return sum(odd)
