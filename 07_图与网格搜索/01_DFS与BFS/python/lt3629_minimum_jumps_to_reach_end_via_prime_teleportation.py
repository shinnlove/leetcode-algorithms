# LeetCode 3629 · 通过质数传送到达终点的最少跳跃次数 / Minimum Jumps to Reach End via Prime Teleportation · Medium
# 配套笔记  ../LT_3629_图与网格搜索_通过质数传送到达终点的最少跳跃次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,4,6]] → 2
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #947
# https://leetcode.cn/problems/minimum-jumps-to-reach-end-via-prime-teleportation/
# 预处理 + BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3629.Minimum%20Jumps%20to%20Reach%20End%20via%20Prime%20Teleportation/README.md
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

# 解法 1 · 预处理 + BFS
# 从 $i$ 可走到相邻下标，或传送到所有满足 $p\mid nums[j]$ 的 $j$（ $p$ 为 $nums[i]$ 的质因子且 $p$ 为质数）。最短步数是无权图 BFS。 若每次按值扫描全数组， $n$ 与值域都会使边数爆炸。预处理每个数的质因子，按质数 $p$ 收集可被传送到的下标列表 $g[p]$。 BFS 扩展 $i\pm 1$ 以及 $g[nums[i]]$，并在首次使用后清空该列表，同一质数只扩展一次。到达 $n-1$ 的层数即为答案。 我们首先预处理出 $10^6$ 内的每个数的质因数列表，记录在 $factors$ 中。 然后我们构建一个图 $g$，对于每个下标 $i$ 和 $p \in factors[nums[i]]$，我们将 $i$ 加入 $g[p]$ 中。这样我们就得到了每个质数 $p$ 可以传送到的下标列表。 接下来我们使用广度优先搜索来求解最少跳跃次数。
# 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 是数组的长度，而 M 是数组中元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3629.Minimum%20Jumps%20to%20Reach%20End%20via%20Prime%20Teleportation/README.md
mxV1 = 10**6 + 1
factorsV1 = [[] for _ in range(mxV1)]
for i in range(2, mxV1):
    if not factorsV1[i]:
        for j in range(i, mxV1, i):
            factorsV1[j].append(i)


class SolutionV1:
    def minJumps(self, nums: list[int]) -> int:
        n = len(nums)
        g = defaultdict(list)
        for i, x in enumerate(nums):
            for p in factorsV1[x]:
                # 1. 样例 1 中的一步  i=1, g={}, p=2 → g[2]=[1]。
                g[p].append(i)
        ans = 0
        vis = [False] * n
        # 2. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0] = True
        q = [0]
        while 1:
            nq = []
            for i in q:
                if i == n - 1:
                    return ans
                idx = g[nums[i]]
                idx.append(i + 1)
                if i:
                    idx.append(i - 1)
                for j in idx:
                    if not vis[j]:
                        # 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = True
                        nq.append(j)
                idx.clear()
            q = nq
            # 4. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1

Solution = SolutionV1



# 解法 2 · 哈希计数
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-jumps-to-reach-end-via-prime-teleportation.cpp
# Time:  precompute: O(r)
#        runtime:    O(nlogr)
# Space: O(r + nlogr)

import collections


# number theory, bfs
def linear_sieve_of_eratosthenesV2(n):  # Time: O(n), Space: O(n)
    primes = []
    spf = [-1]*(n+1)  # the smallest prime factor
    for i in range(2, n+1):
        if spf[i] == -1:
            spf[i] = i
            primes.append(i)
        for p in primes:
            if i*p > n or p > spf[i]:
                break
            spf[i*p] = p
    return spf


MAX_NUMV2 = 10**6
SPFV2 = linear_sieve_of_eratosthenesV2(MAX_NUMV2)
class SolutionV2(object):
    def minJumps(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        adj = collections.defaultdict(list)
        for i, x in enumerate(nums):
            while x != 1:
                p = SPFV2[x]
                while x%p == 0:
                    x //= p
                adj[p].append(i)
        dist = [-1]*len(nums)
        dist[0] = 0
        q = [0]
        while q:
            new_q = []
            for i in q:
                if i == len(nums)-1:
                    return dist[-1]
                for di in (-1, +1):
                    ni = i+di
                    if 0 <= ni < len(nums) and dist[ni] == -1:
                        dist[ni] = dist[i]+1
                        new_q.append(ni)
                p = nums[i]
                if SPFV2[p] != p or p not in adj:
                    continue
                for ni in adj[p]:
                    if dist[ni] != -1:
                        continue
                    dist[ni] = dist[i]+1
                    new_q.append(ni)
                del adj[p]
            q = new_q
        return -1
