# LeetCode 3715 · 完全平方数的祖先个数总和 / Sum of Perfect Square Ancestors · Hard
# 配套笔记  ../LT_3715_二叉树与多叉树_完全平方数的祖先个数总和.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2]],[2,8,2]] → 3
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1834
# https://leetcode.cn/problems/sum-of-perfect-square-ancestors/
# 平方自由核与路径计数、DFS、哈希计数
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-perfect-square-ancestors.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/471/d/README.md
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

# 解法 1 · 平方自由核与路径计数
# 两个数乘积为完全平方数，当且仅当只保留奇数次幂后的核相同。进入节点时查询当前祖先路径，退出时撤销该核。
# 设 M=max(nums)，筛与分解 O(M log log M + n log M)，遍历 O(n)，辅助 O(M+n)。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-perfect-square-ancestors.cpp
# Time:  precompute: O(r)
#        runtime:    O(nlogx)
# Space: O(r + n)

import collections


def linear_sieve_of_eratosthenesV1(n):  # Time: O(n), Space: O(n)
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


MAX_NUMSV1 = 10**5
SPFV1 = linear_sieve_of_eratosthenesV1(MAX_NUMSV1)

# number theory, iterative dfs, freq table
class SolutionV1(object):
    def sumOfAncestors(self, n, edges, nums):
        """
        :type n: int
        :type edges: List[List[int]]
        :type nums: List[int]
        :rtype: int
        """
        def prime_factors(x):
            result = 1
            while x != 1:
                if result%SPFV1[x] == 0:
                    result //= SPFV1[x]
                else:
                    result *= SPFV1[x]
                x //= SPFV1[x]
            return result

        def iter_dfs():
            result = 0
            stk = [(1, (0, -1))]
            while stk:
                step, args = stk.pop()
                if step == 1:
                    u, p = args
                    x = prime_factors(nums[u])
                    result += cnt[x]
                    cnt[x] += 1
                    stk.append((3, (x,)))
                    stk.append((2, (u, p, 0)))
                elif step == 2:
                    u, p, i = args
                    if i == len(adj[u]):
                        continue
                    stk.append((2, (u, p, i+1)))
                    v = adj[u][i]
                    if v == p:
                        continue
                    stk.append((1, (v, u)))
                elif step == 3:
                    x = args[0]
                    cnt[x] -= 1
            return result

        adj = [[] for _ in range(n)]
        for u, v in edges:
            # 样例 1 中的一步  v=1, adj[0]=[], u=0 → adj[0]=[1]。
            adj[u].append(v)
            adj[v].append(u)
        cnt = collections.defaultdict(int)
        return iter_dfs()


# Time:  precompute: O(r)
#        runtime:    O(nlogx)
# Space: O(r + n)
import collections


# number theory, dfs, freq table

# 解法 2 · DFS、哈希计数
# 以 dfs(y, x) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 定义 $e_p(n)$ 为 $n$ 的质因子分解中质数 $p$ 的指数。 对于 $x· y = k^2$，我们有 $$ e_p(x) + e_p(y) = e_p(k^2) = 2· e_p(k) $$ 所以 $e_p(x) + e_p(y)$ 是偶数，由于只有奇+奇=偶或者偶+偶=偶，所以 $e_p(x)$ 和 $e_p(y)$ 的奇偶性相同，即 $$ e_p(x)\bmod 2 = e_p(y)\bmod 2 $$ 根据这一等式，定义无平方因子核 $\text{core}(n)$ 为 $n$ 除去完全平方因子后的剩余结果。 例如 $\text{core}(8)=8/4=2,\ \text{core}(12)=12/4=3, \text{core}(25)=25/25=1, \text{core}(5)=5/1=5$。
# 时间复杂度：O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/471/d/README.md
MXV2 = 100_001
coreV2 = [0] * MXV2
for i in range(1, MXV2):
    if coreV2[i] == 0:
        for j in range(1, isqrt(MXV2 // i) + 1):
            coreV2[i * j * j] = i

class SolutionV2:
    def sumOfAncestors(self, n: int, edges: List[List[int]], nums: List[int]) -> int:
        g = [[] for _ in range(n)]
        for x, y in edges:
            g[x].append(y)
            g[y].append(x)

        cnt = defaultdict(int)
        ans = 0

        def dfs(x: int, fa: int) -> None:
            nonlocal ans
            c = coreV2[nums[x]]
            # 本题 x 的祖先不包括 x 自己
            ans += cnt[c]
            cnt[c] += 1
            for y in g[x]:
                if y != fa:
                    dfs(y, x)
            cnt[c] -= 1  # 恢复现场

        dfs(0, -1)
        return ans

Solution = SolutionV1
