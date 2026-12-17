# LeetCode 2529 · 正整数和负整数的最大计数 / Maximum Count of Positive Integer and Negative Integer · Easy
# 配套笔记  ../LT_2529_二分查找_正整数和负整数的最大计数.md
# 遍历：求正数个数与负数个数的较大值， 0 不计。 n\le 10^5，一次遍历即可分别累加。
# 手算样例 1（参数列表 → 参考结果）  [[-2,-1,-1,1,2,3]] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1033
# https://leetcode.cn/problems/maximum-count-of-positive-integer-and-negative-integer/
# 遍历、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2529.Maximum%20Count%20of%20Positive%20Integer%20and%20Negative%20Integer/README.md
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

# 解法 1 · 遍历
# 求正数个数与负数个数的较大值， $0$ 不计。 $n≤ 10^5$，一次遍历即可分别累加。 我们可以直接遍历数组，统计正整数和负整数的个数 $a$ 和 $b$，返回 $a$ 和 $b$ 中的较大值即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2529.Maximum%20Count%20of%20Positive%20Integer%20and%20Negative%20Integer/README.md
class SolutionV1:
    def maximumCount(self, nums: list[int]) -> int:
        a = sum(x > 0 for x in nums)
        b = sum(x < 0 for x in nums)
        return max(a, b)

# 解法 2 · 二分查找
# 方法一未利用数组已非递减。正数是 $≥ 1$ 的后缀，负数是 $<0$ 的前缀，即下界分别为 $1$ 与 $0$ 的位置。两次 $bisect\_left$ 即可在对数时间内得到两个计数。 由于数组是按非递减顺序排列的，因此可以使用二分查找找到第一个大于等于 $1$ 的元素的下标 $i$ 以及第一个大于等于 $0$ 的元素的下标 $j$，那么正整数的个数 $a = n - i$，负整数的个数 $b = j$，返回 $a$ 和 $b$ 中的较大值即可。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2529.Maximum%20Count%20of%20Positive%20Integer%20and%20Negative%20Integer/README.md
class SolutionV2:
    def maximumCount(self, nums: list[int]) -> int:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        a = len(nums) - bisect_left(nums, 1)
        # 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
        b = bisect_left(nums, 0)
        return max(a, b)

Solution = SolutionV1
