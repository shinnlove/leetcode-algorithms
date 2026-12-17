# LeetCode 1625 · 执行操作后字典序最小的字符串 / Lexicographically Smallest String After Applying Operations · Medium
# 配套笔记  ../LT_1625_图与网格搜索_执行操作后字典序最小的字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["5525",9,2] → "2050"
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1840
# https://leetcode.cn/problems/lexicographically-smallest-string-after-applying-operations/
# BFS、枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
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
# 累加与轮转可反复施加，状态图的每个结点至多两条出边。字符串长度不超过 $100$ 且仅含数字，可达状态远小于 $10^{100}$，可用 BFS 穷尽。 从 $s$ 出发，对奇数位统一加 $a$（模 $10$）以及右旋 $b$ 位，用集合去重，遍历中维护字典序最小串。
# 时间复杂度 O(10^2 n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
class SolutionV1:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        # 1. 样例 1 中的一步  s="5525" → q=["5525"]。
        q = deque([s])
        vis = {s}
        ans = s
        while q:
            s = q.popleft()
            # 2. 边界自测  令 ans 恰好等于 s，不会进入这一分支。若改变比较符号，最小反例是什么？
            if ans > s:
                ans = s
            t1 = ''.join(
                [str((int(c) + a) % 10) if i & 1 else c for i, c in enumerate(s)]
            )
            t2 = s[-b:] + s[:-b]
            for t in (t1, t2):
                if t not in vis:
                    vis.add(t)
                    q.append(t)
        return ans

# 解法 2 · 枚举
# 方法一按图搜索，队列与哈希有额外开销。累加周期为 $10$，轮转周期不超过 $n$，且 $b$ 为偶数时累加只影响奇数位。 因此先枚举至多 $n$ 次轮转，再对奇数位枚举 $10$ 次累加；若 $b$ 为奇数，偶数位也可累加，再套一层 $10$ 次枚举，直接取最小串。
# 时间复杂度 O(10^2 n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
class SolutionV2:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        ans = s
        n = len(s)
        s = list(s)
        for _ in range(n):
            s = s[-b:] + s[:-b]
            for j in range(10):
                for k in range(1, n, 2):
                    s[k] = str((int(s[k]) + a) % 10)
                if b & 1:
                    for p in range(10):
                        for k in range(0, n, 2):
                            s[k] = str((int(s[k]) + a) % 10)
                        t = ''.join(s)
                        # 边界自测  令 ans 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if ans > t:
                            ans = t
                else:
                    t = ''.join(s)
                    if ans > t:
                        ans = t
        return ans

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(100 * n^2) = O(n^2)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-string-after-applying-operations.cpp
# Time:  O(100 * n^2) = O(n^2)
# Space: O(1)

class SolutionV3(object):
    def findLexSmallestString(self, s, a, b):
        """
        :type s: str
        :type a: int
        :type b: int
        :rtype: str
        """
        def less(s, i, j):
            for k in range(len(s)):
                if s[(k+i)%len(s)] != s[(k+j)%len(s)]:
                    return s[(k+i)%len(s)] < s[(k+j)%len(s)]
            return False

        s = list(s)
        result = s[:]
        even = [False]*10
        while not even[int(s[0])]:  # at most O(10) times
            even[int(s[0])] = True
            odd = [False]*10
            while not odd[int(s[1])]:  # at most O(10) times
                odd[int(s[1])] = True
                best_rotate = 0
                lookup = [False]*len(s)
                i = b
                while not lookup[i]:  # find best rotation, at most O(n) times
                    lookup[i] = True
                    if less(s, i, best_rotate):  # O(n) time
                        best_rotate = i
                    i = (i+b)%len(s)
                # result 是滚动维护的历史最小值。新候选 s[best_rotate:] + s[:best_rotate] 不能改进时保留原值。
                result = min(result, s[best_rotate:] + s[:best_rotate])
                for k in range(1, len(s), 2):  # flip odd index
                    s[k] = str((int(s[k])+a) % 10)
            if b%2:  # if rotate length is odd, even index could be also flipped
                for k in range(0, len(s), 2):  # flip even index
                    s[k] = str((int(s[k])+a) % 10)
        return "".join(result)


# Time:  O(100 * n^2), at most O(100n) strings and each compare costs O(n)
# Space: O(n^2)
import collections


