# LeetCode 2673 · 使二叉树所有路径值相等的最小代价 / Make Costs of Paths Equal in a Binary Tree · Medium
# 配套笔记  ../LT_2673_二叉树与多叉树_使二叉树所有路径值相等的最小代价.md
# 手算样例 1（参数列表 → 参考结果）  [7,[1,5,2,2,3,3,1]] → 6
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1929
# https://leetcode.cn/problems/make-costs-of-paths-equal-in-a-binary-tree/
# 贪心、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2673.Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2673.%20Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree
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

# 解法 1 · 贪心
# 只能增加节点值，使根到所有叶的路径和相等。自顶向下无法知道子树还差多少；路径和相等当且仅当每个内部节点的两棵子树叶路径和相等。 自底向上：左右孩子代价之差必须补在较小一侧，次数即绝对值；再把较大一侧累加到父节点，作为该子树统一叶路径和。完全二叉树可用下标遍历。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2673.Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree/README.md
class SolutionV1:
    def minIncrements(self, n: int, cost: list[int]) -> int:
        ans = 0
        for i in range(n >> 1, 0, -1):
            l, r = i << 1, i << 1 | 1
            # 样例 1 中的一步  ans=0, cost[5]=3, l=6 → ans=2。
            ans += abs(cost[l - 1] - cost[r - 1])
            cost[i - 1] += max(cost[l - 1], cost[r - 1])
        return ans

# 解法 2 · 状态递推
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2673.%20Make%20Costs%20of%20Paths%20Equal%20in%20a%20Binary%20Tree
class SolutionV2:
  def minIncrements(self, n: int, cost: list[int]) -> int:
    ans = 0

    for i in range(n // 2 - 1, -1, -1):
      l = i * 2 + 1
      r = i * 2 + 2
      # 本轮对 ans 的贡献是 abs(cost[l] - cost[r])。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += abs(cost[l] - cost[r])
      # Record the information in the parent from the children. So, there's need to actually
      # update the values in the children.
      cost[i] += max(cost[l], cost[r])

    return ans

Solution = SolutionV1
