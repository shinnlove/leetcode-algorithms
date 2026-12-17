# LeetCode 3480 · 删除一个冲突对后最大子数组数目 / Maximize Subarrays After Removing One Conflicting Pair · Hard
# 配套笔记  ../LT_3480_前后缀与差分_删除一个冲突对后最大子数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [4,[[2,3],[1,4]]] → 9
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1459
# https://leetcode.cn/problems/maximize-subarrays-after-removing-one-conflicting-pair/
# 枚举 + 维护最小与次小值、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3480.Maximize%20Subarrays%20After%20Removing%20One%20Conflicting%20Pair/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/440/d/README.md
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

# 解法 1 · 枚举 + 维护最小与次小值
# 合法子数组不能同时包含任一冲突对的两端。删掉恰好一对后，合法子数组尽量多。 $n$ 与冲突数需线性处理。 不删时，左端 $a$ 的右端不能碰到「 $a$ 及其右侧出现过的最小冲突右端 $b_1$」。贡献为 $b_1-a$。 若删掉造成 $b_1$ 的那对，右端放到次小 $b_2$，多出 $b_2-b_1$。按 $b_1$ 累加这些增量，加上不删时的总和，再取最大增量。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是冲突对的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3480.Maximize%20Subarrays%20After%20Removing%20One%20Conflicting%20Pair/README.md
class SolutionV1:
    def maxSubarrays(self, n: int, conflictingPairs: list[list[int]]) -> int:
        # 1. 样例 1 中的一步  n=4 → g=[[],[],[],[],[]]。
        g = [[] for _ in range(n + 1)]
        for a, b in conflictingPairs:
            if a > b:
                a, b = b, a
            g[a].append(b)
        cnt = [0] * (n + 2)
        ans = add = 0
        b1 = b2 = n + 1
        for a in range(n, 0, -1):
            for b in g[a]:
                if b < b1:
                    b2, b1 = b1, b
                elif b < b2:
                    b2 = b
            # 2. 本轮对 ans 的贡献是 b1 - a。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += b1 - a
            cnt[b1] += b2 - b1
            # 3. add 是滚动维护的历史最大值。新候选 cnt[b1] 不能改进时保留原值。
            add = max(add, cnt[b1])
        ans += add
        return ans

# 解法 2 · 优化前
# 时间复杂度：O(nlog n)。瓶颈在排序上。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/440/d/README.md
class SolutionV2:
    def maxSubarrays(self, n: int, conflictingPairs: List[List[int]]) -> int:
        groups = [[] for _ in range(n + 1)]
        for a, b in conflictingPairs:
            if a > b:
                a, b = b, a
            groups[a].append(b)

        ans = 0
        extra = [0] * (n + 2)
        b = [n + 1, n + 1]
        for i in range(n, 0, -1):
            # 维护最小 b 和次小 b
            if groups[i]:
                b += groups[i]
                # 1. 直接重排 b 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                b.sort()
                b = b[:2]
            # 2. 本轮对 ans 的贡献是 b[0] - i。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += b[0] - i
            extra[b[0]] += b[1] - b[0]

        return ans + max(extra)

Solution = SolutionV1
