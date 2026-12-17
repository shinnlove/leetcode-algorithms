# LeetCode 1389 · 按既定顺序创建目标数组 / Create Target Array in the Given Order · Easy
# 配套笔记  ../LT_1389_数组与哈希_按既定顺序创建目标数组.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3,4],[0,1,2,2,1]] → [0,4,1,3,2]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1673
# https://leetcode.cn/problems/create-target-array-in-the-given-order/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1389.Create%20Target%20Array%20in%20the%20Given%20Order/README.md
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
# 按 $index[i]$ 把 $nums[i]$ 插入目标数组，题面保证下标合法。 $n ≤ 100$，直接 $insert$ 即可，每次插入把后续元素右移。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1389.Create%20Target%20Array%20in%20the%20Given%20Order/README.md
class SolutionV1:
    def createTargetArray(self, nums: list[int], index: list[int]) -> list[int]:
        target = []
        for x, i in zip(nums, index):
            # 样例 1 中的一步  i=0, x=0, target=[] → target=[0]。
            target.insert(i, x)
        return target

Solution = SolutionV1
