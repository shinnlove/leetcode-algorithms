# LeetCode 1886 · 判断矩阵经轮转后是否一致 / Determine Whether Matrix Can Be Obtained By Rotation · Easy
# 配套笔记  ../LT_1886_矩阵与模拟_判断矩阵经轮转后是否一致.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]],[[1,0],[0,1]]] → true
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #786
# https://leetcode.cn/problems/determine-whether-matrix-can-be-obtained-by-rotation/
# 原地比较、直接比较
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1886.Determine%20Whether%20Matrix%20Can%20Be%20Obtained%20By%20Rotation/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/244/a/1886.md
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

# 解法 1 · 原地比较
# 判断 $mat$ 旋转 $0/90/180/270$ 度后是否能得到 $target$。可生成四份新矩阵再比较，但 $n≤ 10$，原地对照即可。 四种旋转把 $(i,j)$ 分别映到 $(i,j)$、 $(j,n-1-i)$、 $(n-1-i,n-1-j)$、 $(n-1-j,i)$。用四位掩码同时检验，某格不匹配则关掉对应位，全部关掉即可提前失败。 我们观察矩阵的轮转规律，发现对于矩阵中的元素 $mat[i][j]$，它在轮转 90 度后会出现在 $mat[j][n-1-i]$ 的位置，在轮转 180 度后会出现在 $mat[n-1-i][n-1-j]$ 的位置，在轮转 270 度后会出现在 $mat[n-1-j][i]$ 的位置。 因此，我们可以用一个整数 $ok$ 来记录当前轮转的状态，初始值为 `0b1111`，表示四种轮转状态都可能。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1886.Determine%20Whether%20Matrix%20Can%20Be%20Obtained%20By%20Rotation/README.md
class SolutionV1:
    def findRotation(self, mat: list[list[int]], target: list[list[int]]) -> bool:
        n = len(mat)
        ok = 0b1111
        for i in range(n):
            for j in range(n):
                if mat[i][j] != target[i][j]:
                    ok &= ~0b0001
                if mat[j][n - 1 - i] != target[i][j]:
                    ok &= ~0b0010
                if mat[n - 1 - i][n - 1 - j] != target[i][j]:
                    ok &= ~0b0100
                if mat[n - 1 - j][i] != target[i][j]:
                    ok &= ~0b1000
                if ok == 0:
                    return False
        return ok != 0

# 解法 2 · 直接比较
# - 时间复杂度：$O(n^2)$，其中 $n$ 是 $mat$ 的行数和列数。 - 空间复杂度：$O(1)$。 顺时针旋转 $90^\circ$ 后，位于 $(i,j)$ 的元素去哪了？ 根据 48 题 我的题解，结论如下： $$ (i,j)\xrightarrow{旋转\ 90^\circ} (j,n-1-i) \xrightarrow{旋转\ 90^\circ} (n-1-i,n-1-j) \xrightarrow{旋转\ 90^\circ} (n-1-j,i) $$ 所以对于 $mat[i][j]$，它需要比较四个位置上的值： - 旋转 $0$ 次：比较 $target[i][j]$。 - 旋转 $1$ 次：比较 $target[j][n-1-i]$。 - 旋转 $2$ 次：比较 $target[n-1-i][n-1-j]$。 - 旋转 $3$ 次：比较 $target[n-1-j][i]$。
# 时间复杂度：O(n^2)，其中 n 是 mat 的行数和列数。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/244/a/1886.md
class SolutionV2:
    def findRotation(self, mat: List[List[int]], target: List[List[int]]) -> bool:
        ok = (1 << 4) - 1  # ok = [True] * 4
        for i, row in enumerate(mat):
            for j, x in enumerate(row):
                if x != target[i][j]:
                    ok &= ~(1 << 0)  # ok[0] = False
                if x != target[j][-1 - i]:
                    ok &= ~(1 << 1)  # ok[1] = False
                if x != target[-1 - i][-1 - j]:
                    ok &= ~(1 << 2)  # ok[2] = False
                if x != target[-1 - j][i]:
                    ok &= ~(1 << 3)  # ok[3] = False
                if ok == 0:  # 所有的 ok[i] 都是 False
                    return False
        return True  # 至少有一个 ok[i] 是 True

Solution = SolutionV1



# 解法 3 · 先旋转再比较
# 枚举 $mat$ 旋转 $0,1,2,3$ 次，判断旋转后的 $mat$ 是否等于 $target$。 旋转方阵有原地算法，见 48. 旋转图像，我的题解。
# 时间复杂度：O(n^2)，其中 n 是 mat 的行数和列数。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/244/a/1886.md
class SolutionV3:
    # 48. 旋转图像
    def rotate(self, matrix: List[List[int]]) -> None:
        n = len(matrix)
        for i, row in enumerate(matrix):
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):  # 遍历对角线上方元素，做转置
                row[j], matrix[j][i] = matrix[j][i], row[j]
            row.reverse()  # 行翻转

    def findRotation(self, mat: List[List[int]], target: List[List[int]]) -> bool:
        for _ in range(4):
            if mat == target:
                return True
            self.rotate(mat)
        return False
