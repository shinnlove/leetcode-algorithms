# LeetCode 3362 · 零数组变换 III / Zero Array Transformation III · Medium
# 配套笔记  ../LT_3362_堆与TopK_零数组变换_III.md
# 手算样例 1（参数列表 → 参考结果）  [[2,0,2],[[0,2],[0,2],[1,1]]] → 1
# 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
# 09_堆与TopK / 04_堆辅助贪心 · 全局 #822
# https://leetcode.cn/problems/zero-array-transformation-iii/
# 贪心 + 差分数组 + 优先队列、BFS、排序、有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3362.Zero%20Array%20Transformation%20III/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3362.%20Zero%20Array%20Transformation%20III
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 贪心 + 差分数组 + 优先队列
# 与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 $i$ 需要至少 $nums[i]$ 次覆盖，否则无解。 按左端排序后扫描 $i$：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 $i$ 的最晚结束区间。 最晚结束的区间对后续更有用，因此贪心保留它们到不得不取之时。差分数组在 $r+1$ 处回退覆盖。堆中剩余即为未使用的询问数。 我们希望尽可能多地「移除」区间查询，但又要保证对每个位置 $i$ 来说，被选中、覆盖到它的查询次数 $s(i)$ 至少达到原数组值 $nums[i]$，这样才能把该位置的值“减”到 0 或以下。如果对于某个位置 $i$ 无法满足 $s(i)≥nums[i]$，就说明再多选任何查询都不可能让该位置归零，返回 $-1$。
# 时间复杂度 O(n + m log m)，空间复杂度 O(n + m)。其中 n 是数组的长度，而 m 是查询的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3362.Zero%20Array%20Transformation%20III/README.md
class SolutionV1:
    def maxRemoval(self, nums: list[int], queries: list[list[int]]) -> int:
        # 1. 先确定 queries 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        queries.sort()
        pq = []
        # 2. 样例 1 中的一步  nums=[2,0,2] → d=[0,0,0,0]。
        d = [0] * (len(nums) + 1)
        s = j = 0
        for i, x in enumerate(nums):
            # 3. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += d[i]
            while j < len(queries) and queries[j][0] <= i:
                heappush(pq, -queries[j][1])
                j += 1
            while s < x and pq and -pq[0] >= i:
                # 4. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                s += 1
                d[-heappop(pq) + 1] -= 1
            if s < x:
                return -1
        return len(pq)

# 解法 2 · BFS、排序、有序集合
# 时间 O(n + qlog q)，空间 O(q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3362.%20Zero%20Array%20Transformation%20III
from sortedcontainers import SortedList


class SolutionV2:
  def maxRemoval(self, nums: list[int], queries: list[list[int]]) -> int:
    q = collections.deque(sorted(queries))
    available = SortedList()  # available `r`s
    running = SortedList()  # running `r`s

    for i, num in enumerate(nums):
      while q and q[0][0] <= i:
        available.add(q.popleft()[1])
      while running and running[0] < i:
        running.pop(0)
      while num > len(running):
        if not available or available[-1] < i:
          return -1
        running.add(available.pop())

    return len(available)

Solution = SolutionV1
