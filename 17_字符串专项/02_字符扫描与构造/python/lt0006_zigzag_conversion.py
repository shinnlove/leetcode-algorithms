# LeetCode 6 · Z 字形变换 / Zigzag Conversion · Medium
# 配套笔记  ../LT_0006_字符串专项_Z_字形变换.md
# 按行上下折返模拟字符归属。
# 手算样例 1（参数列表 → 参考结果）  ["PAYPALISHIRING",3] → "PAHNAPLSIIGYIR"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #149
# https://leetcode.cn/problems/zigzag-conversion/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0006.Zigzag%20Conversion/README.md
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
# 按照 Z 字形将字符填入网格再按行读出，时间与空间均为线性。 $n ≤ 10^3$ 可以接受，然而网格中多数位置为空，列这一维并不出现在最终输出中。 决定答案的只有每个字符所在的行，以及同一行内的相对顺序。行号沿 $0,1,\ldots,numRows-1$ 往复变化，到达顶端或底端后改变方向。 为此只需维护 $numRows$ 个列表，用方向变量 $k$ 在边界处取反。将 $k$ 的初值设为 $-1$，遇到第一行时立即翻转为向下。当 $numRows=1$ 时顶与底重合，应直接返回原串，否则会在同一行上反复转向。 我们用一个二维数组 $g$ 来模拟 Z 字形排列的过程，其中 $g[i][j]$ 表示第 $i$ 行第 $j$ 列的字符。初始时 $i = 0$，另外我们定义一个方向变量 $k$，初始时 $k = -1$，表示向上走。 我们从左到右遍历字符串 $s$，每次遍历到一个字符 $c$，将其追加到 $g[i]$ 中。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0006.Zigzag%20Conversion/README.md
class SolutionV1:
    def convert(self, s: str, numRows: int) -> str:
        if numRows == 1:
            return s
        # 样例 1 中的一步  numRows=3 → g=[[],[],[]]。
        g = [[] for _ in range(numRows)]
        i, k = 0, -1
        for c in s:
            g[i].append(c)
            if i == 0 or i == numRows - 1:
                k = -k
            i += k
        return ''.join(chain(*g))

Solution = SolutionV1
