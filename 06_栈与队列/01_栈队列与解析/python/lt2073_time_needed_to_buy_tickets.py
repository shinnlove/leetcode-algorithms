# LeetCode 2073 · 买票需要的时间 / Time Needed to Buy Tickets · Easy
# 配套笔记  ../LT_2073_栈与队列_买票需要的时间.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,2],2] → 6
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #754
# https://leetcode.cn/problems/time-needed-to-buy-tickets/
# 一次遍历、Queue
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2073.Time%20Needed%20to%20Buy%20Tickets/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-buy-tickets.md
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
# 队列循环购票，直接模拟最坏 $O(\sum tickets)$。观察第 $k$ 人买完时：其前面的人至多买 $tickets[k]$ 张，后面的人至多买 $tickets[k]-1$ 张。 对每个人取上述上界与自身需求的较小值再求和，一次遍历即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为队伍的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2073.Time%20Needed%20to%20Buy%20Tickets/README.md
class SolutionV1:
    def timeRequiredToBuy(self, tickets: list[int], k: int) -> int:
        ans = 0
        for i, x in enumerate(tickets):
            # 样例 1 中的一步  ans=0, x=2, i=0 → ans=2。
            ans += min(x, tickets[k] if i <= k else tickets[k] - 1)
        return ans

# 解法 2 · Queue
# We can simulate the ticket buying process exactly as described. People stand in a queue, and each person buys one ticket at a time before going to the back of the line. We continue this process until the person at position `k` has bought all their tickets. Using a queue data structure naturally models this behavior. We track each person's index and decrement their remaining tickets each time they reach the front. When someo…
# 时间: O(n * m) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-buy-tickets.md
class SolutionV2:
    def timeRequiredToBuy(self, tickets: List[int], k: int) -> int:
        n = len(tickets)
        q = deque()

        for i in range(n):
            q.append(i)

        time = 0
        while q:
            time += 1
            cur = q.popleft()
            tickets[cur] -= 1
            if tickets[cur] == 0:
                if cur == k:
                    return time
            else:
                q.append(cur)
        return time

Solution = SolutionV1
