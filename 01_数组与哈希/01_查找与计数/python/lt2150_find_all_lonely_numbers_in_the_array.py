# LeetCode 2150 · 找出数组中的所有孤独数字 / Find All Lonely Numbers in the Array · Medium
# 配套笔记  ../LT_2150_数组与哈希_找出数组中的所有孤独数字.md
# 手算样例 1（参数列表 → 参考结果）  [[10,6,5,8]] → [10,8]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1892
# https://leetcode.cn/problems/find-all-lonely-numbers-in-the-array/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2150.Find%20All%20Lonely%20Numbers%20in%20the%20Array/README.md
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
# 孤独数字出现恰好一次，且相邻整数都不在数组中。排序后看左右邻居需要处理重复与边界，哈希计数可一次完成三项条件。 先统计频次，再筛选 $v=1$ 且 $x-1$、 $x+1$ 均未出现的键。 时间和空间均为 $O(n)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2150.Find%20All%20Lonely%20Numbers%20in%20the%20Array/README.md
class SolutionV1:
    def findLonely(self, nums: list[int]) -> list[int]:
        # 样例 1 中的一步  nums=[10,6,5,8] → cnt={10:1,6:1,5:1,8:1}。
        cnt = Counter(nums)
        return [
            x for x, v in cnt.items() if v == 1 and cnt[x - 1] == 0 and cnt[x + 1] == 0
        ]

Solution = SolutionV1
