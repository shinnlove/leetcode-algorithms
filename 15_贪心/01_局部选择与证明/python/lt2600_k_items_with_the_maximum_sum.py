# LeetCode 2600 · K 件物品的最大和 / K Items With the Maximum Sum · Easy
# 配套笔记  ../LT_2600_贪心_K_件物品的最大和.md
# 手算样例 1（参数列表 → 参考结果）  [3,2,0,2] → 2
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1572
# https://leetcode.cn/problems/k-items-with-the-maximum-sum/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2600.K%20Items%20With%20the%20Maximum%20Sum/README.md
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

# 解法 1 · 贪心
# 三种标记的取值固定，若枚举取了几件 $1$、几件 $0$、几件 $-1$，组合数随 $k$ 线性增长。题目要求恰好取 $k$ 件且和最大，而 $k$ 与各计数均不超过 $50$，穷举可行，但并无必要。 和由 $1$、 $0$、 $-1$ 线性叠加，多取一件 $1$ 严格优于多取一件 $0$，多取一件 $0$ 又优于多取一件 $-1$。因此最优策略唯一：先取尽 $1$，不足再取 $0$，仍不足才取 $-1$。 比较 $k$ 与 $numOnes$、 $numZeros$ 即可在常数时间内落到上述三段之一，无需真正构造选取方案。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2600.K%20Items%20With%20the%20Maximum%20Sum/README.md
class SolutionV1:
    def kItemsWithMaximumSum(
        self, numOnes: int, numZeros: int, numNegOnes: int, k: int
    ) -> int:
        # 边界自测  令 numOnes 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if numOnes >= k:
            return k
        if numZeros >= k - numOnes:
            return numOnes
        return numOnes - (k - numOnes - numZeros)

Solution = SolutionV1
