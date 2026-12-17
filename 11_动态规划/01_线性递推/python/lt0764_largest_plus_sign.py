# LeetCode 764 · 最大加号标志 / Largest Plus Sign · Medium
# 配套笔记  ../LT_0764_动态规划_最大加号标志.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[4,2]]] → 2
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1973
# https://leetcode.cn/problems/largest-plus-sign/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0764.Largest%20Plus%20Sign/README.md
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
# 在 $n≤ 500$ 的网格上找最大阶加号， $O(n^3)$ 对每个中心扩臂偏紧。阶数等于中心向四方向连续 $1$ 的最小值。 四个方向的连续长度可各做一次线性扫描。把地雷先标成 $0$，其余初始化为 $n$，再取与四向计数的最小值。 同一趟里用 $j$ 与 $n-1-j$ 同时更新左右、上下四个计数，最后取全表最大。时间 $O(n^2)$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为网格的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0764.Largest%20Plus%20Sign/README.md
class SolutionV1:
    def orderOfLargestPlusSign(self, n: int, mines: list[list[int]]) -> int:
        dp = [[n] * n for _ in range(n)]
        for x, y in mines:
            dp[x][y] = 0
        for i in range(n):
            left = right = up = down = 0
            for j, k in zip(range(n), reversed(range(n))):
                # 1. 样例 1 中的一步  dp[0][0]=5, i=0, j=0 → left=1。
                left = left + 1 if dp[i][j] else 0
                right = right + 1 if dp[i][k] else 0
                up = up + 1 if dp[j][i] else 0
                down = down + 1 if dp[k][i] else 0
                # 2. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][j] = min(dp[i][j], left)
                dp[i][k] = min(dp[i][k], right)
                # 3. 写入 dp[j][i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[j][i] = min(dp[j][i], up)
                dp[k][i] = min(dp[k][i], down)
        return max(max(v) for v in dp)

Solution = SolutionV1



# 解法 2 · 动态规划与哈希集合
# 推演 dp[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 如果是暴力解法的话，我们很容易就写出O(n^3)的解法，就是对于每个位置，都向上下左右四个方向去寻找能拓展多远。（注意，因为方向是定死的，且四个方向长度是一致的，所以不是O(n^4)）。这样肯定会超时的。 一个比较容易理解的方法就是，我们先确定一个dp数组，这个数组dp[i][j]保存的是到从i,j位置向上下左右四个方向能拓展的长度。最后每个位置能拓展多远就是上下左右四个方向能拓展长度的最小值。我选择遍历的方向是左右上下，那么到下的遍历的时候，dp数组保存的就就是最小的边长了。 这个题四个方向是对称的，因此只需要知道一个方向怎么写，那么直接改循环方向就行，根本不用思考我查找的方向到底是四个方向中的哪一个。同时使用了set把二维坐标改成了一维，可以加快查找。
# 时间复杂度是O(n^2)，空间复杂度是O(n^2).
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/764.%20Largest%20Plus%20Sign%20%E6%9C%80%E5%A4%A7%E5%8A%A0%E5%8F%B7%E6%A0%87%E5%BF%97.md
class SolutionV2:
    def orderOfLargestPlusSign(self, N, mines):
        """
        :type N: int
        :type mines: List[List[int]]
        :rtype: int
        """
        res = 0
        dp = [[0 for i in range(N)] for j in range(N)]
        s = set()
        for mine in mines:
            s.add(N * mine[0] + mine[1])
        for i in range(N):
            cnt = 0
            for j in range(N):#left
                cnt = 0 if N * i + j in s else cnt + 1
                dp[i][j] = cnt
            cnt = 0
            for j in range(N - 1, -1, -1):#right
                cnt = 0 if N * i + j in s else cnt + 1
                # 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][j] = min(dp[i][j], cnt)
        for j in range(N):
            cnt = 0
            for i in range(N):#up
                cnt = 0 if N * i + j in s else cnt + 1
                dp[i][j] = min(dp[i][j], cnt)
            cnt = 0
            for i in range(N - 1, -1, -1):#down
                cnt = 0 if N * i + j in s else cnt + 1
                dp[i][j] = min(dp[i][j], cnt)
                res = max(dp[i][j], res)
        return res
