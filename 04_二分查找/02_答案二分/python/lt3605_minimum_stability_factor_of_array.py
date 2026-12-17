# LeetCode 3605 · 数组的最小稳定性因子 / Minimum Stability Factor of Array · Hard
# 配套笔记  ../LT_3605_二分查找_数组的最小稳定性因子.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,10],1] → 1
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1881
# https://leetcode.cn/problems/minimum-stability-factor-of-array/
# 二分答案与区间 GCD
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-stability-factor-of-array.cpp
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

# 解法 1 · 二分答案与区间 GCD
# 对候选长度 L 检查每个 L+1 窗口。GCD 大于 1 的坏窗口必须被修改，从左到右选择其右端点可同时覆盖最多后续窗口。
# 时间 O(nlogn * logr)，空间 O(nlogn)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-stability-factor-of-array.cpp
# Time:  O(nlogn * logr)
# Space: O(nlogn)

# number theory, binary search, rmq, sparse table, greedy
class SolutionV1(object):
    def minStable(self, nums, maxC):
        """
        :type nums: List[int]
        :type maxC: int
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a

        def binary_search_right(left, right, check):
            while left <= right:
                # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = left + (right-left)//2
                if not check(mid):
                    right = mid-1
                else:
                    # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid+1
            return right

        # RMQ - Sparse Table
        # Template: https://github.com/kamyu104/GoogleCodeJam-Farewell-Rounds/blob/main/Round%20D/genetic_sequences2.py3
        # Time:  ctor:  O(NlogN) * O(fn)
        #        query: O(fn)
        # Space: O(NlogN)
        class SparseTable(object):
            def __init__(self, arr, fn):
                self.fn = fn
                self.bit_length = [0]
                n = len(arr)
                k = n.bit_length()-1  # log2_floor(n)
                for i in range(k+1):
                    self.bit_length.extend(i+1 for _ in range(min(1<<i, (n+1)-len(self.bit_length))))
                self.st = [[0]*n for _ in range(k+1)]
                self.st[0] = arr[:]
                for i in range(1, k+1):  # Time: O(NlogN) * O(fn)
                    for j in range((n-(1<<i))+1):
                        self.st[i][j] = fn(self.st[i-1][j], self.st[i-1][j+(1<<(i-1))])
        
            def query(self, L, R):  # Time: O(fn)
                i = self.bit_length[R-L+1]-1  # log2_floor(R-L+1)
                return self.fn(self.st[i][L], self.st[i][R-(1<<i)+1])

        def check(l):
            cnt = 0
            i = 0
            while i+l-1 < len(nums):
                if rmq.query(i, i+l-1) >= 2:
                    # 3. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    i += l
                else:
                    i += 1
            return cnt > maxC

        rmq = SparseTable(nums, gcd)
        return binary_search_right(1, len(nums), check)

Solution = SolutionV1



# 解法 2 · 优化前
# 一个月前，出过类似的题目 3574. 最大子数组 GCD 分数。 看到最小化最大值，想到二分答案。关于二分算法的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 原问题转化成一个判定性问题： - 给定上界 $upper$，能否通过至多 $maxC$ 次修改，让 $nums$ 的稳定性因子（最长稳定子数组的长度）不超过 $upper$？ 如果可以做到，说明答案 $≤ upper$（上界可能更小），否则答案 $> upper$（上界必须增大）。这也是为什么我们可以二分答案。 前置知识：LogTrick 入门教程。 遍历 $nums$，遍历到 $nums[i]$ 时，计算以 $i$ 为右端点的所有子数组的最大公因数（GCD）。对于 GCD $≥ 2$ 的以 $i$ 为右端点的最长子数组，如果其长度 $> upper$，那么必须修改。 修改谁呢？ 如果修改 $i$ 左边的元素，那么 $nums[i]$ 可能与后续元素组成不符合要求的子数组。
# 时间复杂度：O(nlog Ulog M)，其中 n 是 nums 的长度，U=max(nums)，M=n/maxC。每次二分是 O(nlog U)。外层循环每次会增加一个区间，这个区间在整个算法过程中，要么合并到其他区间中（消失啦），要么其 GCD 一共减少 O(log U) 次，所以每个区间的 GCD 的计算过程会贡献 O(log U) 个循环次数，所以每次二分的循环次数是 O(nlog U)。 空间复杂度：O(log U)。intervals 的长度为 O(log U)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/160/d/README.md
class SolutionV2:
    def minStable(self, nums: List[int], maxC: int) -> int:
        def check(upper: int) -> bool:
            intervals = []  # (子数组 GCD，最小左端点)
            c = maxC
            for i, x in enumerate(nums):
                # 计算以 i 为右端点的子数组 GCD
                for p in intervals:
                    p[0] = gcd(p[0], x)
                # nums[i] 单独一个数作为子数组
                intervals.append([x, i])

                # 去重（合并 GCD 相同的区间）
                idx = 1
                for j in range(1, len(intervals)):
                    if intervals[j][0] != intervals[j - 1][0]:
                        intervals[idx] = intervals[j]
                        idx += 1
                del intervals[idx:]

                # intervals 的性质：越靠左，GCD 越小

                # 我们只关心 GCD >= 2 的子数组
                if intervals[0][0] == 1:
                    intervals.pop(0)

                # intervals[0] 的 GCD >= 2 且最长，取其区间左端点作为子数组的最小左端点
                if intervals and i - intervals[0][1] + 1 > upper:
                    if c == 0:
                        return False
                    c -= 1
                    intervals.clear()  # 修改后 GCD 均为 1，直接清空
            return True

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(len(nums) // (maxC + 1)), True, key=check)
