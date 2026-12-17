# LeetCode 3652 · 按策略买卖股票的最佳时机 / Best Time to Buy and Sell Stock using Strategy · Medium
# 配套笔记  ../LT_3652_滑动窗口_按策略买卖股票的最佳时机.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,8],[-1,0,1],2] → 10
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #954
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-using-strategy/
# 前缀和 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3652.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20using%20Strategy/README.md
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

# 解法 1 · 前缀和 + 枚举
# 原策略的利润是 $\sum prices[i]·strategy[i]$。一次修改把长 $k$ 的窗口改成前半为 $0$、后半为 $1$。枚举窗口后重算整段为线性，总复杂度过高。 用 $s$ 记策略利润前缀， $t$ 记价格前缀。改写窗口 $[i-k,i)$ 等于先减去原窗口利润，再补上后 $k/2$ 天的价格和。 枚举右端 $i≥ k$，用 $s[n]-(s[i]-s[i-k])+(t[i]-t[i-k/2])$ 更新答案。不修改的情况即 $s[n]$。 我们用一个数组 $s$ 来表示前缀和，其中 $s[i]$ 表示前 $i$ 天的利润和，即 $s[i] = \sum_{j=0}^{i-1} prices[j] × strategy[j]$。我们还用一个数组 $t$ 来表示前缀和，其中 $t[i]$ 表示前 $i$ 天的股票价格和，即 $t[i] = \sum_{j=0}^{i-1} prices[j]$。 初始时，最大利润为 $s[n]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3652.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20using%20Strategy/README.md
class SolutionV1:
    def maxProfit(self, prices: list[int], strategy: list[int], k: int) -> int:
        n = len(prices)
        # 1. 样例 1 中的一步  n=3 → s=[0,0,0,0]。
        s = [0] * (n + 1)
        t = [0] * (n + 1)
        for i, (a, b) in enumerate(zip(prices, strategy), 1):
            s[i] = s[i - 1] + a * b
            t[i] = t[i - 1] + a
        ans = s[n]
        for i in range(k, n + 1):
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, s[n] - (s[i] - s[i - k]) + t[i] - t[i - k // 2])
        return ans

Solution = SolutionV1
