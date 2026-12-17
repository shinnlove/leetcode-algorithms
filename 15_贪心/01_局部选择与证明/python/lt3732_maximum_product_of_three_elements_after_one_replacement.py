# LeetCode 3732 · 一次替换后的三元素最大乘积 / Maximum Product of Three Elements After One Replacement · Medium
# 配套笔记  ../LT_3732_贪心_一次替换后的三元素最大乘积.md
# 手算样例 1（参数列表 → 参考结果）  [[-5,7,0]] → 3500000
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1878
# https://leetcode.cn/problems/maximum-product-of-three-elements-after-one-replacement/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3732.Maximum%20Product%20of%20Three%20Elements%20After%20One%20Replacement/README.md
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

# 解法 1 · 排序
# 必须改恰好一个元素，替换值可取到 $\pm 10^5$。乘积最大只可能来自「两个最小负数再乘 $10^5$」「两个最大正数再乘 $10^5$」或「最小与最大再乘 $-10^5$」。排序后这四个端点即可比较。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3732.Maximum%20Product%20of%20Three%20Elements%20After%20One%20Replacement/README.md
class SolutionV1:
    def maxProduct(self, nums: list[int]) -> int:
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        a, b = nums[0], nums[1]
        c, d = nums[-2], nums[-1]
        x = 10**5
        return max(a * b * x, c * d * x, a * d * -x)

Solution = SolutionV1



# 解法 2 · 贪心
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-of-three-elements-after-one-replacement.cpp
# Time:  O(n)
# Space: O(1)

# greedy
class SolutionV2(object):
    def maxProduct(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        L = 2
        top = [0]*L
        for x in nums:
            x = abs(x)
            for i in range(L):
                # 边界自测  令 x 恰好等于 top[i]，不会进入这一分支。若改变比较符号，最小反例是什么？
                if x > top[i]:
                    x, top[i] = top[i], x
        return top[0]*top[1]*10**5
