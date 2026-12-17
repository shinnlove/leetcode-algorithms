# LeetCode 835 · 图像重叠 / Image Overlap · Medium
# 配套笔记  ../LT_0835_矩阵与模拟_图像重叠.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[0,1,0],[0,1,0]],[[0,0,0],[0,1,1],[0,0,1]]] → 3
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #610
# https://leetcode.cn/problems/image-overlap/
# 枚举、暴力枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0835.Image%20Overlap/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/84/c/835.md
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

# 解法 1 · 枚举
# 将 $img1$ 平移后与 $img2$ 重叠的 $1$ 的个数取最大。 $n≤ 30$，枚举平移量再逐格比较可行，但可改为只枚举两图中 $1$ 的点对。 一对 $1$ 决定一个平移向量，用计数器统计每个向量出现次数，最大值即最大重叠。全零时计数器为空，返回 $0$。 我们可以枚举 $img1$ 和 $img2$ 的每个 $1$ 的位置，分别记为 $(i, j)$ 和 $(h, k)$。然后我们计算得到偏移量 $(i - h, j - k)$，记为 $(dx, dy)$，用哈希表 $cnt$ 记录每个偏移量出现的次数。最后我们遍历哈希表 $cnt$，找到出现次数最多的偏移量，即为答案。
# 时间复杂度 O(n^4)，空间复杂度 O(n^2)。其中 n 是 img1 的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0835.Image%20Overlap/README.md
class SolutionV1:
    def largestOverlap(self, img1: list[list[int]], img2: list[list[int]]) -> int:
        n = len(img1)
        cnt = Counter()
        for i in range(n):
            for j in range(n):
                if img1[i][j]:
                    for h in range(n):
                        for k in range(n):
                            if img2[h][k]:
                                cnt[(i - h, j - k)] += 1
        return max(cnt.values()) if cnt else 0

# 解法 2 · 暴力枚举
# 为方便描述，把 $img_1$ 简记为 $A$，把 $img_2$ 简记为 $B$。 如果把 $A$ 向下移动 $x$ 个单位，向右移动 $y$ 个单位（向上/向左则 $x,y$ 为负），那么 $A_{i,j}$ 对应着 $B_{i+x,\,j+y}$。例如，把 $A$ 向下移动 $1$ 个单位，向右移动 $1$ 个单位，那么 $A_{0,0}$ 对应 $B_{1,1}$。
# 时间复杂度：O(n^4)，其中 n 是 img_i 的行数和列数。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/84/c/835.md
class SolutionV2:
    def largestOverlap(self, img1: List[List[int]], img2: List[List[int]]) -> int:
        n = len(img1)
        ans = 0
        for dx in range(1 - n, n):
            for dy in range(1 - n, n):
                cnt1 = 0
                for i in range(max(-dx, 0), min(n - dx, n)):
                    for j in range(max(-dy, 0), min(n - dy, n)):
                        # 两个数都是 1，才能让 cnt1 增加 1
                        cnt1 += img1[i][j] * img2[i + dx][j + dy]
                # ans 是滚动维护的历史最大值。新候选 cnt1 不能改进时保留原值。
                ans = max(ans, cnt1)
        return ans

Solution = SolutionV1
