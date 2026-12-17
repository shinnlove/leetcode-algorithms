# LeetCode 976 · 三角形的最大周长 / Largest Perimeter Triangle · Easy
# 配套笔记  ../LT_0976_贪心_三角形的最大周长.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,2]] → 5
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #745
# https://leetcode.cn/problems/largest-perimeter-triangle/
# 排序 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0976.Largest%20Perimeter%20Triangle/README.md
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

# 解法 1 · 排序 + 贪心
# 三边 $a≤ b≤ c$ 能围成三角形当且仅当 $a+b>c$，周长尽量大。枚举所有三元组为立方级。排序后从大到小枚举 $c$，取紧邻的两条边；一旦满足不等式即为最大周长，否则该 $c$ 不可能。 我们不妨假设三角形的三条边长分别为 $a ≤ b ≤ c$，则三角形的面积不为零等价于 $a + b \gt c$。 我们可以枚举最大的边长 $c$，然后从剩下的边长中选取两个最大的边长 $a$ 和 $b$，如果 $a + b \gt c$，则可以构成一个面积不为零的三角形，且该三角形的周长最大；否则继续枚举下一个最大的边长 $c$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0976.Largest%20Perimeter%20Triangle/README.md
class SolutionV1:
    def largestPerimeter(self, nums: list[int]) -> int:
        # 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        nums.sort()
        for i in range(len(nums) - 1, 1, -1):
            if (c := nums[i - 1] + nums[i - 2]) > nums[i]:
                return c + nums[i]
        return 0

Solution = SolutionV1
