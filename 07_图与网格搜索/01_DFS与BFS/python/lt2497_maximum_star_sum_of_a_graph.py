# LeetCode 2497 · 图中最大星和 / Maximum Star Sum of a Graph · Medium
# 配套笔记  ../LT_2497_图与网格搜索_图中最大星和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,10,-10,-20],[[0,1],[1,2],[1,3],[3,4],[3,5],[3,6]],2] → 16
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1242
# https://leetcode.cn/problems/maximum-star-sum-of-a-graph/
# 排序 + 模拟、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2497.Maximum%20Star%20Sum%20of%20a%20Graph/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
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

# 解法 1 · 排序 + 模拟
# 星图是中心加至多 $k$ 条边。负权邻居不必选。 $n ≤ 10^5$，把正权邻居按降序排序，每个中心取前 $k$ 个之和加自身，再在所有中心上取最大。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2497.Maximum%20Star%20Sum%20of%20a%20Graph/README.md
class SolutionV1:
    def maxStarSum(self, vals: list[int], edges: list[list[int]], k: int) -> int:
        g = defaultdict(list)
        for a, b in edges:
            if vals[b] > 0:
                # 样例 1 中的一步  vals[1]=2, b=1, g={} → g[0]=[2]。
                g[a].append(vals[b])
            if vals[a] > 0:
                g[b].append(vals[a])
        for bs in g.values():
            bs.sort(reverse=True)
        return max(v + sum(g[i][:k]) for i, v in enumerate(vals))

# 解法 2 · 堆
# 时间 O(／E／ + n· (alog a + k)), 其中 a is # of all the adjacent nodes of each node，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2497.%20Maximum%20Star%20Sum%20of%20a%20Graph
class SolutionV2:
  def maxStarSum(self, vals: list[int], edges: list[list[int]], k: int) -> int:
    n = len(vals)
    ans = -math.inf
    graph = [[] for _ in range(n)]

    for u, v in edges:
      graph[u].append((v, vals[v]))
      graph[v].append((u, vals[u]))

    for i, starSum in enumerate(vals):
      maxHeap = []
      for _, val in graph[i]:
        if val > 0:
          heapq.heappush(maxHeap, -val)
      j = 0
      while j < k and maxHeap:
        starSum -= heapq.heappop(maxHeap)
        j += 1
      # ans 是滚动维护的历史最大值。新候选 starSum 不能改进时保留原值。
      ans = max(ans, starSum)

    return ans

Solution = SolutionV1



# 解法 3 · 快速选择
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-star-sum-of-a-graph.cpp
# Time:  O(n)
# Space: O(n)

import random


# quick select
class SolutionV3(object):
    def maxStarSum(self, vals, edges, k):
        """
        :type vals: List[int]
        :type edges: List[List[int]]
        :type k: int
        :rtype: int
        """
        def nth_element(nums, n, compare=lambda a, b: a < b):
            def tri_partition(nums, left, right, target, compare):
                mid = left
                # 边界自测  令 mid 恰好等于 right，仍会进入循环体。若改变比较符号，最小反例是什么？
                while mid <= right:
                    if nums[mid] == target:
                        mid += 1
                    elif compare(nums[mid], target):
                        nums[left], nums[mid] = nums[mid], nums[left]
                        left += 1
                        mid += 1
                    else:
                        nums[mid], nums[right] = nums[right], nums[mid]
                        right -= 1
                return left, right

            left, right = 0, len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1

        adj = [[] for _ in range(len(vals))]
        for u, v in edges:
            if vals[v] > 0:
                adj[u].append(v)
            if vals[u] > 0:
                adj[v].append(u)
        result = float("-inf")
        for u in range(len(vals)):
            if 1 <= k <= len(adj[u]):
                nth_element(adj[u], k-1, lambda a, b: vals[a] > vals[b])
            result = max(result, vals[u]+sum(vals[adj[u][i]] for i in range(min(k, len(adj[u])))))
        return result
