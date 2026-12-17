# LeetCode 867 · 转置矩阵 / Transpose Matrix · Easy
# 配套笔记  ../LT_0867_矩阵与模拟_转置矩阵.md
# 只交换行列坐标，可返回新矩阵。
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [[1,4,7],[2,5,8],[3,6,9]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #452
# https://leetcode.cn/problems/transpose-matrix/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0867.Transpose%20Matrix/README.md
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
# 转置即行列互换。矩阵规模有限，按列取出再组成新行即可，无需原地交换。 对矩阵做 $zip$ 展开，每一列变成新的一行。 我们记矩阵 $matrix$ 的行数为 $m$，列数为 $n$。根据转置的定义，转置后的矩阵 $ans$ 的行数为 $n$，列数为 $m$。 对于 $ans$ 中的任意位置 $(i,j)$，其对应于矩阵 $matrix$ 中的位置 $(j,i)$。因此，我们遍历矩阵 $matrix$ 中的每个元素，将其转置到 $ans$ 中相应的位置。 遍历结束后，返回 $ans$ 即可。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵 matrix 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0867.Transpose%20Matrix/README.md
class SolutionV1:
    def transpose(self, matrix: list[list[int]]) -> list[list[int]]:
        return [list(row) for row in zip(*matrix)]

Solution = SolutionV1
