# LeetCode 3414 · 不重叠区间的最大得分 / Maximum Score of Non-overlapping Intervals · Hard
# 配套笔记  ../LT_3414_动态规划_不重叠区间的最大得分.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]] → [2,3]
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #780
# https://leetcode.cn/problems/maximum-score-of-non-overlapping-intervals/
# 排序 + 二分查找 + 动态规划、记忆化、动态规划、二分查找、二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3414.Maximum%20Score%20of%20Non-overlapping%20Intervals/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3414.%20Maximum%20Score%20of%20Non-overlapping%20Intervals
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/d/README.md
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

# 解法 1 · 排序 + 二分查找 + 动态规划
# 在加权区间中选出至多四个互不重叠的区间，使权重和最大，并在同分时取字典序最小的下标序列。 $n≤ 5× 10^4$，子集枚举不可行。 这是带「最多选 $4$ 个」限制的加权区间调度。按左端点排序后，下一个不冲突区间可用二分找到。 状态 $(i,k)$ 表示从第 $i$ 个区间起还能再选 $k$ 个。转移为「跳过」或「选中并跳到 $nxt[i]$」。同时比较权重与下标序列，保证字典序最小。 我们先把区间复制出来并记下原始下标，再按左端点从小到大排序。对每个区间 $i$，用二分找到第一个左端点严格大于 $i$ 右端点的位置 $nxt[i]$（端点重合视为重叠）。 令 $f[i][k]$ 表示从第 $i$ 个区间起最多再选 $k$ 个区间能得到的最大权重，并用 $g[i][k]$ 保存对应的字典序最小下标序列。从后往前转移：不选第 $i$ 个区间则继承 $f[i+1][k]$；选中则把原始下标插入 $g[nxt[i]][k-1]$，并加上当前权重。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。最多选择 4 个区间，插入与比较下标序列的代价可视为常数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3414.Maximum%20Score%20of%20Non-overlapping%20Intervals/README.md
class SolutionV1:
    def maximumWeight(self, intervals: list[list[int]]) -> list[int]:
        n = len(intervals)
        arr = [[e[0], e[1], e[2], i] for i, e in enumerate(intervals)]
        # 1. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        arr.sort()
        nxt = [0] * n
        for i in range(n):
            l, r = i + 1, n
            while l < r:
                mid = (l + r) >> 1
                if arr[mid][0] > arr[i][1]:
                    r = mid
                else:
                    l = mid + 1
            nxt[i] = l
        f = [[0] * 5 for _ in range(n + 1)]
        g = [[[] for _ in range(5)] for _ in range(n + 1)]
        for i in range(n - 1, -1, -1):
            for k in range(1, 5):
                s1, a1 = f[i + 1][k], g[i + 1][k]
                a2 = g[nxt[i]][k - 1][:]
                x = arr[i][3]
                j = 0
                while j < len(a2) and a2[j] < x:
                    j += 1
                a2.insert(j, x)
                s2 = f[nxt[i]][k - 1] + arr[i][2]
                if s2 > s1 or (s2 == s1 and a2 < a1):
                    f[i][k] = s2
                    # 2. 样例 1 中的一步  k=2, a2=[1,3] → g[2][2]=[1,3]。
                    g[i][k] = a2
                else:
                    f[i][k] = s1
                    g[i][k] = a1
        # 3. 需要交出的状态是 g[0][4]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return g[0][4]

# 解法 2 · 记忆化、动态规划、二分查找
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3414.%20Maximum%20Score%20of%20Non-overlapping%20Intervals
from dataclasses import dataclass


@dataclass(frozen=True)
class TV2:
  weight: int
  selected: tuple[int]

  def __iter__(self):
    yield self.weight
    yield self.selected


class SolutionV2:
  def maximumWeight(self, intervals: list[list[int]]) -> list[int]:
    intervals = sorted((*interval, i) for i, interval in enumerate(intervals))

    @functools.lru_cache(None)
    def dp(i: int, quota: int) -> TV2:
      """
      Returns the maximum weight and the selected intervals for intervals[i..n),
      where `quota` is the number of intervals that can be selected.
      """
      if i == len(intervals) or quota == 0:
        return TV2(0, ())

      skip = dp(i + 1, quota)

      _, r, weight, originalIndex = intervals[i]
      # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
      j = bisect.bisect_right(intervals, (r, math.inf))
      nextRes = dp(j, quota - 1)
      pick = TV2(weight + nextRes.weight,
               sorted((originalIndex, *nextRes.selected)))
      return (pick if (pick.weight > skip.weight or
                       pick.weight == skip.weight and pick.selected < skip.selected)
              else skip)

    return list(dp(0, 4).selected)

# 解法 3 · 二分查找、排序
# 本题是 1235. 规划兼职工作 的带约束版本，请先完成那题，并阅读 我的题解。 本题约束至多选 $4$ 个区间，那么在 1235 题的基础上，额外加个参数（维度）$j$，即定义 $f[i+1][j]$ 表示在下标 $[0,i]$ 中选至多 $j$ 个不重叠区间的最大总和。（这些区间已按照右端点排序） 和 1235 题一样，状态转移方程为 $$ f[i+1][j] = max(f[i][j], f[k+1][j-1]+weight_i) $$ 其中 $k$ 是最大的满足右端点严格小于第 $i$ 个区间左端点的区间下标，不存在时为 $-1$。 初始值 $f[0][j]=0$，答案为 $f[n][4]$。 本题需要额外维护所选区间的字典序最小下标序列。我们可以在 $f$ 中额外维护下标数组，并修改计算 $max$ 的逻辑，具体见代码。
# 时间复杂度：O(n(log n + k^2))，其中 n 是 nums 的长度，k=4。注意下标排序是 O(k) 的，因为最后一个数前面的数都是有序的，而标准库在处理小数组时，用到的排序是插入排序，在这种情况下插入排序是 O(k) 的。 空间复杂度：O(nk^2)。有 O(nk) 个状态，每个状态需要 O(k) 的空间保存下标列表。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/d/README.md
class SolutionV3:
    def maximumWeight(self, intervals: List[List[int]]) -> List[int]:
        a = [(r, l, weight, i) for i, (l, r, weight) in enumerate(intervals)]
        a.sort(key=lambda t: t[0])  # 按照右端点排序
        f = [[(0, []) for _ in range(5)] for _ in range(len(intervals) + 1)]
        for i, (r, l, weight, idx) in enumerate(a):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            k = bisect_left(a, (l,), hi=i)  # hi=i 表示二分上界为 i（默认为 n）
            for j in range(1, 5):
                # 为什么是 f[k] 不是 f[k+1]：上面算的是 >= l，-1 后得到 < l，但由于还要 +1，抵消了
                s2, id2 = f[k][j - 1]
                # 注意这里是减去 weight，这样取 min 后相当于计算的是最大和
                f[i + 1][j] = min(f[i][j], (s2 - weight, sorted(id2 + [idx])))
        # 需要交出的状态是 f[-1][4][1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1][4][1]

Solution = SolutionV1
