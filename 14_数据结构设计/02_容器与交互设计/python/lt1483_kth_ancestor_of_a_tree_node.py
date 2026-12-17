# LeetCode 1483 · 树节点的第 K 个祖先 / Kth Ancestor of a Tree Node · Hard
# 配套笔记  ../LT_1483_数据结构设计_树节点的第_K_个祖先.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1171
# https://leetcode.cn/problems/kth-ancestor-of-a-tree-node/
# 动态规划 + 倍增、动态规划、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1483.Kth%20Ancestor%20of%20a%20Tree%20Node/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1483.%20Kth%20Ancestor%20of%20a%20Tree%20Node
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

# 解法 1 · 动态规划 + 倍增
# $n$ 与查询次数均为 $5× 10^4$，沿父指针走 $k$ 步单次可达 $O(n)$。预处理 $p[i][j]$ 为 $i$ 向上 $2^j$ 步的祖先， $p[i][j]=p[p[i][j-1]][j-1]$。 查询时按 $k$ 的二进制位跳跃，每位 $O(1)$，共 $O(log n)$。
# 题目要我们寻找节点 node 的第 k 个祖先节点，如果暴力求解，需要从 node 开始向上遍历 k 次，时间复杂度为 O(k)，显然会超时。 时间复杂度方面，初始化为 O(n log n)，查询为 O(log n)。空间复杂度 O(n log n)。其中 n 为树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1483.Kth%20Ancestor%20of%20a%20Tree%20Node/README.md
class TreeAncestorV1:
    def __init__(self, n: int, parent: list[int]):
        self.p = [[-1] * 18 for _ in range(n)]
        for i, fa in enumerate(parent):
            self.p[i][0] = fa
        for j in range(1, 18):
            for i in range(n):
                if self.p[i][j - 1] == -1:
                    continue
                self.p[i][j] = self.p[self.p[i][j - 1]][j - 1]

    def getKthAncestor(self, node: int, k: int) -> int:
        for i in range(17, -1, -1):
            if k >> i & 1:
                node = self.p[node][i]
                if node == -1:
                    break
        return node


# Your TreeAncestorV1 object will be instantiated and called as such:
# obj = TreeAncestorV1(n, parent)
# param_1 = obj.getKthAncestor(node,k)

# 解法 2 · 动态规划、位运算
# 时间 O(nlog n)，空间 O(nlog n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1483.%20Kth%20Ancestor%20of%20a%20Tree%20Node
class TreeAncestorV2:
  def __init__(self, n: int, parent: list[int]):
    self.maxLevel = n.bit_length()
    # dp[i][j] := node i's 2^j-th ancestor
    self.dp = [[0] * self.maxLevel for _ in range(n)]

    # Node i's 2^0 ancestor is its direct parent
    for i in range(n):
      self.dp[i][0] = parent[i]

    for j in range(1, self.maxLevel):
      for i in range(n):
        if self.dp[i][j - 1] == -1:  # There's no such ancestor
          self.dp[i][j] = -1
        else:  # A(i, 2^j) = A(A(i, 2^{j - 1}), 2^{j - 1})
          self.dp[i][j] = self.dp[self.dp[i][j - 1]][j - 1]

  def getKthAncestor(self, node: int, k: int) -> int:
    for j in range(self.maxLevel):
      if node == -1:
        break
      if k >> j & 1:
        node = self.dp[node][j]
    return node

TreeAncestor = TreeAncestorV1
