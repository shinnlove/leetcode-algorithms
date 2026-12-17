# LeetCode 2956 · 找到两个数组中的公共元素 / Find Common Elements Between Two Arrays · Easy
# 配套笔记  ../LT_2956_数组与哈希_找到两个数组中的公共元素.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,2],[1,2]] → [2,1]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1122
# https://leetcode.cn/problems/find-common-elements-between-two-arrays/
# 哈希表或数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2956.Find%20Common%20Elements%20Between%20Two%20Arrays/README.md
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

# 解法 1 · 哈希表或数组
# 分别统计「 $nums1$ 中值也出现在 $nums2$」与反向的个数，是成员查询而非下标对应。 $n,m ≤ 100$，先把两侧建成集合，再各扫一遍计数。 值域 $≤ 100$，数组标记与哈希集合等价。返回二元组即可。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2956.Find%20Common%20Elements%20Between%20Two%20Arrays/README.md
class SolutionV1:
    def findIntersectionValues(self, nums1: list[int], nums2: list[int]) -> list[int]:
        s1, s2 = set(nums1), set(nums2)
        return [sum(x in s2 for x in nums1), sum(x in s1 for x in nums2)]

Solution = SolutionV1
