# LeetCode 3730 · 跳跃燃烧的最大卡路里 / Maximum Calories Burnt from Jumps · Medium
# 配套笔记  ../LT_3730_贪心_跳跃燃烧的最大卡路里.md
# 手算样例 1（参数列表 → 参考结果）  [[1,7,9]] → 181
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1724
# https://leetcode.cn/problems/maximum-calories-burnt-from-jumps/
# 贪心 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3730.Maximum%20Calories%20Burnt%20from%20Jumps/README.md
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

# 解法 1 · 贪心 + 排序
# 消耗是相邻高度差的平方，从 $0$ 起跳且不能返回地面。差的平方对两端极值更敏感，排序后在最高与最低之间交替跳跃，可使每一步的落差尽量大。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3730.Maximum%20Calories%20Burnt%20from%20Jumps/README.md
class SolutionV1:
    def maxCaloriesBurnt(self, heights: list[int]) -> int:
        # 1. 先确定 heights 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        heights.sort()
        pre = 0
        l, r = 0, len(heights) - 1
        ans = 0
        while l < r:
            ans += (heights[r] - pre) ** 2
            # 2. 样例 1 中的一步  ans=81, heights[0]=1, l=0 → ans=145。
            ans += (heights[l] - heights[r]) ** 2
            pre = heights[l]
            l, r = l + 1, r - 1
        ans += (heights[r] - pre) ** 2
        return ans

Solution = SolutionV1



# 解法 2 · 排序, 贪心
# 时间 O(nlogn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-calories-burnt-from-jumps.cpp

class SolutionV2(object):
    def maxCaloriesBurnt(self, heights):
        """
        :type heights: List[int]
        :rtype: int
        """
        # 先确定 heights 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        heights.sort()
        d = 0
        left, right = 0, len(heights)-1
        result = (0-heights[right])**2
        while left != right:
            result += (heights[right]-heights[left])**2
            left += d
            d ^= 1
            right -= d
        return result
