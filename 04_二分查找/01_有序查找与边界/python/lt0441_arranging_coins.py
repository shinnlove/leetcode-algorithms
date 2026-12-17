# LeetCode 441 · 排列硬币 / Arranging Coins · Easy
# 配套笔记  ../LT_0441_二分查找_排列硬币.md
# 二分满足三角数约束的最大行数。
# 手算样例 1（参数列表 → 参考结果）  [5] → 2
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #481
# https://leetcode.cn/problems/arranging-coins/
# 数学推导、二分查找、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0441.Arranging%20Coins/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arranging-coins.md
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

# 解法 1 · 数学推导
# 第 $x$ 行用 $x$ 枚硬币，完整行数满足 $x(x+1)/2≤ n$。枚举 $x$ 是线性的， $n$ 可达 $2^{31}-1$。 解不等式得到 $x≤ \sqrt{2}\,\sqrt{n+1/8}-1/2$，直接取整。把 $2n$ 拆成 $\sqrt{2}\sqrt{n+1/8}$，减轻中间溢出。 闭式一次求值，代价为常数次浮点运算。 $(1 + x) × x / 2 ≤ n$，求解 $x$。 $(x + 1/2)^2 ≤ 2n + 1/4$，即 $x ≤ \sqrt{2n + 1/4} - 1/2$。 由于 $2n$ 可能溢出，故转换为 $x ≤ \sqrt{2} × \sqrt{n + 1/8} - 1/2$。
# 时间 O(1)，空间 O(1)，使用 double 数学公式，须注意取整误差。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0441.Arranging%20Coins/README.md
class SolutionV1:
    def arrangeCoins(self, n: int) -> int:
        return int(math.sqrt(2) * math.sqrt(n + 0.125) - 0.5)

# 解法 2 · 二分查找
# 方法一依赖浮点开方，极大 $n$ 时精度可能偏差。对行数二分：判断 $mid(mid+1)/2≤ n$，上取整更新左界，只用整数运算。 二分能完整排出的行数 k，判断 k(k+1)/2 是否不超过 n。使用 long 计算乘积，取满足条件的最大 k；不能将最后的部分行计入。
# 时间 O(log n)，空间 O(1)，三角数计算使用 long。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0441.Arranging%20Coins/README.md
class SolutionV2:
    def arrangeCoins(self, n: int) -> int:
        left, right = 1, n
        while left < right:
            # 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right + 1) >> 1
            if (1 + mid) * mid // 2 <= n:
                left = mid
            else:
                right = mid - 1
        return left

# 解法 3 · 位运算
# We can build the answer bit by bit, from the most significant bit down. For each bit position, we tentatively set it and check if the resulting number of rows is valid. If valid, we keep the bit; otherwise, we clear it. Since `n` fits in 32 bits and `k` is roughly `sqrt(n)`, we only need about 16 bits to represent the answer.
# 时间: O(1) since we iterate 15 times. 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arranging-coins.md
class SolutionV3:
    def arrangeCoins(self, n: int) -> int:
        mask = 1 << 15
        rows = 0
        # 边界自测  令 mask 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while mask > 0:
            rows |= mask
            coins = rows * (rows + 1) // 2
            if coins > n:
                rows ^= mask
            mask >>= 1
        return rows

Solution = SolutionV1
