# LeetCode 1760 · 袋子里最少数目的球 / Minimum Limit of Balls in a Bag · Medium
# 配套笔记  ../LT_1760_二分查找_袋子里最少数目的球.md
# 手算样例 1（参数列表 → 参考结果）  [[9],2] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #672
# https://leetcode.cn/problems/minimum-limit-of-balls-in-a-bag/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1760.Minimum%20Limit%20of%20Balls%20in%20a%20Bag/README.md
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
# 一次操作把一袋拆成两袋正整数，目标是最小化最终各袋的最大值，操作次数不超过 $maxOperations$。最大值越大越容易满足，具有单调性。 二分上限 $mx$：一袋 $x$ 需拆 $(x-1)//mx$ 次。若总次数不超过限制则尝试更小的 $mx$。答案为最小可行上限。 本题需要我们最小化开销，即最小化单个袋子里球数目的最大值。随着最大值的增大，操作次数会减少，越容易满足条件。 因此，我们可以二分枚举单个袋子里球数目的最大值，判断是否能在 $maxOperations$ 次操作内得到。 具体地，我们定义二分查找的左边界 $l = 1$，右边界 $r = max(nums)$。然后我们不断二分枚举中间值 $mid = \frac{l + r}{2}$，对于每个 $mid$，我们计算在这个 $mid$ 下，需要的操作次数。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1760.Minimum%20Limit%20of%20Balls%20in%20a%20Bag/README.md
class SolutionV1:
    def minimumSize(self, nums: list[int], maxOperations: int) -> int:
        def check(mx: int) -> bool:
            return sum((x - 1) // mx for x in nums) <= maxOperations

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(1, max(nums) + 1), True, key=check) + 1

Solution = SolutionV1
