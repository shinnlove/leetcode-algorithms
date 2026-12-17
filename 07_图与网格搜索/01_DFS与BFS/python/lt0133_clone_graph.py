# LeetCode 133 · 克隆图 / Clone Graph · Medium
# 配套笔记  ../LT_0133_图与网格搜索_克隆图.md
# 用原节点到新节点映射防止重复克隆及处理环。
# 手算样例 1（参数列表 → 参考结果）  [[[2,4],[1,3],[2,4],[1,3]]] → [[2,4],[1,3],[2,4],[1,3]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #70
# https://leetcode.cn/problems/clone-graph/
# 哈希表 + DFS、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0133.Clone%20Graph/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-graph.md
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

# 解法 1 · 哈希表 + DFS
# 以 dfs(node) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 深拷贝连通无向图，节点值唯一， $n≤ 100$。只复制值不够，邻居指针必须指向新图中的对应节点，且图中有环，直接递归会转圈。 用哈希表记下「原节点 → 副本」。第一次访问时建好副本再递归邻居，再次遇到同一节点则直接返回已有副本，环被截断。 我们用一个哈希表 $g$ 记录原图中的每个节点和它的拷贝节点之间的对应关系，然后进行深度优先搜索。 我们定义函数 $dfs(node)$，它的功能是返回 $node$ 节点的拷贝节点。 $dfs(node)$ 的过程如下： - 如果 $node$ 是 $null$，那么 $dfs(node)$ 的返回值是 $null$。 - 如果 $node$ 在 $g$ 中，那么 $dfs(node)$ 的返回值是 $g[node]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0133.Clone%20Graph/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val = 0, neighbors = None):
        self.val = val
        self.neighbors = neighbors if neighbors is not None else []
"""

from typing import Optional


class SolutionV1:
    def cloneGraph(self, node: Optional["Node"]) -> Optional["Node"]:
        def dfs(node):
            if node is None:
                return None
            if node in g:
                return g[node]
            # 样例 1 中的一步  node.val=1, node=节点(1) → cloned=节点(1)。
            cloned = Node(node.val)
            g[node] = cloned
            for nxt in node.neighbors:
                cloned.neighbors.append(dfs(nxt))
            return cloned

        g = defaultdict()
        return dfs(node)

# 解法 2 · 广度优先搜索
# The graph can have cycles, so while cloning we must avoid creating duplicate nodes or looping forever. Using Breadth First Search (BFS), we explore the graph level by level and keep a map from original nodes to their clones. - When a node is first seen, create its clone and store it in the map. - For every neighbor, ensure its clone exists, then connect the cloned nodes. - The map guarantees each node is cloned only once.
# 时间: O(V + E) 空间: O(V)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-graph.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val = 0, neighbors = None):
        self.val = val
        self.neighbors = neighbors if neighbors is not None else []
"""

class SolutionV2:
    def cloneGraph(self, node: Optional['Node']) -> Optional['Node']:
        if not node:
            return None

        oldToNew = {}
        oldToNew[node] = Node(node.val)
        q = deque([node])

        while q:
            cur = q.popleft()
            for nei in cur.neighbors:
                if nei not in oldToNew:
                    oldToNew[nei] = Node(nei.val)
                    q.append(nei)
                oldToNew[cur].neighbors.append(oldToNew[nei])

        return oldToNew[node]

Solution = SolutionV1



# 解法 3 · 省去散列表的实现
# 与首解相比，省去散列表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/133.%20Clone%20Graph
class SolutionV3:
  def cloneGraph(self, node: 'Node') -> 'Node':
    if not node:
      return None
    if node in self.map:
      return self.map[node]

    newNode = Node(node.val, [])
    self.map[node] = newNode

    for neighbor in node.neighbors:
      self.map[node].neighbors.append(self.cloneGraph(neighbor))

    return newNode

  map = {}
