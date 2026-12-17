# LeetCode 1722 · 执行交换操作后的最小汉明距离 / Minimize Hamming Distance After Swap Operations · Medium
# 配套笔记  ../LT_1722_图与网格搜索_执行交换操作后的最小汉明距离.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,1,4,5],[[0,1],[2,3]]] → 1
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1568
# https://leetcode.cn/problems/minimize-hamming-distance-after-swap-operations/
# 并查集 + 哈希表、DFS、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1722.Minimize%20Hamming%20Distance%20After%20Swap%20Operations/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/223/c/1722.md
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

# 解法 1 · 并查集 + 哈希表
# 允许交换的下标对可以复合，同一连通分量内的值任意重排。 $n≤ 10^5$，需按分量处理而不能枚举排列。 并查集把可交换下标连成分量。每个分量内， $source$ 的多重集应尽量覆盖 $target$ 对应位置。 用分量哈希表统计源值频次；扫 $target$ 时若分量中该值已用尽则汉明距离加一。
# 时间复杂度 O(n log n) 或 O(n α(n))，空间复杂度 O(n)。其中 n 是数组的长度，而 α 是阿克曼函数的反函数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1722.Minimize%20Hamming%20Distance%20After%20Swap%20Operations/README.md
class SolutionV1:
    def minimumHammingDistance(
        self, source: list[int], target: list[int], allowedSwaps: list[list[int]]
    ) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        n = len(source)
        # 2. 样例 1 中的一步  n=4 → p=[0,1,2,3]。
        p = list(range(n))
        for a, b in allowedSwaps:
            p[find(a)] = find(b)
        cnt = defaultdict(Counter)
        for i, x in enumerate(source):
            j = find(i)
            cnt[j][x] += 1
        ans = 0
        for i, x in enumerate(target):
            j = find(i)
            cnt[j][x] -= 1
            ans += cnt[j][x] < 0
        return ans

# 解法 2 · DFS、哈希计数
# 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 在 $a_i$ 和 $b_i$ 之间连边，得到一个无向图 $G$。 $G$ 的同一个连通块中的节点（下标）可以随意交换。 证明（具体交换方案） 例如 $source$ 在某个连通块中的元素为 $1,1,2,3$，$target$ 在这个连通块中的元素为 $2,2,4,1$，二者有一个共同的 $1$ 和一个共同的 $2$。但 $source$ 多了一个 $1$ 和一个 $3$，$target$ 多了一个 $2$ 和一个 $4$，每对多出来的元素，无法匹配，会贡献 $1$ 个汉明距离。所以这个连通块贡献了 $2$ 个汉明距离。 用哈希表（或者数组）统计 $source$ 和 $target$ 各自多出来的元素个数。总个数除以 $2$，即为无法配对的元素对的个数，即汉明距离。
# 时间复杂度：O(n + m)，其中 n 是 source 的长度，m 是 allowedSwaps 的长度。 空间复杂度：O(n + m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/223/c/1722.md
class SolutionV2:
    def minimumHammingDistance(self, source: List[int], target: List[int], allowedSwaps: List[List[int]]) -> int:
        n = len(source)
        g = [[] for _ in range(n)]
        for i, j in allowedSwaps:
            g[i].append(j)  # 建图
            g[j].append(i)

        def dfs(x: int) -> None:
            vis[x] = True  # 避免重复访问
            # 抵消相同的元素，最终剩下 source 和 target 各自多出来的元素（对称差）
            diff[source[x]] += 1
            diff[target[x]] -= 1
            for y in g[x]:
                if not vis[y]:
                    dfs(y)

        vis = [False] * n
        ans = 0
        for x in range(n):
            if not vis[x]:
                diff = defaultdict(int)
                dfs(x)
                ans += sum(map(abs, diff.values()))
        return ans // 2  # 有 ans // 2 对多出来的元素

Solution = SolutionV1



# 解法 3 · 并查集、哈希计数
# 时间 O(nlog^* n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1722.%20Minimize%20Hamming%20Distance%20After%20Swap%20Operations
class UnionFindV3:
  def __init__(self, n: int):
    self.id = list(range(n))
    self.rank = [0] * n

  def unionByRank(self, u: int, v: int) -> None:
    i = self.find(u)
    j = self.find(v)
    if i == j:
      return
    if self.rank[i] < self.rank[j]:
      self.id[i] = j
    elif self.rank[i] > self.rank[j]:
      self.id[j] = i
    else:
      self.id[i] = j
      self.rank[j] += 1

  def find(self, u: int) -> int:
    if self.id[u] != u:
      self.id[u] = self.find(self.id[u])
    return self.id[u]


class SolutionV3:
  def minimumHammingDistance(
      self,
      source: list[int],
      target: list[int],
      allowedSwaps: list[list[int]],
  ) -> int:
    n = len(source)
    ans = 0
    uf = UnionFindV3(n)
    groupIdToCount = [collections.Counter() for _ in range(n)]

    for a, b in allowedSwaps:
      uf.unionByRank(a, b)

    for i in range(n):
      groupIdToCount[uf.find(i)][source[i]] += 1

    for i in range(n):
      groupId = uf.find(i)
      count = groupIdToCount[groupId]
      if target[i] not in count:
        # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 1
      else:
        count[target[i]] -= 1
        if count[target[i]] == 0:
          del count[target[i]]

    return ans
