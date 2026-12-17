# LeetCode 1901 · 寻找峰值 II / Find a Peak Element II · Medium
# 配套笔记  ../LT_1901_二分查找_寻找峰值_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,4],[3,2]]] → [0,1]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #534
# https://leetcode.cn/problems/find-a-peak-element-ii/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1901.Find%20a%20Peak%20Element%20II/README.md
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

# 解法 1 · 二分查找
# 逐格比较四邻可在 $O(mn)$ 内找出峰值，但题目要求 $O(n log m)$ 或 $O(m log n)$，全表扫描不满足时间限制。 若只看某一行的最大值 $mat[i][j]$，其与下一行使该列单调上升或下降，峰值必落在对应的半侧：向上则上半部分必有峰，向下则下半部分必有峰。反证可知，若该半侧无峰，边界处的行最大值将与外围 $-1$ 矛盾。 因此对行下标二分，每次在中行求最大值列 $j$，再与 $mat[mid+1][j]$ 比较以收缩区间。行数按对数收缩，每步扫描一列宽为 $n$ 的行，总时间为 $O(n log m)$。 记 $m$ 和 $n$ 分别为矩阵的行数和列数。 我们考虑第 $i$ 行的最大值，不妨将其下标记为 $j$。 如果 $mat[i][j] \gt mat[i + 1][j]$，那么第 $[0,..i]$ 行中必然存在一个峰值，我们只需要在第 $[0,..i]$ 行中找到最大值即可。
# 题目要求我们寻找峰值，并且时间复杂度为 O(m log n) 或 O(n log m)，那么我们可以考虑使用二分查找。 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 m 和 n 分别为矩阵的行数和列数。二分查找的时间复杂度为 O(log m)，每次二分查找时，我们需要遍历第 mid 行的所有元素，时间复杂度为 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1901.Find%20a%20Peak%20Element%20II/README.md
class SolutionV1:
    def findPeakGrid(self, mat: list[list[int]]) -> list[int]:
        l, r = 0, len(mat) - 1
        while l < r:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r) >> 1
            j = mat[mid].index(max(mat[mid]))
            if mat[mid][j] > mat[mid + 1][j]:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1
        return [l, mat[l].index(max(mat[l]))]

Solution = SolutionV1
