# LeetCode 3494 · 酿造药水需要的最少总时间 / Find the Minimum Amount of Time to Brew Potions · Medium
# 配套笔记  ../LT_3494_前后缀与差分_酿造药水需要的最少总时间.md
# 手算样例 1（参数列表 → 参考结果）  [[1,5,2,4],[5,1,4,2]] → 110
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #828
# https://leetcode.cn/problems/find-the-minimum-amount-of-time-to-brew-potions/
# 递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3494.Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions/README.md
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

# 解法 1 · 递推
# 巫师流水线酿药水，药水必须连续传下去，下一名立刻开工。 $n,m≤ 5000$，状态是「上一瓶各巫师的完成时刻」。 当前瓶的开始时刻不能早于本人做完上一瓶，也不能早于上一名刚做完本瓶。正向扫一遍得到本瓶总完成时间。 由于中间不能等待，各巫师的完成时刻可由最后一名倒推： $f[i]=f[i+1]-skill[i+1]· x$。处理完所有瓶后 $f[n-1]$ 即答案。 我们定义 $f[i]$ 表示巫师 $i$ 完成上一瓶药水的时间。 对于当前的药水 $x$，我们需要计算每个巫师完成该药水的时间。定义 $tot$ 表示当前药水完成的时间，初始时 $tot = 0$。 对于每个巫师 $i$，他开始处理当前药水的时间为 $max(tot, f[i])$，处理该药水需要的时间为 $skill[i] × mana[x]$，因此他完成该药水的时间为 $max(tot, f[i]) + skill[i] × mana[x]$。我们更新 $tot$ 为该值。
# 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别为巫师和药水的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3494.Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions/README.md
class SolutionV1:
    def minTime(self, skill: list[int], mana: list[int]) -> int:
        max = lambda a, b: a if a > b else b
        n = len(skill)
        # 样例 1 中的一步  n=4 → f=[0,0,0,0]。
        f = [0] * n
        for x in mana:
            tot = 0
            for i in range(n):
                tot = max(tot, f[i]) + skill[i] * x
            f[-1] = tot
            for i in range(n - 2, -1, -1):
                f[i] = f[i + 1] - skill[i + 1] * x
        return f[-1]

Solution = SolutionV1



# 解法 2 · 前缀和, 贪心
# 时间 O(n * m)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-minimum-amount-of-time-to-brew-potions.cpp
# Time:  O(n * m)
# Space: O(1)

# prefix sum, greedy
class SolutionV2(object):
    def minTime(self, skill, mana):
        """
        :type skill: List[int]
        :type mana: List[int]
        :rtype: int
        """
        result = 0
        for i in range(1, len(mana)):
            prefix = mx = 0
            for x in skill:
                prefix += x
                mx = max(mx, mana[i-1]*prefix-mana[i]*(prefix-x))
            result += mx
        result += mana[-1]*sum(skill)
        return result
