# LeetCode 2424 · 最长上传前缀 / Longest Uploaded Prefix · Medium
# 配套笔记  ../LT_2424_数据结构设计_最长上传前缀.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1688
# https://leetcode.cn/problems/longest-uploaded-prefix/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2424.Longest%20Uploaded%20Prefix/README.md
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

# 解法 1 · 模拟
# 上传与查询各至多 $2× 10^5$ 次，每次不能扫描 $[1,n]$。最长前缀是从 $1$ 起连续已上传的最大 $r$，新视频只有接到 $r+1$ 时才会推动 $r$。 用集合记录已上传编号，变量 $r$ 为当前前缀。上传后若 $r+1$ 已在集合中则循环递增。每个编号使 $r$ 前进至多一次，均摊 $O(1)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为视频总数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2424.Longest%20Uploaded%20Prefix/README.md
class LUPrefixV1:
    def __init__(self, n: int):
        self.r = 0
        self.s = set()

    def upload(self, video: int) -> None:
        self.s.add(video)
        while self.r + 1 in self.s:
            self.r += 1

    def longest(self) -> int:
        return self.r


# Your LUPrefixV1 object will be instantiated and called as such:
# obj = LUPrefixV1(n)
# obj.upload(video)
# param_2 = obj.longest()

LUPrefix = LUPrefixV1
