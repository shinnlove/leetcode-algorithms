# LeetCode 3423 · 循环数组中相邻元素的最大差值 / Maximum Difference Between Adjacent Elements in a Circular Array · Easy
# 配套笔记  ../LT_3423_数组与哈希_循环数组中相邻元素的最大差值.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,4]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1130
# https://leetcode.cn/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3423.Maximum%20Difference%20Between%20Adjacent%20Elements%20in%20a%20Circular%20Array/README.md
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
# 环形数组的相邻差还包含首尾一对。 $n≤ 100$，扫一遍即可。 把 $nums[0]$ 接到末尾后，所有相邻对都落在线性序列里，无需特判最后一对。 因此对 $nums+[nums[0]]$ 做 $pairwise$，取绝对差的最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3423.Maximum%20Difference%20Between%20Adjacent%20Elements%20in%20a%20Circular%20Array/README.md
class SolutionV1:
    def maxAdjacentDistance(self, nums: list[int]) -> int:
        return max(abs(a - b) for a, b in pairwise(nums + [nums[0]]))

Solution = SolutionV1
