# LeetCode 3208 · 交替组 II / Alternating Groups II · Medium
# 配套笔记  ../LT_3208_滑动窗口_交替组_II.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,0,1,0],3] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1013
# https://leetcode.cn/problems/alternating-groups-ii/
# 一次遍历、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3208.Alternating%20Groups%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3208.%20Alternating%20Groups%20II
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

# 解法 1 · 一次遍历
# 组长度变为给定的 $k$，且 $n≤ 10^5$。若对每个起点再扫 $k$ 格，则时间达 $O(nk)$，无法接受。 与长度为 $3$ 时相同，交替性是一段连续性质：把环展开为 $2n$，维护当前交替段长度 $cnt$，在 $i≥ n$ 且 $cnt≥ k$ 时计数。每个右端点 $O(1)$ 判定，总时间线性。 我们可以将环展开成一个长度为 $2n$ 的数组，然后从左到右遍历这个数组，用一个变量 $cnt$ 记录当前交替组的长度，如果遇到了相同的颜色，就将 $cnt$ 重置为 $1$，否则将 $cnt$ 加一。如果 $cnt ≥ k$，并且当前位置 $i$ 大于等于 $n$，那么就找到了一个交替组，答案加一。 遍历结束后，返回答案即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 colors 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3208.Alternating%20Groups%20II/README.md
class SolutionV1:
    def numberOfAlternatingGroups(self, colors: list[int], k: int) -> int:
        n = len(colors)
        ans = cnt = 0
        for i in range(n << 1):
            if i and colors[i % n] == colors[(i - 1) % n]:
                cnt = 1
            else:
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            ans += i >= n and cnt >= k
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3208.%20Alternating%20Groups%20II
class SolutionV2:
  def numberOfAlternatingGroups(self, colors: list[int], k: int) -> int:
    n = len(colors)
    ans = 0
    alternating = 1

    for i in range(n + k - 2):
      alternating = (1 if colors[i % n] == colors[(i - 1) % n]
                     else alternating + 1)
      if alternating >= k:
        # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 1

    return ans

Solution = SolutionV1
