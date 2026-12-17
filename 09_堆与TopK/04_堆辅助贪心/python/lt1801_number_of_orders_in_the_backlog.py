# LeetCode 1801 · 积压订单中的订单总数 / Number of Orders in the Backlog · Medium
# 配套笔记  ../LT_1801_堆与TopK_积压订单中的订单总数.md
# 手算样例 1（参数列表 → 参考结果）  [[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]] → 6
# 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
# 09_堆与TopK / 04_堆辅助贪心 · 全局 #1860
# https://leetcode.cn/problems/number-of-orders-in-the-backlog/
# 优先队列（大小根堆） + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md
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

# 解法 1 · 优先队列（大小根堆） + 模拟
# 每笔订单都可能与当前积压中价格更优的对手盘成交，剩余部分再进入积压。若每次成交都线性扫描全部积压订单，单次匹配可至 $O(n)$，整体为 $O(n^2)$。 $n ≤ 10^5$，无法接受。 采购只要不高于报价的最低卖单，销售只要不低于报价的最高买单。为此分别用小根堆维护卖单、大根堆维护买单，堆顶即当前最优对手价。按输入顺序弹出并扣减数量，未成交部分再入堆，最后统计两堆剩余数量并对 $10^9+7$ 取模。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是 orders 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md
class SolutionV1:
    def getNumberOfBacklogOrders(self, orders: list[list[int]]) -> int:
        buy, sell = [], []
        for p, a, t in orders:
            if t == 0:
                while a and sell and sell[0][0] <= p:
                    x, y = heappop(sell)
                    # 1. 边界自测  令 a 恰好等于 y，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if a >= y:
                        a -= y
                    else:
                        heappush(sell, (x, y - a))
                        a = 0
                if a:
                    # 2. 样例 1 中的一步  buy=[], p=10, a=5 → buy=[(-10,5)]。
                    heappush(buy, (-p, a))
            else:
                while a and buy and -buy[0][0] >= p:
                    x, y = heappop(buy)
                    if a >= y:
                        a -= y
                    else:
                        heappush(buy, (x, y - a))
                        a = 0
                if a:
                    heappush(sell, (p, a))
        mod = 10**9 + 7
        return sum(v[1] for v in buy + sell) % mod

Solution = SolutionV1
