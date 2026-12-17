# LeetCode 1492 · n 的第 k 个因子 / The kth Factor of n · Medium
# 配套笔记  ../LT_1492_数学与数论_n_的第_k_个因子.md
# 暴力枚举：n\le 1000，从 1 扫到 n，每遇到因子把 k 减一，减到 0 即第 k 小因子；扫完则不存在。
# 手算样例 1（参数列表 → 参考结果）  [12,3] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #527
# https://leetcode.cn/problems/the-kth-factor-of-n/
# 暴力枚举、枚举优化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1492.The%20kth%20Factor%20of%20n/README.md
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

# 解法 1 · 暴力枚举
# $n≤ 1000$，从 $1$ 扫到 $n$，每遇到因子把 $k$ 减一，减到 $0$ 即第 $k$ 小因子；扫完则不存在。 “因子”是指能整除某个数的数。因此，我们只需要从小到大枚举 $[1,2,..n]$，找到所有能整除 $n$ 的数，然后返回第 $k$ 个即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1492.The%20kth%20Factor%20of%20n/README.md
class SolutionV1:
    def kthFactor(self, n: int, k: int) -> int:
        for i in range(1, n + 1):
            if n % i == 0:
                # 样例 1 中的一步  k=3 → k=2。
                k -= 1
                if k == 0:
                    return i
        return -1

# 解法 2 · 枚举优化
# 方法一是 $O(n)$。因子成对出现，先枚举到 $⌊\sqrt{n}⌋$ 收集较小因子；若还不够，再倒序用 $n/i$ 取较大因子，降为 $O(\sqrt{n})$。 我们可以发现，如果 $n$ 有一个因子 $x$，那么 $n$ 一定也有一个因子 $n/x$。 因此，我们先需要枚举 $[1,2,...≤ft ⌊ \sqrt{n} \right ⌋]$，找到所有能整除 $n$ 的数，如果找到第 $k$ 个因子，那么直接返回即可。如果没有找到第 $k$ 个因子，那么我们再倒序枚举 $[≤ft ⌊ \sqrt{n} \right ⌋ ,..1]$，找到第 $k$ 个因子即可。
# 时间复杂度 O(√{n})，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1492.The%20kth%20Factor%20of%20n/README.md
class SolutionV2:
    def kthFactor(self, n: int, k: int) -> int:
        i = 1
        while i * i < n:
            if n % i == 0:
                k -= 1
                if k == 0:
                    return i
            i += 1
        if i * i != n:
            i -= 1
        while i:
            if (n % (n // i)) == 0:
                k -= 1
                if k == 0:
                    return n // i
            i -= 1
        return -1

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(sqrt(n))，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-kth-factor-of-n.cpp
# Time:  O(sqrt(n))
# Space: O(1)

class SolutionV3(object):
    def kthFactor(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: int
        """
        def kth_factor(n, k=0):
            mid = None
            i = 1
            while i*i <= n:
                if not n%i:
                    mid = i
                    k -= 1
                    if not k:
                        break
                i += 1
            return mid, -k
    
        mid, count = kth_factor(n)
        total = 2*count-(mid*mid == n)
        # 边界自测  令 k 恰好等于 total，不会进入这一分支。若改变比较符号，最小反例是什么？
        if k > total:
            return -1
        result = kth_factor(n, k if k <= count else total-(k-1))[0]
        return result if k <= count else n//result


