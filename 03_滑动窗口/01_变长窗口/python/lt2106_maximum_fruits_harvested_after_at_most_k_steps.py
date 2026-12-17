# LeetCode 2106 · 摘水果 / Maximum Fruits Harvested After at Most K Steps · Hard
# 配套笔记  ../LT_2106_滑动窗口_摘水果.md
# 手算样例 1（参数列表 → 参考结果）  [[[2,8],[6,3],[8,6]],5,4] → 9
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1487
# https://leetcode.cn/problems/maximum-fruits-harvested-after-at-most-k-steps/
# 双指针、前缀和、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2106.Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2106.%20Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/271/d/2106.md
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

# 解法 1 · 双指针
# 水果位置有序，最优路线必是某一闭区间 $[l,r]$：先走到较近端再折返覆盖另一端，步数为 $r-l+min(|startPos-l|,|r-startPos|)$。若枚举全部端点再求和，区间数为 $O(n^2)$，在 $n≤ 10^5$ 时不可行。 固定右端 $r$ 并将左端右移时，该步数单调不增，因此可用双指针找到所有步数不超过 $k$ 的最大窗口，窗口内水果量和随指针增减维护。 为此用 $i$、 $j$ 扫描 $fruits$，累加 $s$，当区间步数超过 $k$ 时右移 $i$ 并减去左侧水果，同时记录 $s$ 的最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2106.Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps/README.md
class SolutionV1:
    def maxTotalFruits(self, fruits: list[list[int]], startPos: int, k: int) -> int:
        ans = i = s = 0
        for j, (pj, fj) in enumerate(fruits):
            # 1. 本轮对 s 的贡献是 fj。手推时保留累加前后的两个值，检查是否多算了一次。
            s += fj
            while (
                i <= j
                and pj
                - fruits[i][0]
                + min(abs(startPos - fruits[i][0]), abs(startPos - fruits[j][0]))
                > k
            ):
                # 2. 样例 1 中的一步  s=11, fruits[0][1]=8, i=0 → s=3。
                s -= fruits[i][1]
                i += 1
            # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, s)
        return ans

# 解法 2 · 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2106.%20Maximum%20Fruits%20Harvested%20After%20at%20Most%20K%20Steps
class SolutionV2:
  def maxTotalFruits(
      self,
      fruits: list[list[int]],
      startPos: int,
      k: int,
  ) -> int:
    ans = 0
    maxRight = max(startPos, fruits[-1][0])
    amounts = [0] * (1 + maxRight)
    for position, amount in fruits:
      amounts[position] = amount
    prefix = list(itertools.accumulate(amounts, initial=0))

    def getFruits(leftSteps: int, rightSteps: int) -> int:
      l = max(0, startPos - leftSteps)
      r = min(maxRight, startPos + rightSteps)
      return prefix[r + 1] - prefix[l]

    # Go right first.
    for rightSteps in range(min(maxRight - startPos, k) + 1):
      leftSteps = max(0, k - 2 * rightSteps)  # Turn left
      # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, getFruits(leftSteps, rightSteps))

    # Go left first.
    for leftSteps in range(min(startPos, k) + 1):
      rightSteps = max(0, k - 2 * leftSteps)  # Turn right
      ans = max(ans, getFruits(leftSteps, rightSteps))

    return ans

# 解法 3 · 二分查找
# 由于只能一步步地走，我们移动的范围必然是一段连续的区间。我们可以枚举区间的右端点，也就是往右最远摘的水果。 如果反复左右移动，会白白浪费移动次数，所以最优方案要么先向右再向左，要么先向左再向右（或者向一个方向走到底）。 设向左走最远可以到达 $fruits[left][0]$，其中 $left$ 是最小的满足 $$ fruits[left][0]≥ startPos-k $$ 的下标。 枚举区间的右端点 $right$，也就是往右最远摘的水果为 $fruits[right]$。当 $right$ 增大时，$left$ 要么不变，要么增大，因此可以用 滑动窗口【基础算法精讲 03】解决。
# n 个已排序水果位置。枚举端点并二分另一端，加前缀和，总 O(n log n) 时间、O(n) 空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/271/d/2106.md
class SolutionV3:
    def maxTotalFruits(self, fruits: List[List[int]], startPos: int, k: int) -> int:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        left = bisect_left(fruits, [startPos - k])  # 向左最远能到 fruits[left][0]
        # 1. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
        right = bisect_left(fruits, [startPos + 1])  # 位置 <= startPos 的最大下标 + 1
        ans = s = sum(f[1] for f in fruits[left: right])  # 从 fruits[left][0] 到 startPos 的水果数
        # 枚举最右走到 fruits[right][0]
        while right < len(fruits) and fruits[right][0] <= startPos + k:
            # 2. 本轮对 s 的贡献是 fruits[right][1]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += fruits[right][1]
            while fruits[right][0] * 2 - fruits[left][0] - startPos > k and \
                  fruits[right][0] - fruits[left][0] * 2 + startPos > k:
                s -= fruits[left][1]  # fruits[left][0] 太远了
                left += 1
            # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, s)  # 更新答案最大值
            right += 1  # 继续枚举下一个最右位置
        return ans

Solution = SolutionV1
