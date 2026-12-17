# LeetCode 693 · 交替位二进制数 / Binary Number with Alternating Bits · Easy
# 配套笔记  ../LT_0693_位运算_交替位二进制数.md
# 模拟：判断相邻二进制位是否严格交替。逐位比较即可。   反复取最低位并右移，与上一比特相同则失败，扫完为真。
# 手算样例 1（参数列表 → 参考结果）  [5] → true
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #875
# https://leetcode.cn/problems/binary-number-with-alternating-bits/
# 模拟、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0693.Binary%20Number%20with%20Alternating%20Bits/README.md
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

# 解法 1 · 模拟
# 判断相邻二进制位是否严格交替。逐位比较即可。 反复取最低位并右移，与上一比特相同则失败，扫完为真。 我们将 $n$ 循环右移直至为 $0$，依次检测 $n$ 的二进制位是否交替出现。若循环过程中发现 $0$, $1$ 没有交替出现，直接返回 $false$。否则循环结束返回 $true$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0693.Binary%20Number%20with%20Alternating%20Bits/README.md
class SolutionV1:
    def hasAlternatingBits(self, n: int) -> bool:
        prev = -1
        while n:
            # 样例 1 中的一步  n=5 → curr=1。
            curr = n & 1
            if prev == curr:
                return False
            prev = curr
            n >>= 1
        return True

# 解法 2 · 位运算
# 模拟是 $O(log n)$。 $n\oplus(n\gg 1)$ 若各位交替会变成一串 $1$，再与 $n+1$ 相与应为 $0$，常数时间判定。 假设 $01$ 交替出现，那么我们可以通过错位异或将尾部全部转为 $1$，加 $1$ 可以得到 $2$ 的幂次的一个数 $n$（ $n$ 中只有一个位是 $1$），接着利用 $n \& (n + 1)$ 可以消除最后一位的 $1$。 此时判断是否为 $0$，若是，说明假设成立，是 $01$ 交替串。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0693.Binary%20Number%20with%20Alternating%20Bits/README.md
class SolutionV2:
    def hasAlternatingBits(self, n: int) -> bool:
        n ^= n >> 1
        return (n & (n + 1)) == 0

Solution = SolutionV1
