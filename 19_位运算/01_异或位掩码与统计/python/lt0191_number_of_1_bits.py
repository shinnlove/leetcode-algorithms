# LeetCode 191 · 位1的个数 / Number of 1 Bits · Easy
# 配套笔记  ../LT_0191_位运算_位1的个数.md
# n&(n-1) 每次消掉最低有效一位。
# 手算样例 1（参数列表 → 参考结果）  [11] → 3
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #180
# https://leetcode.cn/problems/number-of-1-bits/
# 位运算、lowbit、Bit Mask - I
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0191.Number%20of%201%20Bits/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-one-bits.md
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

# 解法 1 · 位运算
# 统计二进制中 $1$ 的个数。逐位检查要看满 $32$ 位。 $n\mathbin{\&}(n-1)$ 会清掉最低的 $1$，循环次数等于 $1$ 的个数，比固定 $32$ 次更省。 利用 `n & (n - 1)` 消除 `n` 中最后一位 1 这一特点，优化过程：
# 时间 O(b)，b 为整数一位的个数，32 位 int 中 b<=32；辅助空间 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0191.Number%20of%201%20Bits/README.md
class SolutionV1:
    def hammingWeight(self, n: int) -> int:
        ans = 0
        while n:
            # 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
            n &= n - 1
            ans += 1
        return ans

# 解法 2 · lowbit
# 方法一用 $n\mathbin{\&}(n-1)$。 $lowbit=n\mathbin{\&}-n$ 同样取出最低的 $1$，减去它再循环，语义等价，便于和树状数组那套位运算对应。 `x -= (x & -x)` 可以消除二进制形式的最后一位 1。 同 剑指 Offer 15. 二进制中 1 的个数
# 时间 O(b)，b 为整数一位的个数，32 位 int 中 b<=32；辅助空间 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0191.Number%20of%201%20Bits/README.md
class SolutionV2:
    def hammingWeight(self, n: int) -> int:
        ans = 0
        while n:
            n -= n & -n
            # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return ans

# 解法 3 · Bit Mask - I
# We are asked to count how many `1` bits are present in the binary representation of an integer `n`. This value is also known as the Hamming Weight or population count. A straightforward way to do this is to: - check each bit position one by one - see whether that bit is set (`1`) or not (`0`) Since integers are typically represented using 32 bits, we can safely check all 32 bit positions. At each position: - create a mask w…
# 时间: O(1) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-one-bits.md
class SolutionV3:
    def hammingWeight(self, n: int) -> int:
        res = 0
        for i in range(32):
            # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
            if (1 << i) & n:
                res += 1
        return res

Solution = SolutionV1
