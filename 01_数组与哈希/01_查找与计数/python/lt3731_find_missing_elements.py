# LeetCode 3731 · 找出缺失的元素 / Find Missing Elements · Easy
# 配套笔记  ../LT_3731_数组与哈希_找出缺失的元素.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,2,5]] → [3]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #715
# https://leetcode.cn/problems/find-missing-elements/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3731.Find%20Missing%20Elements/README.md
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

# 解法 1 · 哈希表
# 范围由数组最小、最大值确定，缺失值即该闭区间中未出现者。 $n≤ 100$，放入集合后扫描 $(mn,mx)$ 即可按升序列出。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3731.Find%20Missing%20Elements/README.md
class SolutionV1:
    def findMissingElements(self, nums: list[int]) -> list[int]:
        mn, mx = min(nums), max(nums)
        # 样例 1 中的一步  nums=[1,4,2,5] → s={1,2,4,5}。
        s = set(nums)
        return [x for x in range(mn + 1, mx) if x not in s]

Solution = SolutionV1
