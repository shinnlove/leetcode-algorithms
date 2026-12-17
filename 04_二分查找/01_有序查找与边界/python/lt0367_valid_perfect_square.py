# LeetCode 367 · 有效的完全平方数 / Valid Perfect Square · Easy
# 配套笔记  ../LT_0367_二分查找_有效的完全平方数.md
# 平方根判定改为要求完全相等。
# 手算样例 1（参数列表 → 参考结果）  [16] → true
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #395
# https://leetcode.cn/problems/valid-perfect-square/
# 二分查找、数学、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0367.Valid%20Perfect%20Square/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-perfect-square.md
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
# 判断 $num$ 是否完全平方。从 $1$ 扫到 $\sqrt{num}$ 为 $O(\sqrt n)$。在值域上对 $x^2$ 二分即可。 在 $[1,num]$ 中找最小的 $x$ 使 $x^2≥ num$，再检查是否相等。代码用 `bisect_left` 配 $x\mapsto x^2$。 我们可以使用二分查找来解决这个问题。定义二分查找的左边界 $l = 1$，右边界 $r = num$，然后在 $[l, r]$ 的范围内查找满足 $x^2 ≥ num$ 的最小整数 $x$。最后，如果 $x^2 = num$，则说明 $num$ 是一个完全平方数。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是给定的数字。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0367.Valid%20Perfect%20Square/README.md
class SolutionV1:
    def isPerfectSquare(self, num: int) -> bool:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        # 样例 1 中的一步  num=16 → l=4。
        l = bisect_left(range(1, num + 1), num, key=lambda x: x * x) + 1
        return l * l == num

# 解法 2 · 数学
# 二分依赖有序平方。奇数和 $1+3+…+(2n-1)=n^2$，故反复减递增奇数，减到 $0$ 则为平方。实现更短，时间为 $O(\sqrt n)$。 由于 $1 + 3 + 5 + … + (2n - 1) = n^2$，我们可以将 $num$ 逐渐减去 $1, 3, 5, …$，如果最后 $num = 0$，则说明 $num$ 是一个完全平方数。
# 时间复杂度 O(√ n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0367.Valid%20Perfect%20Square/README.md
class SolutionV2:
    def isPerfectSquare(self, num: int) -> bool:
        i = 1
        # 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while num > 0:
            num -= i
            i += 2
        return num == 0

# 解法 3 · 位运算
# We can construct the square root bit by bit, from the most significant bit to the least significant. For a 32-bit integer, the square root fits in at most 16 bits. We try setting each bit position and check if the resulting number squared is still within bounds. If setting a bit makes the square too large, we clear that bit; otherwise, we keep it. This builds the largest integer whose square does not exceed the input.
# 时间: O(1) since we iterate at most 15 times. 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-perfect-square.md
class SolutionV3:
    def isPerfectSquare(self, num: int) -> bool:
        r, mask = 0, 1 << 15

        # 边界自测  令 mask 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while mask > 0:
            r |= mask
            if r > (num // r):
                r ^= mask
            mask >>= 1

        return r * r == num

Solution = SolutionV1
