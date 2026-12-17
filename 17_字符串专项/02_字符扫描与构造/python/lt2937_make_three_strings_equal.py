# LeetCode 2937 · 使三个字符串相等 / Make Three Strings Equal · Easy
# 配套笔记  ../LT_2937_字符串专项_使三个字符串相等.md
# 手算样例 1（参数列表 → 参考结果）  ["abc","abb","ab"] → 2
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1966
# https://leetcode.cn/problems/make-three-strings-equal/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2937.Make%20Three%20Strings%20Equal/README.md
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

# 解法 1 · 枚举
# 每次只能删某一串的最后一个字符，最终三串相等当且仅当它们共享一段非空公共前缀，且该前缀即最终串。枚举前缀长度 $i$：三位字符首次分叉时，前缀只能到 $i$。 $i=0$ 则无法得到非空相等串。否则删除次数为总长减去 $3i$。若一直相等，则取最短串长度。 $n ≤ 100$，一次对齐扫描即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为三个字符串的最小长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2937.Make%20Three%20Strings%20Equal/README.md
class SolutionV1:
    def findMinimumOperations(self, s1: str, s2: str, s3: str) -> int:
        # 样例 1 中的一步  s1="abc", s2="abb", s3="ab" → s=8。
        s = len(s1) + len(s2) + len(s3)
        n = min(len(s1), len(s2), len(s3))
        for i in range(n):
            if not s1[i] == s2[i] == s3[i]:
                return -1 if i == 0 else s - 3 * i
        return s - 3 * n

Solution = SolutionV1
