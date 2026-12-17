# LeetCode 2091 · 从数组中移除最大值和最小值 / Removing Minimum and Maximum From Array · Medium
# 配套笔记  ../LT_2091_贪心_从数组中移除最大值和最小值.md
# 手算样例 1（参数列表 → 参考结果）  [[2,10,7,5,4,1,8,6]] → 5
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1861
# https://leetcode.cn/problems/removing-minimum-and-maximum-from-array/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2091.Removing%20Minimum%20and%20Maximum%20From%20Array/README.md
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

# 解法 1 · 逐项维护状态
# 每次只能删两端，要删掉最小值与最大值所在位置。三种策略：只从左删到更靠右的那个，只从右删到更靠左的那个，或两端各删一段。 先定位 $mi,mx$ 并令 $mi<mx$，再取 $mx+1$、 $n-mi$、 $mi+1+n-mx$ 的最小。一次遍历定位最值。
# 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2091.Removing%20Minimum%20and%20Maximum%20From%20Array/README.md
class SolutionV1:
    def minimumDeletions(self, nums: list[int]) -> int:
        mi = mx = 0
        for i, num in enumerate(nums):
            # 1. 边界自测  令 num 恰好等于 nums[mi]，不会进入这一分支。若改变比较符号，最小反例是什么？
            if num < nums[mi]:
                mi = i
            if num > nums[mx]:
                # 2. 样例 1 中的一步  i=1 → mx=1。
                mx = i
        if mi > mx:
            mi, mx = mx, mi
        return min(mx + 1, len(nums) - mi, mi + 1 + len(nums) - mx)

Solution = SolutionV1
