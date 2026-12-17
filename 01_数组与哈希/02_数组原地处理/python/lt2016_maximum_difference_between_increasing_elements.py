# LeetCode 2016 · 增量元素之间的最大差值 / Maximum Difference Between Increasing Elements · Easy
# 配套笔记  ../LT_2016_数组与哈希_增量元素之间的最大差值.md
# 手算样例 1（参数列表 → 参考结果）  [[7,1,5,4]] → 4
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #718
# https://leetcode.cn/problems/maximum-difference-between-increasing-elements/
# 维护前缀最小值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2016.Maximum%20Difference%20Between%20Increasing%20Elements/README.md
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

# 解法 1 · 维护前缀最小值
# $n ≤ 1000$，双重循环可行，但只需最大的 $nums[j]-nums[i]$（ $i<j$ 且递增）。对固定右端，最优左端就是此前的最小值。 维护前缀最小 $mi$：若当前 $x>mi$ 则更新差值，否则把 $mi$ 换成更小的 $x$。无递增对时保持 $-1$。 我们用一个变量 $mi$ 表示当前遍历到的元素中的最小值，用一个变量 $ans$ 表示最大差值，初始时 $mi$ 为 $+\infty$，而 $ans$ 为 $-1$。 遍历数组，对于当前遍历到的元素 $x$，如果 $x \gt mi$，则更新 $ans$ 为 $max(ans, x - mi)$，否则更新 $mi = x$。 遍历结束后，返回 $ans$。 遍历结束后，返回 $ans$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2016.Maximum%20Difference%20Between%20Increasing%20Elements/README.md
class SolutionV1:
    def maximumDifference(self, nums: list[int]) -> int:
        mi = inf
        ans = -1
        for x in nums:
            if x > mi:
                # 1. ans 是滚动维护的历史最大值。新候选 x - mi 不能改进时保留原值。
                ans = max(ans, x - mi)
            else:
                # 2. 样例 1 中的一步  x=7 → mi=7。
                mi = x
        return ans

Solution = SolutionV1



# 解法 2 · 前缀和
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-difference-between-increasing-elements.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV2(object):
    def maximumDifference(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        result, prefix = 0, float("inf")
        for x in nums: 
            # result 是滚动维护的历史最大值。新候选 x-prefix 不能改进时保留原值。
            result = max(result, x-prefix)
            prefix = min(prefix, x)
        return result if result else -1
