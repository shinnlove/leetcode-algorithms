# LeetCode 397 · 整数替换 / Integer Replacement · Medium
# 配套笔记  ../LT_0397_动态规划_整数替换.md
# 手算样例 1（参数列表 → 参考结果）  [8] → 3
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #813
# https://leetcode.cn/problems/integer-replacement/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0397.Integer%20Replacement/README.md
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
# 偶则除 $2$，奇则加一或减一，求到 $1$ 的最少步。BFS 可行，但贪心按二进制更短。偶必右移；奇时若末两位为 $11$ 且不是 $3$，加一可消更多 $1$，否则减一。 $3$ 特判减一，避免加到 $4$ 再除两次多走。循环直到 $1$。
# 每几步至少消去一位二进制位，时间 O(log(n+1))，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0397.Integer%20Replacement/README.md
class SolutionV1:
    def integerReplacement(self, n: int) -> int:
        ans = 0
        while n != 1:
            if (n & 1) == 0:
                # 1. 样例 1 中的一步  n=8 → n=4。
                n >>= 1
            elif n != 3 and (n & 3) == 3:
                n += 1
            else:
                n -= 1
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return ans


Solution = SolutionV1
