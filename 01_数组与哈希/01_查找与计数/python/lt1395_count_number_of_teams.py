# LeetCode 1395 · 统计作战单位数 / Count Number of Teams · Medium
# 配套笔记  ../LT_1395_数组与哈希_统计作战单位数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5,3,4,1]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1154
# https://leetcode.cn/problems/count-number-of-teams/
# 枚举中间元素、树状数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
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

# 解法 1 · 枚举中间元素
# 统计严格递增或递减的三元组。 $n ≤ 1000$，枚举三个下标为立方级。固定中间士兵 $b$，左边更小个数 $l$ 与右边更大个数 $r$ 的乘积是递增队伍，左边更大与右边更小的乘积是递减队伍。对每个中间位置各扫两侧即可。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为数组 rating 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
class SolutionV1:
    def numTeams(self, rating: list[int]) -> int:
        ans, n = 0, len(rating)
        for i, b in enumerate(rating):
            l = sum(a < b for a in rating[:i])
            r = sum(c > b for c in rating[i + 1 :])
            # 样例 1 中的一步  ans=0, l=0, r=3 → ans=0。
            ans += l * r
            ans += (i - l) * (n - i - 1 - r)
        return ans

# 解法 2 · 树状数组
# 方法一对每个中点扫描两侧，总时间 $O(n^2)$。值域离散化后，树状数组可以 $O(log n)$ 查询左侧更小、右侧更大的个数：先把全体插入右侧树，扫到 $i$ 时移到左侧树，再查前缀。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 rating 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
class BinaryIndexedTreeV2:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] += v
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            # 1. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= x & -x
        return s


class SolutionV2:
    def numTeams(self, rating: list[int]) -> int:
        nums = sorted(set(rating))
        m = len(nums)
        tree1 = BinaryIndexedTreeV2(m)
        tree2 = BinaryIndexedTreeV2(m)
        for v in rating:
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            x = bisect_left(nums, v) + 1
            tree2.update(x, 1)
        n = len(rating)
        ans = 0
        for i, v in enumerate(rating):
            # 2. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            x = bisect_left(nums, v) + 1
            tree1.update(x, 1)
            tree2.update(x, -1)
            l = tree1.query(x - 1)
            r = n - i - 1 - tree2.query(x)
            ans += l * r
            ans += (i - l) * (n - i - 1 - r)
        return ans

Solution = SolutionV1
