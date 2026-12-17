# LeetCode 832 · 翻转图像 / Flipping an Image · Easy
# 配套笔记  ../LT_0832_双指针_翻转图像.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[1,0,1],[0,0,0]]] → [[1,0,0],[0,1,0],[1,1,1]]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #644
# https://leetcode.cn/problems/flipping-an-image/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0832.Flipping%20an%20Image/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/832.%20Flipping%20an%20Image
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

# 解法 1 · 双指针
# 每行先水平翻转再取反。 $n≤ 20$，可在原数组上用首尾双指针同时完成两步。 若两端相等，翻转后仍相等，取反使它们同时变号；若两端不等，翻转加取反恰好互换，无需改值。中间单独一格只取反。 我们可以遍历矩阵，对于遍历到的每一行 $row$，我们使用双指针 $i$ 和 $j$ 分别指向该行的首尾元素，如果 $row[i] = row[j]$，交换后两者的值仍然保持不变，因此，我们只需要对 $row[i]$ 和 $row[j]$ 进行异或反转即可，然后将 $i$ 和 $j$ 分别向中间移动一位，直到 $i ≥ j$。如果 $row[i] \neq row[j]$，此时交换后再反转两者的值，仍然保持不变，因此，可以不进行任何操作。 最后，如果 $i = j$，我们直接对 $row[i]$ 进行反转即可。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的行数或列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0832.Flipping%20an%20Image/README.md
class SolutionV1:
    def flipAndInvertImage(self, image: list[list[int]]) -> list[list[int]]:
        n = len(image)
        for row in image:
            i, j = 0, n - 1
            # 1. 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while i < j:
                if row[i] == row[j]:
                    row[i] ^= 1
                    # 2. 样例 1 中的一步  row[2]=0, j=2 → row[2]=1。
                    row[j] ^= 1
                i, j = i + 1, j - 1
            if i == j:
                row[i] ^= 1
        return image

# 解法 2 · 逐项维护状态
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/832.%20Flipping%20an%20Image
class SolutionV2:
  def flipAndInvertImage(self, A: list[list[int]]) -> list[list[int]]:
    n = len(A)

    for i in range(n):
      for j in range((n + 1) // 2):
        A[i][j], A[i][n - j - 1] = A[i][n - j - 1] ^ 1, A[i][j] ^ 1

    return A

Solution = SolutionV1



# 解法 3 · 二维状态表实现
# 直接计算的方式看起来更美观一些。先构造一个和A一样大小的结果数组，然后第i行第j列的结果等于1-A[N - 1 - j].
# 时间复杂度O(N)，空间复杂度O(1).超过98%.
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/832.%20Flipping%20an%20Image%20%E7%BF%BB%E8%BD%AC%E5%9B%BE%E5%83%8F.md
class SolutionV3:
    def flipAndInvertImage(self, A):
        """
        :type A: List[List[int]]
        :rtype: List[List[int]]
        """
        M, N = len(A), len(A[0])
        res = [[0] * N for _ in range(M)]
        for i in range(M):
            for j in range(N):
                res[i][j] = 1 - A[i][N - 1 - j]
        return res
