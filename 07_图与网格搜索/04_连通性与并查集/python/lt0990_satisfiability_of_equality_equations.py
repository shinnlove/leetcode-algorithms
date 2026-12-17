# LeetCode 990 · 等式方程的可满足性 / Satisfiability of Equality Equations · Medium
# 配套笔记  ../LT_0990_图与网格搜索_等式方程的可满足性.md
# 等式先合并再检查不等式：先只处理==关系，把必须相等的字母并为同组；第二遍检查每条!=是否落在同组。顺序交错处理可能在后续合并后漏掉冲突。
# 手算样例 1（参数列表 → 参考结果）  [["a==b","b!=a"]] → false
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #746
# https://leetcode.cn/problems/satisfiability-of-equality-equations/
# 题解实现、并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0990.Satisfiability%20of%20Equality%20Equations/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/990.%20Satisfiability%20of%20Equality%20Equations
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

# 解法 1 · 先合并等式，再核验不等式
# 若干形如 $a = b$ / $a \ne b$ 的方程，判断能否同时成立。相等具有传递性，应先全部合并。并查集处理所有 `==`，再检查每条 `!=` 的两端是否已在同一连通块；若是则矛盾。
# n 条等式，至多 26 个变量。并查集时间 O(n·α(26))，辅助 O(26)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0990.Satisfiability%20of%20Equality%20Equations/README.md
class SolutionV1:
    def equationsPossible(self, equations: list[str]) -> bool:
        def find(x):
            if p[x] != x:
                # 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        p = list(range(26))
        for e in equations:
            a, b = ord(e[0]) - ord('a'), ord(e[-1]) - ord('a')
            if e[1] == '=':
                p[find(a)] = find(b)
        for e in equations:
            a, b = ord(e[0]) - ord('a'), ord(e[-1]) - ord('a')
            if e[1] == '!' and find(a) == find(b):
                return False
        return True

# 解法 2 · 并查集
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/990.%20Satisfiability%20of%20Equality%20Equations
class UnionFindV2:
  def __init__(self, n: int):
    self.id = list(range(n))

  def union(self, u: int, v: int) -> None:
    self.id[self.find(u)] = self.find(v)

  def find(self, u: int) -> int:
    if self.id[u] != u:
      self.id[u] = self.find(self.id[u])
    return self.id[u]


class SolutionV2:
  def equationsPossible(self, equations: list[str]) -> bool:
    uf = UnionFindV2(26)

    for x, op, _, y in equations:
      if op == '=':
        uf.union(ord(x) - ord('a'),
                 ord(y) - ord('a'))

    return all(
        uf.find(ord(x) - ord('a')) !=
        uf.find(ord(y) - ord('a'))
        for x, op, _, y in equations
        if op == '!')

Solution = SolutionV1



# 解法 3 · 深度优先搜索
# 这题最难的部分就是数据抽象，其实并不难：把每个字母当做一个节点，把等号代表两个节点之间有连接，把不等号代表两个节点之间没有连接。判断这样的图是否存在。 由此可见，我们首先可以根据等号关系，把这个网的所有节点之间的连接构成一个无向图。然后对于不等号，我们记性dfs搜索，判断等号两边的节点能不能有路。如果有路代表两者通过一定的等号关系能够相互转化，那么就不符合不等号关系，返回false；如果所有不等号两边的节点都没有路，那么返回true. 这个题直接搜索的话会超时，可以把已经访问过的节点保存下来，这样的话，等我们在搜索下一条路的时候不会走已经搜索过的节点。 python代码如下：
# 遍历每个顶点、每条边常数次，含构图 O(V+E) 时间与 O(V+E) 空间；复制邻居列表与输出也在此界内。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/990.%20Satisfiability%20of%20Equality%20Equations%20%E7%AD%89%E5%BC%8F%E6%96%B9%E7%A8%8B%E7%9A%84%E5%8F%AF%E6%BB%A1%E8%B6%B3%E6%80%A7.md
class SolutionV3(object):
    def equationsPossible(self, equations):
        """
        :type equations: List[str]
        :rtype: bool
        """
        self.m = collections.defaultdict(list)
        for eq in equations:
            if eq[1] == '=':
                self.m[eq[0]].append(eq[3])
                self.m[eq[3]].append(eq[0])
        for eq in equations:
            if eq[1] == '!':
                if self.find(set(), eq[0], eq[3]) or self.find(set(), eq[3], eq[0]):
                    return False
        return True
        
    def find(self, visited, begin, end):
        if begin in visited:
            return False
        visited.add(begin)
        if begin == end:
            return True
        for n in self.m[begin]:
            if self.find(visited, n, end):
                return True
        return False
