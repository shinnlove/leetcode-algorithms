# LeetCode 338 · 比特位计数 / Counting Bits · Easy
# 配套笔记  ../LT_0338_动态规划_比特位计数.md
# 用右移子问题或最低位消除递推每个数的位数。
# 手算样例 1（参数列表 → 参考结果）  [2] → [0,1,1]
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #218
# https://leetcode.cn/problems/counting-bits/
# 位运算、动态规划、位运算 (DP)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0338.Counting%20Bits/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/counting-bits.md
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
# 求 $0\ldots n$ 每个数的二进制 $1$ 的个数。对每个 $i$ 单独数位需 $O(log i)$。 $n$ 最大 $10^5$，线性带对数可过，但可再快。 直接对每个 $i$ 调用 `bit_count`（或反复 $lowbit$）即可得到答案数组。 我们直接枚举 $0 ≤ i ≤ n$ 中的每个数，对于每个数 $i$，我们用库函数或者 $lowbit$ 运算得到 $i$ 中二进制位 $1$ 的个数。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0338.Counting%20Bits/README.md
class SolutionV1:
    def countBits(self, n: int) -> list[int]:
        return [i.bit_count() for i in range(n + 1)]

# 解法 2 · 动态规划
# 方法一对每个数独立计数。 $i$ 去掉最低位 $1$ 后为 $i\&(i-1)$，其答案已知，故 $ans[i]=ans[i\&(i-1)]+1$。自小到大填表，总时间 $O(n)$。 我们定义一个长度为 $n+1$ 的答案数组 $ans$，初始时 $ans[0]=0$。 对于 $1 ≤ i ≤ n$，我们有 $ans[i] = ans[i \text{ and } (i-1)] + 1$。其中 $i \text{ and } (i-1)$ 表示将 $i$ 的二进制表示中的最低位 $1$ 变成 $0$ 之后的数，显然 $i \text{ and } (i-1) < i$，且 $ans[i \text{ and } (i-1)]$ 已经被计算出来了，我们就能以 $O(1)$ 的时间得到 $ans[i]$。
# 时间复杂度 O(n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0338.Counting%20Bits/README.md
class SolutionV2:
    def countBits(self, n: int) -> list[int]:
        ans = [0] * (n + 1)
        for i in range(1, n + 1):
            ans[i] = ans[i & (i - 1)] + 1
        return ans

# 解法 3 · 位运算 (DP)
# 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# We want to compute the number of set bits (`1`s) for all numbers from `0` to `n` efficiently. A key observation from binary representation is: - Numbers repeat their bit patterns every time we reach a power of two - When a number is a power of two, it has exactly one `1` bit - Any number `i` can be written as: `i = highestPowerOfTwo ≤ i + remainder` So, the number of set bits in `i` is: > 1 (for the highest power of two) + …
# 时间: O(n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/counting-bits.md
class SolutionV3:
    def countBits(self, n: int) -> List[int]:
        dp = [0] * (n + 1)
        offset = 1

        for i in range(1, n + 1):
            if offset * 2 == i:
                offset = i
            dp[i] = 1 + dp[i - offset]
        return dp

Solution = SolutionV1
