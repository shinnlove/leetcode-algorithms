# LeetCode 119 · 杨辉三角 II / Pascal's Triangle II · Easy
# 配套笔记  ../LT_0119_动态规划_杨辉三角_II.md
# 只保留一行时必须从右往左更新。
# 手算样例 1（参数列表 → 参考结果）  [3] → [1,3,3,1]
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #465
# https://leetcode.cn/problems/pascals-triangle-ii/
# 递推、动态规划 (自顶向下)、动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0119.Pascal%27s%20Triangle%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pascals-triangle-ii.md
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

# 解法 1 · 递推
# 只要第 $r$ 行，不必保存整个三角形。进阶还要求 $O(r)$ 空间。从后往前把 $f[j]$ 累加 $f[j-1]$，右侧已是新行、左侧仍是旧行，一行数组即可滚动到 $rowIndex$。 我们创建一个长度为 $rowIndex + 1$ 的数组 $f$，初始时所有元素均为 $1$。 接下来，我们从第 $2$ 行开始，从后往前计算当前行的第 $j$ 个元素的值 $f[j] = f[j] + f[j - 1]$，其中 $j \in [1, i - 1]$。 最后返回 $f$ 即可。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是给定的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0119.Pascal%27s%20Triangle%20II/README.md
class SolutionV1:
    def getRow(self, rowIndex: int) -> list[int]:
        # 样例 1 中的一步  rowIndex=3 → f=[1,1,1,1]。
        f = [1] * (rowIndex + 1)
        for i in range(2, rowIndex + 1):
            for j in range(i - 1, 0, -1):
                f[j] += f[j - 1]
        return f

# 解法 2 · 动态规划 (自顶向下)
# To get row `n`, we need row `n - 1` first. Each row depends on the previous one, with interior elements being the sum of two adjacent elements from above. Recursion naturally models this dependency: we compute the previous row, then build the current row from it.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pascals-triangle-ii.md
class SolutionV2:
    def getRow(self, rowIndex: int) -> List[int]:
        if rowIndex == 0:
            return [1]

        curRow = [1]
        prevRow = self.getRow(rowIndex - 1)

        for i in range(1, rowIndex):
            curRow.append(prevRow[i - 1] + prevRow[i])

        curRow.append(1)
        return curRow

# 解法 3 · 动态规划 (自底向上)
# We build the entire triangle iteratively from row 0 up to the target row. Each row is constructed using values from the previous row. Though we store all rows, we only need the last one as our answer.
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pascals-triangle-ii.md
class SolutionV3:
    def getRow(self, rowIndex: int) -> List[int]:
        res = [[1] * (i + 1) for i in range(rowIndex + 1)]
        for i in range(2, rowIndex + 1):
            for j in range(1, i):
                res[i][j] = res[i - 1][j - 1] + res[i - 1][j]
        # 需要交出的状态是 res[rowIndex]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return res[rowIndex]

Solution = SolutionV1
