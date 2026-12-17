# LeetCode 475 · 供暖器 / Heaters · Medium
# 配套笔记  ../LT_0475_二分查找_供暖器.md
# 对每个房屋找最近供暖器。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[2]] → 1
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #457
# https://leetcode.cn/problems/heaters/
# 题解实现、二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0475.Heaters/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/heaters.cpp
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

# 解法 1 · 排序并查找最近供暖器
# 加热器覆盖半径要覆盖所有房子，求最小半径。枚举半径再检查， $n$ 与坐标都大，但可行性关于半径单调。 排序后二分半径 $r$：双指针让每个加热器覆盖 $[h-r,h+r]$，房子落在左侧则失败，落在右侧则换下一个加热器。 房子与加热器都有序，指针只前进，一次检查是线性的。
# 设 h、t 为房屋数和供暖器数，R 为坐标跨度。排序及二分可行性检查的保守上界 O((h+t)(log(h+t)+log(R+1)))，排序工作空间最多 O(h+t)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0475.Heaters/README.md
class SolutionV1:
    def findRadius(self, houses: list[int], heaters: list[int]) -> int:
        # 1. 先使 houses 有序，后面的二分才能根据中点判断整侧元素。
        houses.sort()
        heaters.sort()

        def check(r):
            m, n = len(houses), len(heaters)
            i = j = 0
            while i < m:
                if j >= n:
                    return False
                # 2. 样例 1 中的一步  heaters[0]=2, j=0, r=500000000 → mi=-499999998。
                mi = heaters[j] - r
                mx = heaters[j] + r
                if houses[i] < mi:
                    return False
                if houses[i] > mx:
                    j += 1
                else:
                    i += 1
            return True

        left, right = 0, int(1e9)
        while left < right:
            # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            if check(mid):
                # 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                left = mid + 1
        return left

# 解法 2 · 二分查找、排序
# 时间 O((m + n) * logn), m is the number of the houses, n is the number of the heaters.，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/heaters.cpp
# Time:  O((m + n) * logn), m is the number of the houses, n is the number of the heaters.
# Space: O(1)

import bisect


class SolutionV2(object):
    def findRadius(self, houses, heaters):
        """
        :type houses: List[int]
        :type heaters: List[int]
        :rtype: int
        """
        # 1. 先使 heaters 有序，后面的二分才能根据中点判断整侧元素。
        heaters.sort()
        min_radius = 0
        for house in houses:
        	# 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        	equal_or_larger = bisect.bisect_left(heaters, house)
        	curr_radius = float("inf")
        	if equal_or_larger != len(heaters):
        	    curr_radius = heaters[equal_or_larger] - house
        	if equal_or_larger != 0:
        	    smaller = equal_or_larger-1
                # 2. curr_radius 是滚动维护的历史最小值。新候选 house - heaters[smaller] 不能改进时保留原值。
        	    curr_radius = min(curr_radius, house - heaters[smaller])
        	min_radius = max(min_radius, curr_radius)
        return min_radius

Solution = SolutionV1



# 解法 3 · 遍历
# 最朴素的思想。 题目给的不是有序的，一定要先排序，排序了之后，对houses进行遍历，找出大于house的最小的heater，然后求出house据左右的heater的最小距离。然后求出整个的最大距离，即为所求。 这个题的思路是从把heater对house进行覆盖的思路转化成house距离左右heater的最小距离。结果是所有最小距离的最大距离。
# n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/475.%20Heaters%20%E4%BE%9B%E6%9A%96%E5%99%A8.md
class SolutionV3(object):
    def findRadius(self, houses, heaters):
        """
        :type houses: List[int]
        :type heaters: List[int]
        :rtype: int
        """
        # 1. 先使 houses 有序，后面的二分才能根据中点判断整侧元素。
        houses.sort()
        heaters.sort()
        ans = 0
        pos = 0
        heaters = [float('-inf')] + heaters + [float('inf')]
        for house in houses:
            while house >= heaters[pos]:
                pos += 1
            r = min(house - heaters[pos - 1], heaters[pos] - house)
            # 2. ans 是滚动维护的历史最大值。新候选 r 不能改进时保留原值。
            ans = max(ans, r)
        return ans
