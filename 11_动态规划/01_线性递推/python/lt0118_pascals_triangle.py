# LeetCode 118 · 杨辉三角 / Pascal's Triangle · Easy
# 配套笔记  ../LT_0118_动态规划_杨辉三角.md
# 生成杨辉三角所有行。
# 手算样例 1（参数列表 → 参考结果）  [5] → [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #132
# https://leetcode.cn/problems/pascals-triangle/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0118.Pascal%27s%20Triangle/README.md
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
# 第 $i$ 行由上一行相邻两项相加得到，两端为 $1$。 $numRows≤ 30$，按行模拟即可。每一行只依赖上一行，依次生成并保存。 我们先创建一个答案数组 $f$，然后将 $f$ 的第一行元素设为 $[1]$。接下来，我们从第二行开始，每一行的开头和结尾元素都是 $1$，其它 $f[i][j] = f[i - 1][j - 1] + f[i - 1][j]$。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为给定的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0118.Pascal%27s%20Triangle/README.md
class SolutionV1:
    def generate(self, numRows: int) -> list[list[int]]:
        f = [[1]]
        for i in range(numRows - 1):
            # 样例 1 中的一步  f[-1]=[1] → g=[1,1]。
            g = [1] + [a + b for a, b in pairwise(f[-1])] + [1]
            f.append(g)
        return f

Solution = SolutionV1
