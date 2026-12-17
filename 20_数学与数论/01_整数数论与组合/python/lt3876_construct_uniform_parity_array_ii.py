# LeetCode 3876 · 构造奇偶一致的数组 II / Construct Uniform Parity Array II · Medium
# 配套笔记  ../LT_3876_数学与数论_构造奇偶一致的数组_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,7]] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1368
# https://leetcode.cn/problems/construct-uniform-parity-array-ii/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3876.Construct%20Uniform%20Parity%20Array%20II/README.md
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
# 与 I 类似，但差必须为正。全同奇偶仍可直接复制。 若要得到全奇，须用更大的相反奇偶元去减。最小奇数若小于某个偶数，则该偶数无法变成正的奇数差，也不能保持偶数而使全体变奇。 因此当存在偶数小于最小奇数时失败，否则可构造。 无奇数则已全偶，直接成功。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums1 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3876.Construct%20Uniform%20Parity%20Array%20II/README.md
class SolutionV1:
    def uniformArray(self, nums1: list[int]) -> bool:
        # 样例 1 中的一步  nums1=[1,4,7] → mn=1。
        mn = min((x for x in nums1 if x & 1), default=None)
        return mn is None or all(x >= mn for x in nums1 if x & 1 == 0)

Solution = SolutionV1
