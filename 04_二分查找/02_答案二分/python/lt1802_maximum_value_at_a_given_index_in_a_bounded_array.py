# LeetCode 1802 · 有界数组中指定下标处的最大值 / Maximum Value at a Given Index in a Bounded Array · Medium
# 配套笔记  ../LT_1802_二分查找_有界数组中指定下标处的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [4,2,6] → 2
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1140
# https://leetcode.cn/problems/maximum-value-at-a-given-index-in-a-bounded-array/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1802.Maximum%20Value%20at%20a%20Given%20Index%20in%20a%20Bounded%20Array/README.md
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

# 解法 1 · 二分查找
# 在相邻差至多为 $1$、总和不超过 $maxSum$ 的约束下，要使 $nums[index]$ 尽可能大。若从大到小枚举该位置的取值再构造全数组，单次校验已是 $O(n)$，而取值上界为 $maxSum$，无法承受。 一旦确定 $nums[index]=x$，为使总和最小，两侧应尽量按 $x-1,x-2,\ldots$ 递减，触到 $1$ 后保持为 $1$。该最小和随 $x$ 单调递增，因此可对 $x$ 二分，并用闭式求和判断是否不超过 $maxSum$。函数 $sum(x,cnt)$ 按 $x$ 是否够填满 $cnt$ 个位置分两种情形计算。
# 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M=maxSum。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1802.Maximum%20Value%20at%20a%20Given%20Index%20in%20a%20Bounded%20Array/README.md
class SolutionV1:
    def maxValue(self, n: int, index: int, maxSum: int) -> int:
        def sum(x, cnt):
            return (
                (x + x - cnt + 1) * cnt // 2 if x >= cnt else (x + 1) * x // 2 + cnt - x
            )

        left, right = 1, maxSum
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right + 1) >> 1
            if sum(mid - 1, index) + sum(mid, n - index) <= maxSum:
                left = mid
            else:
                # 2. 样例 1 中的一步  mid=4 → right=3。
                right = mid - 1
        return left

Solution = SolutionV1
