# LeetCode 3069 · 将元素分配到两个数组中 I / Distribute Elements Into Two Arrays I · Easy
# 配套笔记  ../LT_3069_双指针_将元素分配到两个数组中_I.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → [2,3,1]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1008
# https://leetcode.cn/problems/distribute-elements-into-two-arrays-i/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3069.Distribute%20Elements%20Into%20Two%20Arrays%20I/README.md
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
# 前两个元素分到两数组，之后总是追加到当前末项较大的那一边。 $n ≤ 50$，按规则模拟。 只需比较两数组的最后一个元素，不必回顾历史。 扫完后拼接 $arr_1+arr_2$。 我们创建两个数组 $arr1$ 和 $arr2$，分别存放数组 $nums$ 中的元素，初始时 $arr1$ 中只有 $nums[0]$， $arr2$ 中只有 $nums[1]$。 然后遍历 $nums$ 下标从 $2$ 开始的元素，如果 $arr1$ 的最后一个元素大于 $arr2$ 的最后一个元素，就将当前元素追加到 $arr1$，否则追加到 $arr2$。 最后将 $arr2$ 中的元素追加到 $arr1$ 中，返回 $arr1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3069.Distribute%20Elements%20Into%20Two%20Arrays%20I/README.md
class SolutionV1:
    def resultArray(self, nums: list[int]) -> list[int]:
        # 样例 1 中的一步  nums[0]=2 → arr1=[2]。
        arr1 = [nums[0]]
        arr2 = [nums[1]]
        for x in nums[2:]:
            if arr1[-1] > arr2[-1]:
                arr1.append(x)
            else:
                arr2.append(x)
        return arr1 + arr2

Solution = SolutionV1
