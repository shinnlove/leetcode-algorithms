# LeetCode 3307 · 找出第 K 个字符 II / Find the K-th Character in String Game II · Hard
# 配套笔记  ../LT_3307_动态规划_找出第_K_个字符_II.md
# 手算样例 1（参数列表 → 参考结果）  [5,[0,0,0]] → "a"
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1944
# https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/
# 递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3307.Find%20the%20K-th%20Character%20in%20String%20Game%20II/README.md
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

# 解法 1 · 递推
# $k ≤ 10^{14}$，不能再像 I 那样构造字符串。每次操作使长度翻倍，第 $k$ 个字符由若干次「是否后移一位」决定。 先找到刚超过 $k$ 的长度 $n=2^i$，再沿操作逆序回溯：若 $k$ 落在后半段，则它来自前半对应位置，并按 $operations[i-1]$ 决定是否累加 $1$，同时把 $k$ 映射回前半。 直到长度为 $1$，累加量对 $26$ 取模即得字母。回溯次数为 $O(log k)$。
# 时间复杂度 O(log k)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3307.Find%20the%20K-th%20Character%20in%20String%20Game%20II/README.md
class SolutionV1:
    def kthCharacter(self, k: int, operations: list[int]) -> str:
        n, i = 1, 0
        # 1. 边界自测  令 n 恰好等于 k，不会进入循环体。若改变比较符号，最小反例是什么？
        while n < k:
            n *= 2
            # 2. 样例 1 中的一步  i=0 → i=1。
            i += 1
        d = 0
        while n > 1:
            if k > n // 2:
                k -= n // 2
                d += operations[i - 1]
            n //= 2
            i -= 1
        return chr(d % 26 + ord("a"))

Solution = SolutionV1



# 解法 2 · 状态压缩
# 时间 O(logr) = O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-k-th-character-in-string-game-ii.cpp
# Time:  O(logr) = O(1)
# Space: O(1)

# bitmasks
class SolutionV2(object):
    def kthCharacter(self, k, operations):
        """
        :type k: int
        :type operations: List[int]
        :rtype: str
        """
        result = 0
        k -= 1
        for i in range(min(len(operations), k.bit_length())):
            # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
            if k&(1<<i):
                result = (result+operations[i])%26
        return chr(ord('a')+result)
