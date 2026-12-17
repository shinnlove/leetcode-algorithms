# LeetCode 911 · 在线选举 / Online Election · Medium
# 配套笔记  ../LT_0911_数据结构设计_在线选举.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1610
# https://leetcode.cn/problems/online-election/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0911.Online%20Election/README.md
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

# 解法 1 · 二分查找
# 查询时刻 $t$ 的领先者，票数随投票变化。每次从前往后扫到 $t$ 为线性，查询次数较多时偏慢。 $times$ 严格递增，可预处理每个投票时刻的胜者：平票时取最近投票人。 查询时二分找到 $≤ t$ 的最后一次投票，直接返回该时刻记录的胜者。
# 时间复杂度方面，初始化时，我们需要 O(n) 的时间，查询时，我们需要 O(log n) 的时间。空间复杂度为 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0911.Online%20Election/README.md
class TopVotedCandidateV1:

    def __init__(self, persons: list[int], times: list[int]):
        cnt = Counter()
        self.times = times
        self.wins = []
        cur = 0
        for p in persons:
            cnt[p] += 1
            if cnt[cur] <= cnt[p]:
                cur = p
            self.wins.append(cur)

    def q(self, t: int) -> int:
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        i = bisect_right(self.times, t) - 1
        return self.wins[i]


# Your TopVotedCandidateV1 object will be instantiated and called as such:
# obj = TopVotedCandidateV1(persons, times)
# param_1 = obj.q(t)

TopVotedCandidate = TopVotedCandidateV1
