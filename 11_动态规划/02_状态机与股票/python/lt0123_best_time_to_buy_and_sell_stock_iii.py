# LeetCode 123 · 买卖股票的最佳时机 III / Best Time to Buy and Sell Stock III · Hard
# 配套笔记  ../LT_0123_动态规划_买卖股票的最佳时机_III.md
# 最多两次交易，跟踪交易次数。
# 手算样例 1（参数列表 → 参考结果）  [[3,3,5,0,0,3,1,4]] → 6
# 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
# 11_动态规划 / 02_状态机与股票 · 全局 #160
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0123.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20III/README.md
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

# 解法 1 · 动态规划
# 最多两笔交易，只区分持股和空仓无法表达交易次数的上限。若三维 DP 记下天数、已完成交易次数与是否持有，空间偏大。注意到合法顺序是「买一、卖一、买二、卖二」，四个变量按这个顺序更新：每一天用已经算好的上一阶段利润转移。同一天买了再卖利润为 $0$，不影响最优。 我们定义以下几个变量，其中： - `f1` 表示第一次买入股票后的最大利润； - `f2` 表示第一次卖出股票后的最大利润； - `f3` 表示第二次买入股票后的最大利润； - `f4` 表示第二次卖出股票后的最大利润。 遍历过程中，直接使用 `f1`, `f2`, `f3`, `f4` 计算，考虑的是在同一天买入和卖出时，收益是 $0$，不会对答案产生影响。 最后返回 `f4` 即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0123.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20III/README.md
class SolutionV1:
    def maxProfit(self, prices: list[int]) -> int:
        f1, f2, f3, f4 = -prices[0], 0, -prices[0], 0
        for price in prices[1:]:
            # 1. f1 是滚动维护的历史最大值。新候选 -price 不能改进时保留原值。
            f1 = max(f1, -price)
            f2 = max(f2, f1 + price)
            # 2. f3 是滚动维护的历史最大值。新候选 f2 - price 不能改进时保留原值。
            f3 = max(f3, f2 - price)
            f4 = max(f4, f3 + price)
        return f4

Solution = SolutionV1
