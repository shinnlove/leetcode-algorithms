# LeetCode 2192 · 有向无环图中一个节点的所有祖先 / All Ancestors of a Node in a Directed Acyclic Graph · Medium
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #809
# https://leetcode.cn/problems/all-ancestors-of-a-node-in-a-directed-acyclic-graph/
# BFS、BFS、排序、哈希集合、DFS、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2192.All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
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
# DAG 中求每个点的全部祖先，并按编号升序。若对每个点反向 DFS，重复走入边较多时偏慢，且还要去重排序。 $n≤ 1000$，从每个点正向遍历子孙，把该点写入子孙的祖先列表， naturally 按起点编号有序。 先建邻接表，再对每个 $i$ 做 BFS，把 $i$ 追加到所有可达点。访问集合避免重复入队。 答案数组的每一行在插入时已按 $i$ 递增。 我们先根据二维数组 $edges$ 构建邻接表 $g$，其中 $g[i]$ 表示节点 $i$ 的所有后继节点。 然后我们从小到大枚举节点 $i$ 作为祖先节点，使用 BFS 搜索节点 $i$ 的所有后继节点，把节点 $i$ 加入这些后继节点的祖先列表中。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2192.All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph/README.md
class SolutionV1:
    def getAncestors(self, n: int, edges: list[list[int]]) -> list[list[int]]:
        def bfs(s: int):
            q = deque([s])
            vis = {s}
            while q:
                # 从队首取出待扩展状态；新发现的状态从队尾加入。
                i = q.popleft()
                for j in g[i]:
                    if j not in vis:
                        vis.add(j)
                        q.append(j)
                        ans[j].append(s)

        g = defaultdict(list)
        for u, v in edges:
            g[u].append(v)
        ans = [[] for _ in range(n)]
        for i in range(n):
            bfs(i)
        return ans

# 解法 2 · BFS、排序、哈希集合
# 用队列保存当前待处理的节点或状态，出队后再扩展下一批。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(／edges／)，空间 O(／edges／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
class SolutionV2:
  def getAncestors(self, n: int, edges: list[list[int]]) -> list[list[int]]:
    ans = [set() for _ in range(n)]
    graph = [[] for _ in range(n)]
    inDegrees = [0] * n

    # Build the graph.
    for u, v in edges:
      graph[u].append(v)
      inDegrees[v] += 1

    # Perform topological sorting.
    q = collections.deque([i for i, d in enumerate(inDegrees) if d == 0])

    while q:
      for _ in range(len(q)):
        # 从队首取出待扩展状态；新发现的状态从队尾加入。
        u = q.popleft()
        for v in graph[u]:
          ans[v].add(u)
          ans[v].update(ans[u])
          inDegrees[v] -= 1
          if inDegrees[v] == 0:
            q.append(v)

    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    return [sorted(nodes) for nodes in ans]

# 解法 3 · DFS、哈希集合
# 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 对每个顶点搜索可达祖先，时间保守上界 O(V(V+E)+V² log V)，保存可达关系与结果 O(V²+E)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2192.%20All%20Ancestors%20of%20a%20Node%20in%20a%20Directed%20Acyclic%20Graph
class SolutionV3:
  def getAncestors(self, n: int, edges: list[list[int]]) -> list[list[int]]:
    ans = [[] for _ in range(n)]
    graph = [[] for _ in range(n)]

    for u, v in edges:
      graph[u].append(v)

    def dfs(u: int, ancestor: int, seen: set[int]) -> None:
      seen.add(u)
      for v in graph[u]:
        if v in seen:
          continue
        ans[v].append(ancestor)
        dfs(v, ancestor, seen)

    for i in range(n):
      dfs(i, i, set())

    return ans

Solution = SolutionV1
