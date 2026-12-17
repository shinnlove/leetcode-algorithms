# LeetCode 121 · 买卖股票的最佳时机 / Best Time to Buy and Sell Stock · Easy
# 配套笔记  ../LT_0121_动态规划_买卖股票的最佳时机.md
# 手算样例 1（参数列表 → 参考结果）  [[7,1,5,3,6,4]] → 5
# 自测  价格只跌时答案为 0。每个卖出日都只能使用此前的买入价。
# 11_动态规划 / 02_状态机与股票 · 全局 #23
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/
# 枚举 + 维护前缀最小值、相邻日收益上的最大子数组、分治合并最低买价与最高卖价
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0121.Best%20Time%20to%20Buy%20and%20Sell%20Stock/README.md
# 本版依据题面条件独立编写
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

# 解法 1 · 枚举 + 维护前缀最小值
# 只能买卖一次，枚举所有买入卖出下标对是 $O(n^2)$； $n$ 可达 $10^5$。对固定卖出日，最优买入价是它之前的最低价。扫描时维护前缀最小值，用当天价格减它更新答案，再把当天纳入前缀最小。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0121.Best%20Time%20to%20Buy%20and%20Sell%20Stock/README.md
class SolutionV1:
    def maxProfit(self, prices: list[int]) -> int:
        ans, mi = 0, inf
        for v in prices:
            # 把今天当作卖出日，历史最低买入价能给出截至今天的最佳买卖差额。
            ans = max(ans, v - mi)
            mi = min(mi, v)
        return ans

# 解法 2 · 相邻日收益上的最大子数组
# 买卖收益等于持有期间每日涨跌之和。维护以今天收盘结尾的最大收益，负收益可以通过今天重新开始交易而清零。
# 时间 O(n)，辅助 O(1)。
# 本版依据题面条件独立编写
class SolutionV2:
    def maxProfit(self, prices):
        ending = best = 0
        for i in range(1, len(prices)):
            a, b = prices[i-1], prices[i]
            ending = max(0, ending + b - a)
            # best 是滚动维护的历史最大值。新候选 ending 不能改进时保留原值。
            best = max(best, ending)
        return best

# 解法 3 · 分治合并最低买价与最高卖价
# 区间返回最低价、最高价和内部最大利润。跨区间交易只能在左半买、右半卖，因此额外候选只有右侧最高价减左侧最低价。
# 时间 O(n)，递归栈 O(log n)。
# 本版依据题面条件独立编写
class SolutionV3:
    def maxProfit(self, prices):
        def split(lo, hi):
            if hi - lo == 1: return prices[lo], prices[lo], 0
            mid = (lo + hi) // 2
            a, b, left = split(lo, mid)
            c, d, right = split(mid, hi)
            return min(a, c), max(b, d), max(left, right, d-a)
        return split(0, len(prices))[2] if prices else 0

Solution = SolutionV1
