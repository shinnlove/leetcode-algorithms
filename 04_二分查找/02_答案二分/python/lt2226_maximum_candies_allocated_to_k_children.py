# LeetCode 2226 · 每个小孩最多能分到多少糖果 / Maximum Candies Allocated to K Children · Medium
# 配套笔记  ../LT_2226_二分查找_每个小孩最多能分到多少糖果.md
# 手算样例 1（参数列表 → 参考结果）  [[5,8,6],3] → 5
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #517
# https://leetcode.cn/problems/maximum-candies-allocated-to-k-children/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2226.Maximum%20Candies%20Allocated%20to%20K%20Children/README.md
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
# 每名儿童得到的糖果数必须相同，且只能来自同一堆的连续分割。 $k$ 可达 $10^{12}$，不能按人模拟。若每人能分到 $v$ 颗，则也能分到任意更小的正整数，答案关于 $v$ 单调。 在 $[0, max(candies)]$ 上二分 $v$：一堆大小为 $x$ 的糖可切出 $⌊ x/v ⌋$ 份，总和不少于 $k$ 则可行。注意 $v=0$ 表示无法分配，二分下界取 $0$ 即可覆盖。 我们注意到，如果每个小孩能分到糖果数 $v$，那么对于任意 $v' \lt v$，每个小孩也能分到 $v'$ 颗糖果。因此，我们可以使用二分查找的方法找到最大的 $v$，使得每个小孩能分到 $v$ 颗糖果。 我们定义二分查找的左边界 $l = 0$，右边界 $r = max(candies)$，其中 $max(candies)$ 表示数组 $candies$ 中的最大值。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 表示数组 candies 的长度，而 M 表示数组 candies 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2226.Maximum%20Candies%20Allocated%20to%20K%20Children/README.md
class SolutionV1:
    def maximumCandies(self, candies: list[int], k: int) -> int:
        l, r = 0, max(candies)
        while l < r:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r + 1) >> 1
            if sum(x // mid for x in candies) >= k:
                # 2. 样例 1 中的一步  mid=4 → l=4。
                l = mid
            else:
                r = mid - 1
        return l

Solution = SolutionV1
