# LeetCode 3432 · 统计元素和差值为偶数的分区方案 / Count Partitions with Even Sum Difference · Easy
# 配套笔记  ../LT_3432_前后缀与差分_统计元素和差值为偶数的分区方案.md
# 手算样例 1（参数列表 → 参考结果）  [[10,10,3,7,6]] → 4
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1650
# https://leetcode.cn/problems/count-partitions-with-even-sum-difference/
# 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3432.Count%20Partitions%20with%20Even%20Sum%20Difference/README.md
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

# 解法 1 · 前缀和
# 统计使左右两段和之差为偶数的切分。差与两段和的奇偶完全由「总与左段是否同奇偶」决定，不必每次重算整段。 $l-r$ 为偶数当且仅当 $l$ 与 $r$ 同奇偶，也即 $2l$ 与总和同奇偶——实际上 $l-r=2l-total$，故只需 $l$ 与 $total/2$ 的整数差为偶数，等价于 $total$ 为偶数时任意切分都合法，但实现上直接维护 $l,r$ 更直观。 从左向右把元素从 $r$ 移到 $l$，对前 $n-1$ 个切点检查 $(l-r)\bmod 2=0$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3432.Count%20Partitions%20with%20Even%20Sum%20Difference/README.md
class SolutionV1:
    def countPartitions(self, nums: list[int]) -> int:
        l, r = 0, sum(nums)
        ans = 0
        for x in nums[:-1]:
            # 样例 1 中的一步  l=0, x=10 → l=10。
            l += x
            r -= x
            ans += (l - r) % 2 == 0
        return ans

Solution = SolutionV1
