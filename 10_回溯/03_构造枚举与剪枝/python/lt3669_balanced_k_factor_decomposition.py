# LeetCode 3669 · K 因数分解 / Balanced K-Factor Decomposition · Medium
# 配套笔记  ../LT_3669_回溯_K_因数分解.md
# 手算样例 1（参数列表 → 参考结果）  [100,2] → [10,10]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1937
# https://leetcode.cn/problems/balanced-k-factor-decomposition/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3669.Balanced%20K-Factor%20Decomposition/README.md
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

# 解法 1 · DFS
# 把 $n$ 拆成 $k$ 个正因数之积，使最大数与最小数之差最小。 $k≤ 5$、 $n≤ 10^5$，可预处理每个数的因数表后搜索。 $dfs(i,x,mi,mx)$ 表示还要选 $i$ 个数、当前剩余为 $x$。枚举 $x$ 的因数 $y$ 写入路径，递归 $x/y$。 当 $i=0$ 时用最后的 $x$ 更新极差。记录极差最小的一条路径。因数预筛使每个剩余值的分支为 $O(\sigma(x))$。
# 设 D 为正约数个数、K 为拆分份数。枚举约数并回溯，保守 O(√n+K·D^K) 时间，因数表与搜索路径 O(D+K)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3669.Balanced%20K-Factor%20Decomposition/README.md
mxV1 = 10**5 + 1
gV1 = [[] for _ in range(mxV1)]
for i in range(1, mxV1):
    for j in range(i, mxV1, i):
        gV1[j].append(i)


class SolutionV1:
    def minDifference(self, n: int, k: int) -> list[int]:
        def dfs(i: int, x: int, mi: int, mxV1: int):
            if i == 0:
                nonlocal cur, ans
                d = max(mxV1, x) - min(mi, x)
                if d < cur:
                    cur = d
                    path[i] = x
                    # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                    ans = path[:]
                return
            for y in gV1[x]:
                path[i] = y
                dfs(i - 1, x // y, min(mi, y), max(mxV1, y))

        ans = None
        # 2. 样例 1 中的一步  k=2 → path=[0,0]。
        path = [0] * k
        cur = inf
        dfs(k - 1, n, inf, 0)
        return ans

Solution = SolutionV1



# 解法 2 · 二分查找、回溯
# 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/balanced-k-factor-decomposition.cpp
# Time:  precompute: O(rlogr)
#        runtime:    O(k * (logn)^(k - 1))
# Space: O(rlogr)

import bisect


# backtracking, number theory
def factorsV2(n):
    result = [[] for _ in range(n+1)]
    for i in range(1, n+1):
        for j in range(i, n+1, i):
            result[j].append(i)
    return result


MAX_NV2 = 10**5
FACTORSV2 = factorsV2(MAX_NV2)
class SolutionV2(object):
    def minDifference(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: List[int]
        """
        def backtracking(remain):
            start = curr[-1] if curr else 1
            if len(curr) == k-1 and remain >= start:
                curr.append(remain)
                if not result or result[-1]-result[0] > curr[-1]-curr[0]:
                    result[:] = curr
                # 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                curr.pop()
                return
            factorsV2 = FACTORSV2[remain]
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            for i in range(bisect.bisect_left(factorsV2, start), len(factorsV2)):
                curr.append(factorsV2[i])
                backtracking(remain//factorsV2[i])
                curr.pop()
                    
        result, curr = [], []
        backtracking(n)
        return result    



# 解法 3 · 回溯, 数论
# 时间 O(k * (n^(1/2) * n^(1/4) * n^(1/8) * n^(1/6) + n^(1/2) * n^(1/4) * n^(1/8) + n^(1/2) * n^(1/4) + n^(1/2))) <= O(k^2 * n)，空间 O(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/balanced-k-factor-decomposition.cpp
import bisect
class SolutionV3(object):
    def minDifference(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: List[int]
        """
        def factors(n):
            for i in range(1, n+1):
                if i*i > n:
                    break
                if n%i:
                    continue
                yield i
                if n//i != i:
                    yield n//i

        def backtracking(remain):
            start = curr[-1] if curr else 1
            if len(curr) == k-1 and remain >= start:
                curr.append(remain)
                if not result or result[-1]-result[0] > curr[-1]-curr[0]:
                    result[:] = curr
                # 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                curr.pop()
                return
            for i in factors(remain):
                if i < start:
                    continue
                curr.append(i)
                backtracking(remain//i)
                curr.pop()
                    
        result, curr = [], []
        backtracking(n)
        return result


