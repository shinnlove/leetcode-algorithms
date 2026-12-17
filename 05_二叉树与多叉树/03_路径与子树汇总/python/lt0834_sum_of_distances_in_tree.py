# LeetCode 834 · 树中距离之和 / Sum of Distances in Tree · Hard
# 配套笔记  ../LT_0834_二叉树与多叉树_树中距离之和.md
# 手算样例 1（参数列表 → 参考结果）  [6,[[0,1],[0,2],[2,3],[2,4],[2,5]]] → [8,12,6,10,10,10]
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #965
# https://leetcode.cn/problems/sum-of-distances-in-tree/
# 树形 DP（换根）、换根 DP + 显式栈、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0834.Sum%20of%20Distances%20in%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/834.%20Sum%20of%20Distances%20in%20Tree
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

# 解法 1 · 树形 DP（换根）
# 对每个结点求到其余结点的距离和。 $n≤ 3· 10^4$，若以每个点为根做一次 DFS 会平方级。换根后，相邻两点的答案只差「子树大小」与「树外点数」。 先以 $0$ 为根算出 $ans[0]$ 及各子树大小，再第二次 DFS 用 $t-size[j]+n-size[j]$ 推到孩子。两遍遍历得到全部答案。 我们先跑一遍 DFS，计算出每个节点的子树大小，记录在数组 $size$ 中，并且统计出节点 $0$ 到其他节点的距离之和，记录在 $ans[0]$ 中。 接下来，我们再跑一遍 DFS，枚举每个点作为根节点时，其他节点到根节点的距离之和。假设当前节点 $i$ 的答案为 $t$，当我们从节点 $i$ 转移到节点 $j$ 时，距离之和变为 $t - size[j] + n - size[j]$，即距离节点 $j$ 及其子树节点的距离之和减少 $size[j]$，而距离其它节点的距离之和增加 $n - size[j]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0834.Sum%20of%20Distances%20in%20Tree/README.md
class SolutionV1:
    def sumOfDistancesInTree(self, n: int, edges: list[list[int]]) -> list[int]:
        def dfs1(i: int, fa: int, d: int):
            ans[0] += d
            size[i] = 1
            for j in g[i]:
                if j != fa:
                    dfs1(j, i, d + 1)
                    size[i] += size[j]

        def dfs2(i: int, fa: int, t: int):
            ans[i] = t
            for j in g[i]:
                if j != fa:
                    dfs2(j, i, t - size[j] + n - size[j])

        g = defaultdict(list)
        for a, b in edges:
            # 样例 1 中的一步  b=1, g={}, a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)

        ans = [0] * n
        size = [0] * n
        dfs1(0, -1, 0)
        dfs2(0, -1, ans[0])
        return ans

# 解法 2 · 换根 DP + 显式栈
# 对每个结点求到其余结点的距离和。 $n≤ 3· 10^4$，以每个点为根各做一次遍历会平方级；换根后，相邻两点的答案只差子树大小与树外点数。沿一条链递归时调用深度等于 $n$，链长达到 $1000$ 就会超出 Python 的递归上限。子树大小要等孩子算完才能相加，所以第一遍用带状态的栈做后序：状态 $0$ 累加深度并压入孩子，状态 $1$ 汇总 $size$。第二遍答案只依赖父亲的答案和已经算好的 $size$，用栈按前序把 $t-size[j]+n-size[j]$ 传给孩子。 先以 $0$ 为根做后序遍历。栈里存放节点、父亲、深度和状态。状态为 $0$ 时，把深度累加到 $ans[0]$，再把同一节点以状态 $1$ 压回，并压入每个孩子。状态为 $1$ 时，孩子的子树大小都已写好， $size[i]$ 等于 $1$ 加上各孩子的 $size$。 接着用显式栈做换根。栈里初始是 $(0,-1,ans[0])$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0834.Sum%20of%20Distances%20in%20Tree/README.md
class SolutionV2:
    def sumOfDistancesInTree(self, n: int, edges: list[list[int]]) -> list[int]:
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        ans = [0] * n
        size = [0] * n
        stk = [(0, -1, 0, 0)]
        while stk:
            i, fa, d, state = stk.pop()
            if state == 0:
                ans[0] += d
                stk.append((i, fa, d, 1))
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, d + 1, 0))
            else:
                size[i] = 1
                for j in g[i]:
                    if j != fa:
                        size[i] += size[j]
        walk = [(0, -1, ans[0])]
        while walk:
            i, fa, t = walk.pop()
            ans[i] = t
            for j in g[i]:
                if j != fa:
                    walk.append((j, i, t - size[j] + n - size[j]))
        return ans

# 解法 3 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/834.%20Sum%20of%20Distances%20in%20Tree
class SolutionV3:
  def sumOfDistancesInTree(self, n: int, edges: list[list[int]]) -> list[int]:
    ans = [0] * n
    count = [1] * n
    tree = [set() for _ in range(n)]

    for u, v in edges:
      tree[u].add(v)
      tree[v].add(u)

    def postorder(u: int, prev: int) -> None:
      for v in tree[u]:
        if v == prev:
          continue
        postorder(v, u)
        count[u] += count[v]
        ans[u] += ans[v] + count[v]

    def preorder(u: int, prev: int) -> None:
      for v in tree[u]:
        if v == prev:
          continue
        # count[v] us are 1 step closer from v than prev.
        # (n - count[v]) us are 1 step farther from v than prev.
        ans[v] = ans[u] - count[v] + (n - count[v])
        preorder(v, u)

    postorder(0, -1)
    preorder(0, -1)
    return ans

Solution = SolutionV1
