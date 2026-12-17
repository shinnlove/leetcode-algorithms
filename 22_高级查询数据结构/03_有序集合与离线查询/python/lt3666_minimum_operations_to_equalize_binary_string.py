# LeetCode 3666 · 使二进制字符串全为 1 的最少操作次数 / Minimum Operations to Equalize Binary String · Hard
# 配套笔记  ../LT_3666_高级查询数据结构_使二进制字符串全为_1_的最少操作次数.md
# 手算样例 1（参数列表 → 参考结果）  ["110",1] → 1
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1502
# https://leetcode.cn/problems/minimum-operations-to-equalize-binary-string/
# BFS + 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3666.Minimum%20Operations%20to%20Equalize%20Binary%20String/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · BFS + 有序集合
# 一次翻转恰好 $k$ 个位置，目标是全 $1$。状态可用「当前 $0$ 的个数」表示，因为具体哪些位为 $0$ 不影响可翻转范围。 从 $cur$ 个 $0$ 出发，可翻 $x$ 个 $0$（其余翻 $1$），新的 $0$ 个数为 $cur+k-2x$，且 $x$ 落在 $[max(k-n+cur,0),min(cur,k)]$。到达的 $0$ 个数构成一段同奇偶区间。 按奇偶分两个有序集合存放尚未访问的计数。BFS 弹出 $cur$，把 $[l,r]$ 内同奇偶的值全部入队并删除。到达 $0$ 的层数即为最少操作；集合空则无解。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 O(n) 是 BFS 过程中可能访问的状态数量，而 O(log n) 是在有序集合中插入和删除元素的时间复杂度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3666.Minimum%20Operations%20to%20Equalize%20Binary%20String/README.md
class SolutionV1:
    def minOperations(self, s: str, k: int) -> int:
        n = len(s)
        ts = [SortedSet() for _ in range(2)]
        for i in range(n + 1):
            # 1. 样例 1 中的一步  i=0, ts[0]=set() → ts[0]={0}。
            ts[i % 2].add(i)
        cnt0 = s.count('0')
        ts[cnt0 % 2].remove(cnt0)
        q = deque([cnt0])
        ans = 0
        while q:
            for _ in range(len(q)):
                cur = q.popleft()
                if cur == 0:
                    return ans
                l = cur + k - 2 * min(cur, k)
                r = cur + k - 2 * max(k - n + cur, 0)
                t = ts[l % 2]
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                j = t.bisect_left(l)
                while j < len(t) and t[j] <= r:
                    q.append(t[j])
                    t.remove(t[j])
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return -1

Solution = SolutionV1



# 解法 2 · 数学
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-equalize-binary-string.cpp
# Time:  O(n)
# Space: O(1)

# math
class SolutionV2(object):
    def minOperations(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        def ceil_divide(a, b):
            return (a+b-1)//b

        zero = s.count('0')
        if len(s) == k:
            return 0 if zero == 0 else 1 if zero == len(s) else -1
        result = float("inf")
        if (k&1) == (zero&1):
            i = max(ceil_divide(zero, k), ceil_divide(len(s)-zero, len(s)-k))
            if (i&1) == 0:
                i += 1
            # result 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
            result = min(result, i)
        if (zero&1) == 0:
            i = max(ceil_divide(zero, k), ceil_divide(zero, len(s)-k))
            if (i&1) == 1:
                i += 1
            result = min(result, i)
        return result if result != float("inf") else -1


