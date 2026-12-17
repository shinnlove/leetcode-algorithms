# LeetCode 3488 · 距离最小相等元素查询 / Closest Equal Element Queries · Medium
# 配套笔记  ../LT_3488_二分查找_距离最小相等元素查询.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,1,4,1,3,2],[0,3,5]] → [2,-1,3]
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1381
# https://leetcode.cn/problems/closest-equal-element-queries/
# 环形数组 + 哈希表、逐项迭代、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3488.Closest%20Equal%20Element%20Queries/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3488.%20Closest%20Equal%20Element%20Queries
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/441/b/README.md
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

# 解法 1 · 环形数组 + 哈希表
# 环形数组上查询每个下标到最近相同值的距离。 $n,q≤ 10^5$，不能对每个询问扫描。 把数组复制一份接到后面，环就变成直线上的相邻两次出现。 正反各扫一遍，用哈希表记左右最近同值，写入 $d$。原下标取 $d[i]$ 与 $d[i+n]$ 的较小者；距离 $≥ n$ 表示只有自己，答案为 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3488.Closest%20Equal%20Element%20Queries/README.md
class SolutionV1:
    def solveQueries(self, nums: list[int], queries: list[int]) -> list[int]:
        n = len(nums)
        m = n << 1
        d = [m] * m
        left = {}
        for i in range(m):
            x = nums[i % n]
            if x in left:
                d[i] = min(d[i], i - left[x])
            # 样例 1 中的一步  x=2, i=6 → left[2]=6。
            left[x] = i
        right = {}
        for i in range(m - 1, -1, -1):
            x = nums[i % n]
            if x in right:
                d[i] = min(d[i], right[x] - i)
            right[x] = i
        for i in range(n):
            d[i] = min(d[i], d[i + n])
        return [-1 if d[i] >= n else d[i] for i in queries]

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3488.%20Closest%20Equal%20Element%20Queries
class SolutionV2:
  def solveQueries(self, nums: list[int], queries: list[int]) -> list[int]:
    n = len(nums)
    # minDist[i] := the minimum distance between nums[i], and any other index j
    # in the circular array, where nums[j] == nums[i]
    minDist = [n] * n
    lastSeen = {}

    for i in range(n * 2):
      index = i % n
      num = nums[index]
      if num in lastSeen:
        prevIndex = lastSeen[num] % n
        d = i - prevIndex
        minDist[index] = min(minDist[index], d)
        minDist[prevIndex] = min(minDist[prevIndex], d)
      lastSeen[num] = i

    return [-1 if minDist[query] == n
            else minDist[query]
            for query in queries]

# 解法 3 · 二分查找
# 看示例 1，所有 $1$ 的下标列表是 $p=[0,2,4]$。 我们在 $p$ 中二分查找下标 $i$，设二分返回值为 $j$，那么： - $p[j-1]$ 就是在 $i$ 左边的最近位置。 - $p[j+1]$ 就是在 $i$ 右边的最近位置。 两个距离取最小值，答案为 $$ min(i-p[j-1], p[j+1]-i) $$ 如果 $j-1$ 或者 $j+1$ 下标越界怎么办？需要写一堆 $if-else$ 吗？ 在示例 1 中，由于 $nums$ 是循环数组： - 在下标列表前面添加 $4-n=-3$，相当于认为在 $-3$ 下标处也有一个 $1$。 - 在下标列表末尾添加 $0+n=7$，相当于认为在 $7$ 下标处也有一个 $1$。 修改后的下标列表为 $p=[-3,0,2,4,7]$。 特别地，如果 $nums[i]$ 在 $nums$ 中只出现了一次，那么答案为 $-1$。
# 时间复杂度：O(n + qlog n)，其中 n 是 nums 的长度，q 是 queries 的长度。每次二分需要 O(log n) 的时间。 空间复杂度：O(n)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/441/b/README.md
class SolutionV3:
    def solveQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        indices = defaultdict(list)
        for i, x in enumerate(nums):
            indices[x].append(i)

        n = len(nums)
        for p in indices.values():
            # 前后各加一个哨兵
            i0 = p[0]
            p.insert(0, p[-1] - n)
            p.append(i0 + n)

        for qi, i in enumerate(queries):
            p = indices[nums[i]]
            if len(p) == 3:
                queries[qi] = -1
            else:
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                j = bisect_left(p, i)
                queries[qi] = min(i - p[j - 1], p[j + 1] - i)
        return queries

Solution = SolutionV1
