# LeetCode 1007 · 行相等的最少多米诺旋转 / Minimum Domino Rotations For Equal Row · Medium
# 配套笔记  ../LT_1007_贪心_行相等的最少多米诺旋转.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,2,4,2,2],[5,2,6,2,3,2]] → 2
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #806
# https://leetcode.cn/problems/minimum-domino-rotations-for-equal-row/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1007.Minimum%20Domino%20Rotations%20For%20Equal%20Row/README.md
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
# 点数只有 $1$ 到 $6$，对每个候选值检查能否通过旋转铺满一行即可，长度为 $2× 10^4$ 时线性扫描足够。六个候选里多数会因某一列上下都不是该值而失败。 若存在一种统一的点数，它必须出现在第一列的 $tops[0]$ 或 $bottoms[0]$ 上，否则该列无法变成这个值。 因此只需对这两个候选计算 $f(x)$：任一列都不含 $x$ 则不可能；否则旋转次数为 $n$ 减去该值在上或下出现次数的较大者，取两次结果的较小值。 根据题目描述，我们知道，要使得 $tops$ 中所有值或者 $bottoms$ 中所有值都相同，那么这个值必须是 $tops[0]$ 或者 $bottoms[0]$ 中的一个。 因此，我们设计一个函数 $f(x)$，表示将所有的值都变成 $x$ 的最小旋转次数，那么答案就是 $min\{f(tops[0]), f(bottoms[0])\}$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1007.Minimum%20Domino%20Rotations%20For%20Equal%20Row/README.md
class SolutionV1:
    def minDominoRotations(self, tops: list[int], bottoms: list[int]) -> int:
        def f(x: int) -> int:
            cnt1 = cnt2 = 0
            for a, b in zip(tops, bottoms):
                if x not in (a, b):
                    return inf
                # 样例 1 中的一步  cnt1=0, a=2, x=2 → cnt1=1。
                cnt1 += a == x
                cnt2 += b == x
            return len(tops) - max(cnt1, cnt2)

        ans = min(f(tops[0]), f(bottoms[0]))
        return -1 if ans == inf else ans

Solution = SolutionV1



# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-domino-rotations-for-equal-row.cpp
# Time:  O(n)
# Space: O(1)

import itertools


class SolutionV2(object):
    def minDominoRotations(self, A, B):
        """
        :type A: List[int]
        :type B: List[int]
        :rtype: int
        """
        intersect = functools.reduce(set.__and__, [set(d) for d in zip(A, B)])
        if not intersect:
            return -1
        x = intersect.pop()
        return min(len(A)-A.count(x), len(B)-B.count(x))



# 解法 3 · 遍历一遍
# 我们需要对这个题做分析：先把A,B两面的数字做一个统计，如果出现最多的点数<牌的个数，那么无论如何都无法翻转成功。如果出现最多的点数=牌的个数，那么这个时候需要保证每一个牌的都有且只有一面的点数是这个最多的点数。如果出现最多的点数>牌的个数，那么需要保证每个牌都至少有一面是这个数字，此时两面都是这个数字的话，就不用翻转。 所以： 如果两面相等都等于出现最多的数字target，不用翻转。 我们需要使用两个数字分别表示向该面翻转的次数。如果只有一面等于target，就把向另一面翻转的次数+1. 在任何时候，只要这个牌的正反面有一面不是出现最多的数字，那么一定返回-1. 我们最终只需要返回两个方向翻转的次数的最小值即可。 下面做一下讨论：为什么只用统计出现最多的数字就行，为什么出现次数第二多的次数一定没有机会？ 1.如果出现最多的数字的次数<长度，无论第一第二都不行。
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1000-1099/1007.%20Minimum%20Domino%20Rotations%20For%20Equal%20Row%20%E8%A1%8C%E7%9B%B8%E7%AD%89%E7%9A%84%E6%9C%80%E5%B0%91%E5%A4%9A%E7%B1%B3%E8%AF%BA%E6%97%8B%E8%BD%AC.md
class SolutionV3(object):
    def minDominoRotations(self, A, B):
        """
        :type A: List[int]
        :type B: List[int]
        :rtype: int
        """
        N = len(A)
        count = collections.Counter(A + B)
        if count.most_common(1)[0][1] < N:
            return -1
        target = count.most_common(1)[0][0]
        a_swap = 0
        b_swap = 0
        for i in range(N):
            if A[i] == B[i]:
                if A[i] == target:
                    continue
                else:
                    return -1
            elif A[i] == target:
                b_swap += 1
            elif B[i] == target:
                a_swap += 1
            else:
                return -1
        return min(a_swap, b_swap)
