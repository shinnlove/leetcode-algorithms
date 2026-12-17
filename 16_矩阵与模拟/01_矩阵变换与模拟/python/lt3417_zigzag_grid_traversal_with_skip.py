# LeetCode 3417 · 跳过交替单元格的之字形遍历 / Zigzag Grid Traversal With Skip · Easy
# 配套笔记  ../LT_3417_矩阵与模拟_跳过交替单元格的之字形遍历.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]]] → [1,4]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1677
# https://leetcode.cn/problems/zigzag-grid-traversal-with-skip/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3417.Zigzag%20Grid%20Traversal%20With%20Skip/README.md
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
# 网格至多 $50× 50$，按题面模拟走法即可。偶数行走从左到右，奇数行从右到左，并且沿途隔一个格子取一个。 若先生成完整之字形序列再下标取偶数位，需要额外数组；把「是否收取」做成沿途翻转的布尔量，可以在遍历时直接写入答案。 因此按行扫描，奇数行先就地反转，再用 $ok$ 交替决定是否加入。行间连续性由 $ok$ 跨行保持，无需记录全局下标。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是二维数组 grid 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3417.Zigzag%20Grid%20Traversal%20With%20Skip/README.md
class SolutionV1:
    def zigzagTraversal(self, grid: list[list[int]]) -> list[int]:
        ok = True
        ans = []
        for i, row in enumerate(grid):
            if i % 2:
                row.reverse()
            for x in row:
                if ok:
                    # 样例 1 中的一步  x=1, ans=[] → ans=[1]。
                    ans.append(x)
                ok = not ok
        return ans

Solution = SolutionV1
