# LeetCode 3356 · 零数组变换 II / Zero Array Transformation II · Medium
# 配套笔记  ../LT_3356_二分查找_零数组变换_II.md
# 手算样例 1（参数列表 → 参考结果）  [[2,0,2],[[0,2,1],[0,2,1],[1,1,3]]] → 2
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #652
# https://leetcode.cn/problems/zero-array-transformation-ii/
# 差分数组 + 二分查找、逐项迭代、0-1 背包
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3356.Zero%20Array%20Transformation%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3356.%20Zero%20Array%20Transformation%20II
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/441/c/README.md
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

# 解法 1 · 差分数组 + 二分查找
# 与 I 不同，询问带权且必须取前缀中最短的一段。前缀越长越容易归零，存在单调性。 对长度 $k$ 做可行性判定时，仍用差分数组写入前 $k$ 个 $[l,r,val]$，再检查覆盖是否处处足够。 二分最小可行 $k$；若 $m$ 个仍不够则返回 $-1$。 我们注意到，查询的个数越多，越容易使得数组变成零数组，这存在单调性。因此，我们可以二分枚举查询的个数，判断在前 k 个查询下，是否可以将数组变成零数组。 我们定义二分查找的左边界 $l$ 和右边界 $r$，初始时 $l = 0$, $r = m + 1$，其中 $m$ 是查询的个数。我们定义一个函数 $check(k)$，表示在前 $k$ 个查询下，是否可以将数组变成零数组。我们可以使用差分数组来维护每个元素的值。 定义一个长度为 $n + 1$ 的数组 $d$，初始值全部为 $0$。
# 时间复杂度 O((n + m) log m)，空间复杂度 O(n)。其中 n 和 m 分别为数组 nums 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3356.Zero%20Array%20Transformation%20II/README.md
class SolutionV1:
    def minZeroArray(self, nums: list[int], queries: list[list[int]]) -> int:
        def check(k: int) -> bool:
            # 1. 样例 1 中的一步  nums=[2,0,2] → d=[0,0,0,0]。
            d = [0] * (len(nums) + 1)
            for l, r, val in queries[:k]:
                d[l] += val
                d[r + 1] -= val
            s = 0
            for x, y in zip(nums, d):
                # 2. 本轮对 s 的贡献是 y。手推时保留累加前后的两个值，检查是否多算了一次。
                s += y
                if x > s:
                    return False
            return True

        m = len(queries)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        l = bisect_left(range(m + 1), True, key=check)
        return -1 if l > m else l

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3356.%20Zero%20Array%20Transformation%20II
class SolutionV2:
  def minZeroArray(self, nums: list[int], queries: list[list[int]]) -> int:
    line = [0] * (len(nums) + 1)
    decrement = 0
    k = 0

    for i, num in enumerate(nums):
      while decrement + line[i] < num:
        if k == len(queries):
          return -1
        l, r, val = queries[k]
        k += 1
        # 边界自测  令 r 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
        if r < i:
          continue
        line[max(l, i)] += val
        line[r + 1] -= val
      decrement += line[i]

    return k


Solution = SolutionV1
