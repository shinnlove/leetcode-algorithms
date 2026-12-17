# LeetCode 1550 · 存在连续三个奇数的数组 / Three Consecutive Odds · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1046
# https://leetcode.cn/problems/three-consecutive-odds/
# 遍历 + 计数、遍历 + 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1550.Three%20Consecutive%20Odds/README.md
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

# 解法 1 · 遍历 + 计数
# 判断是否存在连续三个奇数。 $n$ 不大，一次扫描即可，无需额外下标结构。 用计数器累加当前奇数游程：遇到奇数加一，到 $3$ 便成功；遇到偶数清零。这样只依赖相邻关系，额外空间为常数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1550.Three%20Consecutive%20Odds/README.md
class SolutionV1:
    def threeConsecutiveOdds(self, arr: list[int]) -> bool:
        cnt = 0
        for x in arr:
            if x & 1:
                cnt += 1
                if cnt == 3:
                    return True
            else:
                cnt = 0
        return False

# 解法 2 · 遍历 + 位运算
# 方法一单独判断每个数的奇偶，实现清晰但分支稍多。三个数均为奇数，当且仅当它们按位与的最低位为 $1$。对每个三元组做一次与运算即可，省去显式计数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1550.Three%20Consecutive%20Odds/README.md
class SolutionV2:
    def threeConsecutiveOdds(self, arr: list[int]) -> bool:
        return any(x & arr[i + 1] & arr[i + 2] & 1 for i, x in enumerate(arr[:-2]))

Solution = SolutionV1
