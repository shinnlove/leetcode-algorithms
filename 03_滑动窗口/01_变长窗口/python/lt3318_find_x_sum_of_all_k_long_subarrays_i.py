# LeetCode 3318 · 计算子数组的 x-sum I / Find X-Sum of All K-Long Subarrays I · Easy
# 配套笔记  ../LT_3318_滑动窗口_计算子数组的_x-sum_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,4,2,3],6,2] → [6,10,12]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #815
# https://leetcode.cn/problems/find-x-sum-of-all-k-long-subarrays-i/
# 哈希表 + 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3318.Find%20X-Sum%20of%20All%20K-Long%20Subarrays%20I/README.md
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

# 解法 1 · 哈希表 + 有序集合
# $n ≤ 50$，每个窗口重算频率再取前 $x$ 也可；为与更大规模的 II 共用结构，这里用有序集合维护「当前 top-$x$」与其余元素。 窗口滑动时，频率变化会使同一数值在两个集合之间移动。先按旧频率删除、更新计数、再按新频率插入，才能保持集合有序。 变量 $s$ 同步 top-$x$ 的加权和，避免每次从集合重算。当 $|l| \ne x$ 时从另一侧补进或弹出，即可得到该窗口的 $x$-sum。 我们用一个哈希表 $cnt$ 统计窗口中每个元素的出现次数，用一个有序集合 $l$ 存储窗口中出现次数最多的 $x$ 个元素，用另一个有序集合 $r$ 存储剩余的元素。 我们维护一个变量 $s$ 表示 $l$ 中元素的和。初始时，我们将前 $k$ 个元素加入到窗口中，并且更新有序集合 $l$ 和 $r$，并且计算 $s$ 的值。
# 时间复杂度 O(n log k)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3318.Find%20X-Sum%20of%20All%20K-Long%20Subarrays%20I/README.md
class SolutionV1:
    def findXSum(self, nums: list[int], k: int, x: int) -> list[int]:
        def add(v: int):
            if cnt[v] == 0:
                return
            p = (cnt[v], v)
            if l and p > l[0]:
                nonlocal s
                s += p[0] * p[1]
                l.add(p)
            else:
                r.add(p)

        def remove(v: int):
            if cnt[v] == 0:
                return
            p = (cnt[v], v)
            if p in l:
                nonlocal s
                s -= p[0] * p[1]
                l.remove(p)
            else:
                r.remove(p)

        l = SortedList()
        r = SortedList()
        cnt = Counter()
        s = 0
        n = len(nums)
        # 1. 样例 1 中的一步  n=8, k=6 → ans=[0,0,0]。
        ans = [0] * (n - k + 1)
        for i, v in enumerate(nums):
            remove(v)
            # 2. cnt 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[v] += 1
            add(v)
            j = i - k + 1
            if j < 0:
                continue
            while r and len(l) < x:
                p = r.pop()
                l.add(p)
                s += p[0] * p[1]
            while len(l) > x:
                p = l.pop(0)
                s -= p[0] * p[1]
                r.add(p)
            ans[j] = s

            remove(nums[j])
            # 3. cnt 以 nums[j] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[nums[j]] -= 1
            add(nums[j])
        return ans

Solution = SolutionV1
