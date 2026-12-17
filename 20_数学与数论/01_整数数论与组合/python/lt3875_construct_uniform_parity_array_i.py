# LeetCode 3875 · 构造奇偶一致的数组 I / Construct Uniform Parity Array I · Easy
# 配套笔记  ../LT_3875_数学与数论_构造奇偶一致的数组_I.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3]] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #849
# https://leetcode.cn/problems/construct-uniform-parity-array-i/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3875.Construct%20Uniform%20Parity%20Array%20I/README.md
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

# 解法 1 · 脑筋急转弯
# $nums2[i]$ 可取 $nums1[i]$ 或 $nums1[i]-nums1[j]$（无正性约束），且 $nums2$ 须全奇或全偶。 全同奇偶时可直接复制。若既有奇又有偶，用一个相反奇偶的元素去减，差恒为奇，可得到全奇数组。 两种情形都能构造，故恒为真。 无需查看具体数值。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3875.Construct%20Uniform%20Parity%20Array%20I/README.md
class SolutionV1:
    def uniformArray(self, nums1: list[int]) -> bool:
        return True

Solution = SolutionV1
