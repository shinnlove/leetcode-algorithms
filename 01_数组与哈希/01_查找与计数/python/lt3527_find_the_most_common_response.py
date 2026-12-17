# LeetCode 3527 · 找到最常见的回答 / Find the Most Common Response · Medium
# 配套笔记  ../LT_3527_数组与哈希_找到最常见的回答.md
# 手算样例 1（参数列表 → 参考结果）  [[["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]] → "good"
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1942
# https://leetcode.cn/problems/find-the-most-common-response/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3527.Find%20the%20Most%20Common%20Response/README.md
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

# 解法 1 · 哈希表
# 同一天的重复回答只计一次，跨天统计出现次数，再取次数最大且字典序最小者。 对每天先用集合去重，再用哈希表累加；最后一遍扫描比较次数与字典序。总长度线性。
# 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 是所有回答的总长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3527.Find%20the%20Most%20Common%20Response/README.md
class SolutionV1:
    def findCommonResponse(self, responses: list[list[str]]) -> str:
        cnt = Counter()
        for ws in responses:
            for w in set(ws):
                # cnt 以 w 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[w] += 1
        ans = responses[0][0]
        for w, x in cnt.items():
            if cnt[ans] < x or (cnt[ans] == x and w < ans):
                ans = w
        return ans

Solution = SolutionV1
