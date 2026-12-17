# LeetCode 2110 · 股票平滑下跌阶段的数目 / Number of Smooth Descent Periods of a Stock · Medium
# 配套笔记  ../LT_2110_滑动窗口_股票平滑下跌阶段的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,1,4]] → 7
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1145
# https://leetcode.cn/problems/number-of-smooth-descent-periods-of-a-stock/
# 双指针、动态规划、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2110.Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2110.%20Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/272/c/2110.md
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
# 平滑下降阶段是一段连续下标，且相邻元素恰好相差 $1$。长度为 $L$ 的阶段包含 $L(L+1)/2$ 个非空子段。若枚举所有子数组再验证，时间为 $O(n^2)$，在 $n≤ 10^5$ 时不可行。 最长平滑段互不重叠、可贪心切分：从左端尽量向右延伸，直到相邻差不再为 $1$，该段的子段数可直接用公式计算。 双指针 $i$、 $j$ 划出每一段，累加三角形数后再从 $j$ 开始下一段。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2110.Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock/README.md
class SolutionV1:
    def getDescentPeriods(self, prices: list[int]) -> int:
        ans = 0
        i, n = 0, len(prices)
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            j = i + 1
            while j < n and prices[j - 1] - prices[j] == 1:
                # 2. 样例 1 中的一步  j=1 → j=2。
                j += 1
            cnt = j - i
            ans += (1 + cnt) * cnt // 2
            i = j
        return ans

# 解法 2 · 动态规划
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2110.%20Number%20of%20Smooth%20Descent%20Periods%20of%20a%20Stock
class SolutionV2:
  def getDescentPeriods(self, prices: list[int]) -> int:
    ans = 1  # prices[0]
    dp = 1

    for i in range(1, len(prices)):
      if prices[i] == prices[i - 1] - 1:
        dp += 1
      else:
        dp = 1
      # 本轮对 ans 的贡献是 dp。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += dp

    return ans

# 解法 3 · 状态递推
# 题意：计算 $prices$ 有多少个连续子数组是连续递减的。
# 时间复杂度：O(n)，其中 n 是 prices 的长度。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/272/c/2110.md
class SolutionV3:
    def getDescentPeriods(self, prices: List[int]) -> int:
        ans = dec = 0
        for i, p in enumerate(prices):
            if i > 0 and p == prices[i - 1] - 1:
                dec += 1  # 连续递减
            else:
                dec = 1  # 连续递减中断，重新统计
            ans += dec  # dec 是右端点为 i 的连续递减子数组个数
        return ans

Solution = SolutionV1
