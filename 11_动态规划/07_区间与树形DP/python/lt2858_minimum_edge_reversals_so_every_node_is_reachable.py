# LeetCode 2858 · 可以到达每一个节点的最少边反转次数 / Minimum Edge Reversals So Every Node Is Reachable · Hard
# 配套笔记  ../LT_2858_动态规划_可以到达每一个节点的最少边反转次数.md
# 手算样例 1（参数列表 → 参考结果）  [4,[[2,0],[2,1],[1,3]]] → [1,1,0,2]
# 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
# 11_动态规划 / 07_区间与树形DP · 全局 #1654
# https://leetcode.cn/problems/minimum-edge-reversals-so-every-node-is-reachable/
# 树形 DP、换根 + 显式栈、DFS、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2858.%20Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable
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

# 解法 1 · 树形 DP
# 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 以每个结点为根，统计把整棵树定向为自己可达所需的最少翻边。先以 $0$ 为根 DFS，把逆边计入 $ans[0]$；换根时沿边走一步，答案增减 $1$ 或 $-1$，一次再 DFS 即可得到全部根的答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
class SolutionV1:
    def minEdgeReversals(self, n: int, edges: list[list[int]]) -> list[int]:
        # 样例 1 中的一步  n=4 → ans=[0,0,0,0]。
        ans = [0] * n
        g = [[] for _ in range(n)]
        for x, y in edges:
            g[x].append((y, 1))
            g[y].append((x, -1))

        def dfs(i: int, fa: int):
            for j, k in g[i]:
                if j != fa:
                    ans[0] += int(k < 0)
                    dfs(j, i)

        dfs(0, -1)

        def dfs2(i: int, fa: int):
            for j, k in g[i]:
                if j != fa:
                    ans[j] = ans[i] + k
                    dfs2(j, i)

        dfs2(0, -1)
        return ans

# 解法 2 · 换根 + 显式栈
# 以每个结点为根，统计把整棵树定向为从该点可达所需的最少翻边。 $n ≤ 10^5$，对每个根各搜一次是 $O(n^2)$；从 $0$ 递归统计逆边，链上的调用深度就是 $n$，会超出递归栈。 先把有向边 $x \to y$ 记成从 $x$ 走向 $y$ 的权 $1$、从 $y$ 走回 $x$ 的权 $-1$。以 $0$ 为根时，走向孩子的权为负就说明这条边背离根，需要翻一次。换根走到孩子 $j$ 时，答案变成 $ans[i] + k$：权 $1$ 表示原来顺着走、换根后要翻，权 $-1$ 表示原来要翻、换根后不用再翻。 两次遍历都用显式栈，从父节点走向孩子。第一次只累加根 $0$ 的逆边，第二次按上面的增量写下每个新根。栈里保存 $(\text{节点}, \text{父节点})$，父节点的答案写好之后再处理孩子。
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
class SolutionV2:
    def minEdgeReversals(self, n: int, edges: list[list[int]]) -> list[int]:
        ans = [0] * n
        g = [[] for _ in range(n)]
        for x, y in edges:
            g[x].append((y, 1))
            g[y].append((x, -1))
        stk = [(0, -1)]
        while stk:
            i, fa = stk.pop()
            for j, k in g[i]:
                if j != fa:
                    # 边界自测  令 k 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if k < 0:
                        ans[0] += 1
                    stk.append((j, i))
        stk = [(0, -1)]
        while stk:
            i, fa = stk.pop()
            for j, k in g[i]:
                if j != fa:
                    ans[j] = ans[i] + k
                    stk.append((j, i))
        return ans

# 解法 3 · DFS、记忆化、动态规划
# 以 dfs(v) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2858.%20Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable
class SolutionV3:
  def minEdgeReversals(self, n: int, edges: list[list[int]]) -> list[int]:
    graph = [[] for _ in range(n)]

    for u, v in edges:
      graph[u].append((v, True))  # 1 means (u -> v)
      graph[v].append((u, False))  # 0 means (v <- u)

    seen = {0}

    @functools.lru_cache(None)
    def dp(u: int) -> int:
      """
      Returns the minimum number of edge reversals so node u can reach every
      node in its subtree.
      """
      res = 0
      for v, isForward in graph[u]:
        if v in seen:
          continue
        seen.add(v)
        res += dp(v) + (0 if isForward else 1)
      return res

    ans = [0] * n
    ans[0] = dp(0)

    def dfs(u: int) -> None:
      for v, isForward in graph[u]:
        if v in seen:
          continue
        seen.add(v)
        ans[v] = ans[u] + (1 if isForward else -1)
        dfs(v)

    seen = {0}
    dfs(0)
    return ans

Solution = SolutionV1
