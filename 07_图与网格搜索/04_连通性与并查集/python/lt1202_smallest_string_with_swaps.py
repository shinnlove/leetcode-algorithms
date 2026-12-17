# LeetCode 1202 · 交换字符串中的元素 / Smallest String With Swaps · Medium
# 配套笔记  ../LT_1202_图与网格搜索_交换字符串中的元素.md
# 手算样例 1（参数列表 → 参考结果）  ["dcab",[[0,3],[1,2]]] → "bacd"
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1328
# https://leetcode.cn/problems/smallest-string-with-swaps/
# 并查集、DFS、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1202.Smallest%20String%20With%20Swaps/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/155/c/1202.md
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

# 解法 1 · 并查集
# 若对每次交换都尝试所有排列， $n$ 与 $pairs$ 均可达 $10^5$，搜索空间过大。 交换关系具有传递性：可交换的下标构成若干连通分量，分量内字符可任意重排。字典序最小串即在每个分量内把字符按升序填回原下标。 并查集维护下标连通性后，按根收集字符并逆序排序，再按位置依次弹出最小字符写回。并查集给出分量，排序给出该分量的最优填充顺序。
# 时间复杂度 O(n log n + m α(m))，空间复杂度 O(n)。其中 n 和 m 分别为字符串的长度和索引对的数量，而 α 为阿克曼函数的反函数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1202.Smallest%20String%20With%20Swaps/README.md
class SolutionV1:
    def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        n = len(s)
        # 2. 样例 1 中的一步  n=4 → p=[0,1,2,3]。
        p = list(range(n))
        for a, b in pairs:
            p[find(a)] = find(b)
        d = defaultdict(list)
        for i, c in enumerate(s):
            d[find(i)].append(c)
        for i in d.keys():
            d[i].sort(reverse=True)
        return "".join(d[find(i)].pop() for i in range(n))

# 解法 2 · DFS、排序
# 把下标 $0$ 到 $|s|-1$ 当作节点，$pairs$ 当作边，创建一个无向图 $G$。节点 $v$ 的点权为 $s_v$。 定理：$G$ 的同一个连通块中的点权可以随意交换。 证明。
# 时间复杂度：O(m + nlog n)，其中 n 是 s 的长度，m 是 pairs 的长度。 空间复杂度：O(n + m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/155/c/1202.md
class SolutionV2:
    def smallestStringWithSwaps(self, s: str, pairs: List[List[int]]) -> str:
        n = len(s)
        g = [[] for _ in range(n)]
        for x, y in pairs:
            g[x].append(y)
            g[y].append(x)
        vis = [False] * n

        def dfs(x: int) -> None:
            # 1. 记录已访问的位置 x。若其他路径也能到达这里，需要判断标记的有效期。
            vis[x] = True
            idx.append(x)  # 收集这个连通块的下标
            for y in g[x]:
                if not vis[y]:
                    dfs(y)

        ans = [''] * n
        for start, done in enumerate(vis):
            if done:
                continue

            idx = []
            dfs(start)
            # 2. 直接重排 idx 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            idx.sort()  # 下标从小到大排序

            t = sorted(s[i] for i in idx)  # 字母从小到大排序

            # 小的字母填入小的下标，大的字母填入大的下标
            for i, ch in zip(idx, t):
                ans[i] = ch

        return ''.join(ans)

Solution = SolutionV1



# 解法 3 · 深度优先搜索、排序、哈希计数
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-string-with-swaps.cpp
import collections
class SolutionV3(object):
    def smallestStringWithSwaps(self, s, pairs):
        """
        :type s: str
        :type pairs: List[List[int]]
        :rtype: str
        """
        def dfs(i, adj, lookup, component):
            lookup.add(i)
            component.append(i)
            for j in adj[i]:
                if j in lookup:
                    continue
                dfs(j, adj, lookup, component)
            
        adj = collections.defaultdict(list)
        for i, j in pairs:
            adj[i].append(j)
            adj[j].append(i)
        lookup = set()
        result = list(s)
        for i in range(len(s)):
            if i in lookup:
                continue
            component = []
            dfs(i, adj, lookup, component)
            # 直接重排 component 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            component.sort()
            chars = sorted(result[k] for k in component)
            for comp, char in zip(component, chars):
                result[comp] = char
        return "".join(result)
