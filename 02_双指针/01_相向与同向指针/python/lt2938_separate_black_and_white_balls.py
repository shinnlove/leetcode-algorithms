# LeetCode 2938 · 区分黑球与白球 / Separate Black and White Balls · Medium
# 配套笔记  ../LT_2938_双指针_区分黑球与白球.md
# 手算样例 1（参数列表 → 参考结果）  ["101"] → 1
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1371
# https://leetcode.cn/problems/separate-black-and-white-balls/
# 计数模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2938.Separate%20Black%20and%20White%20Balls/README.md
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

# 解法 1 · 计数模拟
# 相邻交换把所有 $1$ 换到右侧（或等价地把 $0$ 换到左侧），次数即每个 $1$ 右边的 $0$ 的个数之和。 $n ≤ 10^5$，从右往左扫：遇到 $1$ 时，它还要穿过尚未计入的右侧空位 $n-i-cnt$。 $cnt$ 记录已经看到的 $1$，累加这些跨度即得最少交换。无需真正模拟移动。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2938.Separate%20Black%20and%20White%20Balls/README.md
class SolutionV1:
    def minimumSteps(self, s: str) -> int:
        n = len(s)
        ans = cnt = 0
        for i in range(n - 1, -1, -1):
            if s[i] == '1':
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                ans += n - i - cnt
        return ans

Solution = SolutionV1
