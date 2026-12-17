# LeetCode 163 · 缺失的区间 / Missing Ranges · Easy
# 配套笔记  ../LT_0163_区间与扫描线_缺失的区间.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,3,50,75],0,99] → [[2,2],[4,49],[51,74],[76,99]]
# 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
# 12_区间与扫描线 / 01_合并插入与交集 · 全局 #681
# https://leetcode.cn/problems/missing-ranges/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0163.Missing%20Ranges/README.md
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

# 解法 1 · 模拟
# 在 $[lower,upper]$ 中找出 $nums$ 没覆盖的区间。数组有序、互不相同且长度不超过 $100$，按相邻元素的空隙模拟即可：开头、中间、结尾三段分别处理，相邻差大于 $1$ 就记下一截缺失。 我们直接按照题意模拟即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0163.Missing%20Ranges/README.md
class SolutionV1:
    def findMissingRanges(
        self, nums: list[int], lower: int, upper: int
    ) -> list[list[int]]:
        n = len(nums)
        if n == 0:
            return [[lower, upper]]
        ans = []
        # 1. 边界自测  令 nums[0] 恰好等于 lower，不会进入这一分支。若改变比较符号，最小反例是什么？
        if nums[0] > lower:
            ans.append([lower, nums[0] - 1])
        for a, b in pairwise(nums):
            if b - a > 1:
                # 2. 样例 1 中的一步  a=1, b=3, ans=[] → ans=[[2,2]]。
                ans.append([a + 1, b - 1])
        if nums[-1] < upper:
            ans.append([nums[-1] + 1, upper])
        return ans


Solution = SolutionV1
