# LeetCode 1464 · 数组中两元素的最大乘积 / Maximum Product of Two Elements in an Array · Easy
# 配套笔记  ../LT_1464_排序与分治_数组中两元素的最大乘积.md
# 手算样例 1（参数列表 → 参考结果）  [[3,4,5,2]] → 12
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #642
# https://leetcode.cn/problems/maximum-product-of-two-elements-in-an-array/
# 暴力枚举、排序、一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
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

# 解法 1 · 暴力枚举
# $n≤ 500$，枚举所有无序对计算 $(a-1)(b-1)$ 的最大值即可。
# 时间复杂度 O(n^2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
class SolutionV1:
    def maxProduct(self, nums: list[int]) -> int:
        ans = 0
        for i, a in enumerate(nums):
            for b in nums[i + 1 :]:
                # ans 是滚动维护的历史最大值。新候选 (a - 1) * (b - 1) 不能改进时保留原值。
                ans = max(ans, (a - 1) * (b - 1))
        return ans

# 解法 2 · 排序
# 对 $nums$ 进行排序，取最后两个元素，计算乘积 $(nums[n-1]-1) × (nums[n-2]-1)$ 即可。
# 时间复杂度 O(n log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
class SolutionV2:
    def maxProduct(self, nums: list[int]) -> int:
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        return (nums[-1] - 1) * (nums[-2] - 1)

# 解法 3 · 一次遍历
# 方法二仍需排序。一遍扫描维护最大值与次大值，即可在线性时间内得到同样的两个数。
# 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
class SolutionV3:
    def maxProduct(self, nums: list[int]) -> int:
        a = b = 0
        for v in nums:
            # 边界自测  令 v 恰好等于 a，不会进入这一分支。若改变比较符号，最小反例是什么？
            if v > a:
                a, b = v, a
            elif v > b:
                b = v
        return (a - 1) * (b - 1)

Solution = SolutionV1
