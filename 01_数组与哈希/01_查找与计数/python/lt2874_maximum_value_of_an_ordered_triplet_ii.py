# LeetCode 2874 · 有序三元组中的最大值 II / Maximum Value of an Ordered Triplet II · Medium
# 配套笔记  ../LT_2874_数组与哈希_有序三元组中的最大值_II.md
# 手算样例 1（参数列表 → 参考结果）  [[12,6,1,2,7]] → 77
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1434
# https://leetcode.cn/problems/maximum-value-of-an-ordered-triplet-ii/
# 维护前缀最大值和最大差值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2874.Maximum%20Value%20of%20an%20Ordered%20Triplet%20II/README.md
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

# 解法 1 · 维护前缀最大值和最大差值
# 与上一题公式相同而 $n$ 更大，三重枚举不可行。仍在一次扫描中维护前缀最大值与最大差值，按 $k$ 更新答案后再更新差值和最大值，保证下标顺序。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2874.Maximum%20Value%20of%20an%20Ordered%20Triplet%20II/README.md
class SolutionV1:
    def maximumTripletValue(self, nums: list[int]) -> int:
        ans = mx = mx_diff = 0
        for x in nums:
            # 1. ans 是滚动维护的历史最大值。新候选 mx_diff * x 不能改进时保留原值。
            ans = max(ans, mx_diff * x)
            mx_diff = max(mx_diff, mx - x)
            # 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x)
        return ans

Solution = SolutionV1
