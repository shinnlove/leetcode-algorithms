# LeetCode 2977 · 转换字符串的最小成本 II / Minimum Cost to Convert String II · Hard
# 配套笔记  ../LT_2977_Trie与字典检索_转换字符串的最小成本_II.md
# 手算样例 1（参数列表 → 参考结果）  ["abcd","acbe",["a","b","c","c","e","d"],["b","c","b","e","b","e"],[2,5,5,1,2,20]] → 28
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1832
# https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/
# 字典树 + Floyd 算法 + 记忆化搜索、字典树 + Floyd 算法 + 动态规划、动态规划、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II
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

# 解法 1 · 字典树 + Floyd 算法 + 记忆化搜索
# 改写对象变成整段子串，且 $source$、 $target$ 须同步替换。候选串不超过 $100$，先用字典树编号，再在编号点上 Floyd 得到任意替换代价。剩余问题是按位置切分：能匹配一对原串/目标串则付 $g[p][q]$，或单字符相等则免费前进。 $dfs(i)$ 记忆化从 $i$ 切到末尾的最小代价，两指针同步走字典树。串长 $1000$，状态线性，转移与匹配长度同阶。
# 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
class NodeV1:
    __slots__ = ["children", "v"]

    def __init__(self):
        self.children: list[NodeV1 | None] = [None] * 26
        self.v = -1


class SolutionV1:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: list[str],
        changed: list[str],
        cost: list[int],
    ) -> int:
        m = len(cost)
        g = [[inf] * (m << 1) for _ in range(m << 1)]
        for i in range(m << 1):
            # 1. 样例 1 中的一步  i=1 → g[1][1]=0。
            g[i][i] = 0
        root = NodeV1()
        idx = 0

        def insert(w: str) -> int:
            node = root
            for c in w:
                i = ord(c) - ord("a")
                if node.children[i] is None:
                    node.children[i] = NodeV1()
                node = node.children[i]
            if node.v < 0:
                nonlocal idx
                node.v = idx
                idx += 1
            return node.v

        # 2. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> int:
            if i >= len(source):
                return 0
            res = dfs(i + 1) if source[i] == target[i] else inf
            p = q = root
            for j in range(i, len(source)):
                p = p.children[ord(source[j]) - ord("a")]
                q = q.children[ord(target[j]) - ord("a")]
                if p is None or q is None:
                    break
                if p.v < 0 or q.v < 0:
                    continue
                # 3. res 是滚动维护的历史最小值。新候选 dfs(j + 1) + g[p.v][q.v] 不能改进时保留原值。
                res = min(res, dfs(j + 1) + g[p.v][q.v])
            return res

        for x, y, z in zip(original, changed, cost):
            x = insert(x)
            y = insert(y)
            g[x][y] = min(g[x][y], z)
        for k in range(idx):
            for i in range(idx):
                if g[i][k] >= inf:
                    continue
                for j in range(idx):
                    # g[i][j] = min(g[i][j], g[i][k] + g[k][j])
                    if g[i][k] + g[k][j] < g[i][j]:
                        g[i][j] = g[i][k] + g[k][j]

        ans = dfs(0)
        return -1 if ans >= inf else ans

# 解法 2 · 字典树 + Floyd 算法 + 动态规划
# 把 $source$ 整段换成 $target$ 的每一种切法是指数级的。串长可以到 $1000$，而当前字符相等时第一次递归总是落到下一位置，调用深度就是 $n$。从下标 $i$ 起的最小代价只依赖更靠后的后缀。候选串不超过 $100$，先用字典树编号，Floyd 得到任意一对的替换代价。令 $f[n]=0$，按 $i$ 从 $n-1$ 降到 $0$：字符相等则可以免费用 $f[i+1]$，同时沿字典树同步走，每对已经编号的子串再用 $f[j+1]+g[x][y]$ 更新。 $f[0]$ 仍不小于哨兵时返回 $-1$。
# 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
class NodeV2:
    __slots__ = ["children", "v"]

    def __init__(self):
        self.children: list[NodeV2 | None] = [None] * 26
        self.v = -1


class SolutionV2:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: list[str],
        changed: list[str],
        cost: list[int],
    ) -> int:
        m = len(cost)
        g = [[inf] * (m << 1) for _ in range(m << 1)]
        for i in range(m << 1):
            g[i][i] = 0
        root = NodeV2()
        idx = 0

        def insert(w: str) -> int:
            node = root
            for c in w:
                i = ord(c) - ord("a")
                if node.children[i] is None:
                    node.children[i] = NodeV2()
                node = node.children[i]
            if node.v < 0:
                nonlocal idx
                node.v = idx
                idx += 1
            return node.v

        for x, y, z in zip(original, changed, cost):
            x = insert(x)
            y = insert(y)
            g[x][y] = min(g[x][y], z)
        for k in range(idx):
            for i in range(idx):
                if g[i][k] >= inf:
                    continue
                for j in range(idx):
                    if g[i][k] + g[k][j] < g[i][j]:
                        g[i][j] = g[i][k] + g[k][j]

        n = len(source)
        f = [inf] * (n + 1)
        f[n] = 0
        for i in range(n - 1, -1, -1):
            res = f[i + 1] if source[i] == target[i] else inf
            p = q = root
            for j in range(i, n):
                p = p.children[ord(source[j]) - ord("a")]
                q = q.children[ord(target[j]) - ord("a")]
                if p is None or q is None:
                    break
                if p.v < 0 or q.v < 0:
                    continue
                # res 是滚动维护的历史最小值。新候选 f[j + 1] + g[p.v][q.v] 不能改进时保留原值。
                res = min(res, f[j + 1] + g[p.v][q.v])
            f[i] = res
        return -1 if f[0] >= inf else f[0]

# 解法 3 · 动态规划、哈希集合
# 时间 O(／original／^3 + ／source／／original／)，空间 O(／original／^2 + ／source／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II
class SolutionV3:
  def minimumCost(
      self,
      source: str,
      target: str,
      original: list[str],
      changed: list[str],
      cost: list[int],
  ) -> int:
    subLengths = set(len(s) for s in original)
    subToId = self._getSubToId(original, changed)
    subCount = len(subToId)
    # dist[u][v] := the minimum distance to change the substring with id u to
    # the substring with id v
    dist = [[math.inf for _ in range(subCount)] for _ in range(subCount)]
    # dp[i] := the minimum cost to change the first i letters of `source` into
    # `target`, leaving the suffix untouched
    dp = [math.inf for _ in range(len(source) + 1)]

    for a, b, c in zip(original, changed, cost):
      u = subToId[a]
      v = subToId[b]
      dist[u][v] = min(dist[u][v], c)

    for k in range(subCount):
      for i in range(subCount):
        if dist[i][k] < math.inf:
          for j in range(subCount):
            if dist[k][j] < math.inf:
              dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])

    dp[0] = 0

    for i, (s, t) in enumerate(zip(source, target)):
      if dp[i] == math.inf:
        continue
      if s == t:
        # 1. 写入 dp[i + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        dp[i + 1] = min(dp[i + 1], dp[i])
      for subLength in subLengths:
        if i + subLength > len(source):
          continue
        subSource = source[i:i + subLength]
        subTarget = target[i:i + subLength]
        if subSource not in subToId or subTarget not in subToId:
          continue
        u = subToId[subSource]
        v = subToId[subTarget]
        if dist[u][v] != math.inf:
          # 2. 写入 dp[i + subLength] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
          dp[i + subLength] = min(dp[i + subLength], dp[i] + dist[u][v])

    return -1 if dp[len(source)] == math.inf else dp[len(source)]

  def _getSubToId(self, original: str, changed: str) -> dict[str, int]:
    subToId = {}
    for s in original + changed:
      if s not in subToId:
        subToId[s] = len(subToId)
    return subToId

Solution = SolutionV1
