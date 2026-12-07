# LeetCode 1105 · 填充书架 / Filling Bookcase Shelves · Medium
# 11_动态规划 / 01_线性递推 · 全局 #1440
# https://leetcode.cn/problems/filling-bookcase-shelves/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1105.Filling%20Bookcase%20Shelves/README.md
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

# 解法 1 · 动态规划
# 每本书可单独开一层，或与前面若干本同层，决策随层划分指数增长。 $n≤ 1000$，可用 $O(n^2)$ 动态规划。 令 $f[i]$ 为摆放前 $i$ 本书的最小总高度。最后一层以 $books[i-1]$ 结尾，自后向前扩张同层书籍并累加宽度，一旦超过 $shelfWidth$ 即可停止；层高取这些书的最大高度，再接上 $f[j-1]$。从后往前枚举同时保证宽度单调增加。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 books 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1105.Filling%20Bookcase%20Shelves/README.md
class SolutionV1:
    def minHeightShelves(self, books: list[list[int]], shelfWidth: int) -> int:
        n = len(books)
        f = [0] * (n + 1)
        for i, (w, h) in enumerate(books, 1):
            f[i] = f[i - 1] + h
            for j in range(i - 1, 0, -1):
                w += books[j - 1][0]
                if w > shelfWidth:
                    break
                h = max(h, books[j - 1][1])
                f[i] = min(f[i], f[j - 1] + h)
        return f[n]

Solution = SolutionV1
