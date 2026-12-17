# LeetCode 3396 · 使数组元素互不相同所需的最少操作次数 / Minimum Number of Operations to Make Elements in Array Distinct · Easy
# 配套笔记  ../LT_3396_数组与哈希_使数组元素互不相同所需的最少操作次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,2,3,3,5,7]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1037
# https://leetcode.cn/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/
# 哈希表 + 倒序遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3396.Minimum%20Number%20of%20Operations%20to%20Make%20Elements%20in%20Array%20Distinct/README.md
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

# 解法 1 · 哈希表 + 倒序遍历
# 每次删掉最前面 $3$ 个元素，直到剩余部分互不相同。 $n ≤ 100$，倒序找「最长的无重复后缀」。 从右往左把元素放入集合，一旦遇到重复，下标 $0..i$ 都必须删掉，操作次数为 $⌊ i/3 ⌋+1$。 若一直无重复，则一次都不必做。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3396.Minimum%20Number%20of%20Operations%20to%20Make%20Elements%20in%20Array%20Distinct/README.md
class SolutionV1:
    def minimumOperations(self, nums: list[int]) -> int:
        s = set()
        for i in range(len(nums) - 1, -1, -1):
            if nums[i] in s:
                return i // 3 + 1
            # 样例 1 中的一步  nums[8]=7, i=8, s=set() → s={7}。
            s.add(nums[i])
        return 0

Solution = SolutionV1



# 解法 2 · 频数表
# 时间 O(n + r)，空间 O(r)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-operations-to-make-elements-in-array-distinct.cpp
# Time:  O(n + r)
# Space: O(r)

# freq table
class SolutionV2(object):
    def minimumOperations(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def ceil_divide(a, b):
            return (a+b-1)//b

        mx = max(nums)
        cnt = [0]*mx
        for i in reversed(range(len(nums))):
            # cnt 以 nums[i]-1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[nums[i]-1] += 1
            if cnt[nums[i]-1] == 2:
                return ceil_divide(i+1, 3)
        return 0
