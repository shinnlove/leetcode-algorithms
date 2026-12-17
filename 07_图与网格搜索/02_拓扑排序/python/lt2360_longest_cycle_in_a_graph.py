# LeetCode 2360 · 图中的最长环 / Longest Cycle in a Graph · Hard
# 配套笔记  ../LT_2360_图与网格搜索_图中的最长环.md
# 手算样例 1（参数列表 → 参考结果）  [[2,-1,3,1]] → -1
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1576
# https://leetcode.cn/problems/longest-cycle-in-a-graph/
# 遍历出发点
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2360.Longest%20Cycle%20in%20a%20Graph/README.md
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

# 解法 1 · 遍历出发点
# 每个点至多一条出边，图由链指向环组成。 $n ≤ 10^5$，从每个未访点沿唯一后继走即可。 沿途标记访问并记下路径。若停在未定义后继则无环；若停在本路径中的点，则从该点到路径末尾即一环，用其长度更新答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2360.Longest%20Cycle%20in%20a%20Graph/README.md
class SolutionV1:
    def longestCycle(self, edges: list[int]) -> int:
        n = len(edges)
        # 1. 样例 1 中的一步  n=4 → vis=[False,False,False,False]。
        vis = [False] * n
        ans = -1
        for i in range(n):
            if vis[i]:
                continue
            j = i
            cycle = []
            while j != -1 and not vis[j]:
                # 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                vis[j] = True
                cycle.append(j)
                j = edges[j]
            if j == -1:
                continue
            m = len(cycle)
            k = next((k for k in range(m) if cycle[k] == j), inf)
            # 3. ans 是滚动维护的历史最大值。新候选 m - k 不能改进时保留原值。
            ans = max(ans, m - k)
        return ans

Solution = SolutionV1
