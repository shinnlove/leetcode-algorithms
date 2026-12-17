# LeetCode 3668 · 重排完成顺序 / Restore Finishing Order · Easy
# 配套笔记  ../LT_3668_数组与哈希_重排完成顺序.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1,2,5,4],[1,3,4]] → [3,1,4]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1767
# https://leetcode.cn/problems/restore-finishing-order/
# 自定义排序、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3668.Restore%20Finishing%20Order/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/465/a/README.md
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

# 解法 1 · 自定义排序
# $friends$ 是 $order$ 的子序列，要按完赛顺序输出这些好友。 $n≤ 100$，可建 ID 到名次的映射再排序。 字典 $d[x]=i$ 记录完赛名次，对 $friends$ 按 $d[x]$ 排序。 映射保证比较只依赖名次而非 ID 大小。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 order 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3668.Restore%20Finishing%20Order/README.md
class SolutionV1:
    def recoverOrder(self, order: list[int], friends: list[int]) -> list[int]:
        # 样例 1 中的一步  order=[3,1,2,5,4] → d={3:0,1:1,2:2,5:3,4:4}。
        d = {x: i for i, x in enumerate(order)}
        return sorted(friends, key=lambda x: d[x])

# 解法 2 · 逐项维护状态
# 时间复杂度：O(n)，其中 n 是 order 的长度。 空间复杂度：O(n) 或 O(m)，其中 m 是 friends 的长度。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/465/a/README.md
class SolutionV2:
    def recoverOrder(self, order: List[int], friends: List[int]) -> List[int]:
        n = len(order)
        is_friend = [False] * (n + 1)
        for x in friends:
            is_friend[x] = True

        return [x for x in order if is_friend[x]]

Solution = SolutionV1



# 解法 3 · 哈希表
# 时间 O(n + min(8, n))，空间 O(min(8, n))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/restore-finishing-order.cpp
# Time:  O(n + min(8, n))
# Space: O(min(8, n))

# hash table
class SolutionV3(object):
    def recoverOrder(self, order, friends):
        """
        :type order: List[int]
        :type friends: List[int]
        :rtype: List[int]
        """
        lookup = set(friends)
        return [x for x in order if x in lookup]
