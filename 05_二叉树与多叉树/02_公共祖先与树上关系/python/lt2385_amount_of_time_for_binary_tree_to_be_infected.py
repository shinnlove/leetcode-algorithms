# LeetCode 2385 · 感染二叉树需要的总时间 / Amount of Time for Binary Tree to Be Infected · Medium
# 配套笔记  ../LT_2385_二叉树与多叉树_感染二叉树需要的总时间.md
# 手算样例 1（参数列表 → 参考结果）  [[1,5,3,null,4,10,6,9,2],3] → 4
# 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
# 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #729
# https://leetcode.cn/problems/amount-of-time-for-binary-tree-to-be-infected/
# 两次 DFS、显式栈、BFS、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2385.Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2385.%20Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected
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

# 解法 1 · 两次 DFS
# 感染沿树边向父子扩散，时间为从 $start$ 出发的最远距离。树至多 $10^5$ 结点，需要显式父边。 第一次 DFS 建成无向邻接表，第二次从 $start$ 再 DFS 取最深深度。两次均为线性。 我们先通过一次 $DFS$ 建图，得到一个邻接表 $g$，其中 $g[node]$ 表示与节点 $node$ 相连的所有节点。 然后，我们以 $start$ 作为起点，通过 $DFS$ 搜索整棵树，找到最远距离，即为答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2385.Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def amountOfTime(self, root: Optional[TreeNode], start: int) -> int:
        def dfs(node: Optional[TreeNode], fa: Optional[TreeNode]):
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                return
            if fa:
                # 2. 样例 1 中的一步  fa.val=1, fa=节点(1), g={} → g[5]=[1]。
                g[node.val].append(fa.val)
                g[fa.val].append(node.val)
            # 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node.left, node)
            dfs(node.right, node)

        def dfs2(node: int, fa: int) -> int:
            ans = 0
            for nxt in g[node]:
                if nxt != fa:
                    # 4. ans 是滚动维护的历史最大值。新候选 1 + dfs2(nxt, node) 不能改进时保留原值。
                    ans = max(ans, 1 + dfs2(nxt, node))
            return ans

        g = defaultdict(list)
        dfs(root, None)
        return dfs2(start, -1)

# 解法 2 · 显式栈
# 感染沿父子边扩散，整棵树被感染的时间等于从 $start$ 出发的最远距离。先沿树记下这些边，再从起点求深度，在较短的树上是对的。 结点个数可达 $10^5$。左链使两次遍历都按结点个数递归，调用栈会溢出。 两次遍历都只依赖当前结点和父结点，而一个结点的深度等于其余邻接点深度的最大值再加一。这些量可以放在显式栈旁边，不必占用返回帧。 第一趟栈把每条父子边写入无向邻接表，结点值互不相同，直接作为键。第二趟栈进入结点后压入邻接点，退出时用邻接点的深度更新当前深度。 $start$ 上记下的深度就是答案。 我们用显式栈先序遍历二叉树。遇到一条父子边，就把两端的结点值互相加入邻接表 $g$。结点值互不相同，可以直接作为图的键。 再从 $start$ 做一次显式栈上的后序遍历。进入结点时压入退出标记以及除父结点以外的邻接点；退出时，当前深度取这些邻接点深度的最大值再加一。 $start$ 的深度即为答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2385.Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected/README.md
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV2:
    def amountOfTime(self, root: Optional[TreeNode], start: int) -> int:
        g = defaultdict(list)
        stk = [(root, None)]
        while stk:
            node, fa = stk.pop()
            # 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if node is None:
                continue
            if fa:
                g[node.val].append(fa.val)
                g[fa.val].append(node.val)
            stk.append((node.right, node))
            stk.append((node.left, node))

        dist = {}
        walk = [(start, -1, 0)]
        while walk:
            node, fa, state = walk.pop()
            nxts = g[node]
            if state == 0:
                walk.append((node, fa, 1))
                for nxt in reversed(nxts):
                    if nxt != fa:
                        walk.append((nxt, node, 0))
                continue
            best = 0
            for nxt in nxts:
                if nxt != fa:
                    # 2. best 是滚动维护的历史最大值。新候选 1 + dist[nxt] 不能改进时保留原值。
                    best = max(best, 1 + dist[nxt])
            dist[node] = best
        return dist[start]

# 解法 3 · BFS、哈希计数
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2385.%20Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected
class SolutionV3:
  def amountOfTime(self, root: TreeNode | None, start: int) -> int:
    ans = -1
    graph = self._getGraph(root)
    q = collections.deque([start])
    seen = {start}

    while q:
      # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += 1
      for _ in range(len(q)):
        u = q.popleft()
        if u not in graph:
          continue
        for v in graph[u]:
          if v in seen:
            continue
          q.append(v)
          seen.add(v)

    return ans

  def _getGraph(self, root: TreeNode | None) -> dict[int, list[int]]:
    graph = collections.defaultdict(list)
    q = collections.deque([(root, -1)])  # (node, parent)

    while q:
      node, parent = q.popleft()
      if parent != -1:
        graph[parent].append(node.val)
        graph[node.val].append(parent)
      if node.left:
        q.append((node.left, node.val))
      if node.right:
        q.append((node.right, node.val))

    return graph

Solution = SolutionV1
