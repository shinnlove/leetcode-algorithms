# LeetCode 2943 · 最大化网格图中正方形空洞的面积 / Maximize Area of Square Hole in Grid · Medium
# 配套笔记  ../LT_2943_排序与分治_最大化网格图中正方形空洞的面积.md
# 手算样例 1（参数列表 → 参考结果）  [2,1,[2,3],[2]] → 4
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1058
# https://leetcode.cn/problems/maximize-area-of-square-hole-in-grid/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2943.Maximize%20Area%20of%20Square%20Hole%20in%20Grid/README.md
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

# 解法 1 · 排序
# 正方形空洞的边长受「连续可拆横栏」与「连续可拆纵栏」共同限制，边长为两者最长连续段长度加一后的较小值。 $n,m$ 本身可达 $10^9$，不能按网格模拟；可拆栏数 $≤ 100$。 对 $hBars$、 $vBars$ 分别排序，扫描相邻差为 $1$ 的最长段，再加 $1$ 得到可形成的空隙格数。取二者最小后平方。 题目实际上要我们找出数组中最长的连续递增子序列的长度，然后再加上 $1$。 我们定义一个函数 $f(nums)$，表示数组 $nums$ 中最长的连续递增子序列的长度。 对于数组 $nums$，我们先对其进行排序，然后遍历数组，如果当前元素 $nums[i]$ 等于前一个元素 $nums[i - 1]$ 加 $1$，则说明当前元素可以加入到连续递增子序列中，否则，说明当前元素不能加入到连续递增子序列中，我们需要重新开始计算连续递增子序列的长度。最后，我们返回连续递增子序列的长度加 $1$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 hBars 或 vBars 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2943.Maximize%20Area%20of%20Square%20Hole%20in%20Grid/README.md
class SolutionV1:
    def maximizeSquareHoleArea(
        self, n: int, m: int, hBars: list[int], vBars: list[int]
    ) -> int:
        def f(nums: list[int]) -> int:
            # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            nums.sort()
            ans = cnt = 1
            for i in range(1, len(nums)):
                if nums[i] == nums[i - 1] + 1:
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    ans = max(ans, cnt)
                else:
                    cnt = 1
            return ans + 1

        return min(f(hBars), f(vBars)) ** 2

Solution = SolutionV1



# 解法 2 · array, 哈希表
# 时间 O(h + v), h = len(hBars), v = len(vBars)，空间 O(h + v)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-area-of-square-hole-in-grid.cpp
# Time:  O(h + v), h = len(hBars), v = len(vBars)
# Space: O(h + v)

# array, hash table
class SolutionV2(object):
    def maximizeSquareHoleArea(self, n, m, hBars, vBars):
        """
        :type n: int
        :type m: int
        :type hBars: List[int]
        :type vBars: List[int]
        :rtype: int
        """
        def max_gap(arr):
            result = l = 1
            lookup = set(arr)
            while lookup:
                x = next(iter(lookup))
                left = x
                while left-1 in lookup:
                    left -= 1
                right = x
                while right+1 in lookup:
                    right += 1
                for i in range(left, right+1):
                    lookup.remove(i)
                # result 是滚动维护的历史最大值。新候选 (right-left+1)+1 不能改进时保留原值。
                result = max(result, (right-left+1)+1)
            return result

        return min(max_gap(hBars), max_gap(vBars))**2


