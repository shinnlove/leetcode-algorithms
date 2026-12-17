# LeetCode 2830 · 销售利润最大化 / Maximize the Profit as the Salesman · Medium
# 配套笔记  ../LT_2830_二分查找_销售利润最大化.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[0,0,1],[0,2,2],[1,3,2]]] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1630
# https://leetcode.cn/problems/maximize-the-profit-as-the-salesman/
# 排序 + 二分查找 + 动态规划、动态规划、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2830.Maximize%20the%20Profit%20as%20the%20Salesman/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2830.%20Maximize%20the%20Profit%20as%20the%20Salesman
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/359/c/README.md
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
# 房屋不能重叠出售，要约之间存在先后约束。按结束位置排序后， $f[i]$ 表示前 $i$ 个要约的最大收益：不选第 $i$ 个则继承 $f[i-1]$，选则需找到最后一个结束位置不超过其起点的要约。结束位置单调，故该前驱可用二分在 $O(log n)$ 内定位。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是购买要约的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2830.Maximize%20the%20Profit%20as%20the%20Salesman/README.md
class SolutionV1:
    def maximizeTheProfit(self, n: int, offers: list[list[int]]) -> int:
        offers.sort(key=lambda x: x[1])
        # 1. 样例 1 中的一步  offers=[[0,0,1],[0,2,2],[1,3,2]] → f=[0,0,0,0]。
        f = [0] * (len(offers) + 1)
        g = [x[1] for x in offers]
        for i, (s, _, v) in enumerate(offers, 1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(g, s)
            # 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i - 1], f[j] + v)
        return f[-1]

# 解法 2 · 动态规划
# 时间 O(n + ／offers／)，空间 O(n + ／offers／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2830.%20Maximize%20the%20Profit%20as%20the%20Salesman
class SolutionV2:
  def maximizeTheProfit(self, n: int, offers: list[list[int]]) -> int:
    # dp[i] := the maximum amount of gold of selling the first i houses
    dp = [0] * (n + 1)
    endToStartAndGolds = [[] for _ in range(n)]

    for start, end, gold in offers:
      endToStartAndGolds[end].append((start, gold))

    for end in range(1, n + 1):
      # Get at least the same gold as selling the first `end - 1` houses.
      dp[end] = dp[end - 1]
      for start, gold in endToStartAndGolds[end - 1]:
        # 写入 dp[end] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        dp[end] = max(dp[end], dp[start] + gold)

    return dp[n]

# 解法 3 · 状态递推
# 详见 动态规划入门：从记忆化搜索到递推【基础算法精讲 17】 定义 $f[i+1]$ 表示销售编号不超过 $i$ 的房屋的最大盈利。 考虑编号为 $i$ 的房屋卖或不卖： - 不卖，有 $f[i+1]=f[i]$。 - 卖，那么遍历所有 $end_j=i$ 的购买请求，有 $f[i+1] = max (f[start_j]+gold_j)$。为了方便遍历，可以先把所有 $end$ 相同的数据归类。 - 两种情况取最大值。 初始值 $f[0]=0$。 最终答案为 $f[n]$。
# 时间复杂度：O(n+m)，其中 m 为 offers 的长度。 空间复杂度：O(n+m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/359/c/README.md
class SolutionV3:
    def maximizeTheProfit(self, n: int, offers: List[List[int]]) -> int:
        groups = [[] for _ in range(n)]
        for start, end, gold in offers:
            groups[end].append((start, gold))

        f = [0] * (n + 1)
        for end, g in enumerate(groups):
            f[end + 1] = f[end]
            for start, gold in g:
                # 写入 f[end + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[end + 1] = max(f[end + 1], f[start] + gold)
        return f[n]

Solution = SolutionV1
