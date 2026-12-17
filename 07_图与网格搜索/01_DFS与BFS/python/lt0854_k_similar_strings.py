# LeetCode 854 · 相似度为 K 的字符串 / K-Similar Strings · Hard
# 配套笔记  ../LT_0854_图与网格搜索_相似度为_K_的字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["ab","ba"] → 1
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1403
# https://leetcode.cn/problems/k-similar-strings/
# BFS、A\* 算法（进阶）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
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

# 解法 1 · BFS
# 每次交换 $s1$ 中两个字符，使之变成 $s2$，求最少次数。二者为异位词且长度 $≤ 20$，字母种类很少，应把整串当状态做 BFS。 扩展时只交换「当前第一处不匹配」与后面某个能补上该位的字符，避免无用交换。层数即最少交换次数。
# 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
class SolutionV1:
    def kSimilarity(self, s1: str, s2: str) -> int:
        def next(s):
            i = 0
            while s[i] == s2[i]:
                i += 1
            res = []
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if s[j] == s2[i] and s[j] != s2[j]:
                    res.append(s2[: i + 1] + s[i + 1 : j] + s[i] + s[j + 1 :])
            return res

        # 2. 样例 1 中的一步  s1="ab" → q=["ab"]。
        q = deque([s1])
        vis = {s1}
        ans, n = 0, len(s1)
        while 1:
            # 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                s = q.popleft()
                if s == s2:
                    return ans
                for nxt in next(s):
                    if nxt not in vis:
                        vis.add(nxt)
                        q.append(nxt)
            # 4. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1

# 解法 2 · A\* 算法（进阶）
# 普通 BFS 按层扩展，未匹配位数的一半是可采纳启发：一次交换最多修正两位。用 $dist+h$ 优先出队。 邻居生成与方法一相同，松弛条件仍是边权 $1$。启发不会高估，最优性保持，错位较少的串会更早出队。
# 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
class SolutionV2:
    def kSimilarity(self, s1: str, s2: str) -> int:
        def f(s):
            cnt = sum(c != s2[i] for i, c in enumerate(s))
            return (cnt + 1) >> 1

        def next(s):
            i = 0
            while s[i] == s2[i]:
                i += 1
            res = []
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if s[j] == s2[i] and s[j] != s2[j]:
                    res.append(s2[: i + 1] + s[i + 1 : j] + s[i] + s[j + 1 :])
            return res

        q = [(f(s1), s1)]
        dist = {s1: 0}
        n = len(s1)
        while 1:
            _, s = heappop(q)
            if s == s2:
                return dist[s]
            for nxt in next(s):
                if nxt not in dist or dist[nxt] > dist[s] + 1:
                    dist[nxt] = dist[s] + 1
                    heappush(q, (dist[nxt] + f(nxt), nxt))

Solution = SolutionV1



# 解法 3 · 广度优先搜索、哈希集合
# 时间 O(n * n!/(c_a!*...*c_z!), n is the length of A, B,，空间 O(n * n!/(c_a!*...*c_z!)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/k-similar-strings.cpp
# Time:  O(n * n!/(c_a!*...*c_z!), n is the length of A, B,
#                                  c_a...c_z is the count of each alphabet,
#                                  n = sum(c_a...c_z)
# Space: O(n * n!/(c_a!*...*c_z!)

import collections


class SolutionV3(object):
    def kSimilarity(self, A, B):
        """
        :type A: str
        :type B: str
        :rtype: int
        """
        def neighbors(s, B):
            for i, c in enumerate(s):
                if c != B[i]:
                    break
            t = list(s)
            for j in range(i+1, len(s)):
                if t[j] == B[i]:
                    t[i], t[j] = t[j], t[i]
                    yield "".join(t)
                    t[j], t[i] = t[i], t[j]

        q = collections.deque([A])
        lookup = set()
        result = 0
        while q:
            for _ in range(len(q)):
                s = q.popleft()
                if s == B:
                    return result
                for t in neighbors(s, B):
                    if t not in lookup:
                        lookup.add(t)
                        q.append(t)
            result += 1

