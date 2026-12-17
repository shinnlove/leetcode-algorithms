# LeetCode 599 · 两个列表的最小索引总和 / Minimum Index Sum of Two Lists · Easy
# 配套笔记  ../LT_0599_数组与哈希_两个列表的最小索引总和.md
# 手算样例 2（参数列表 → 参考结果）  [["Shogun","Tapioca Express","Burger King","KFC"],["KFC","Shogun","Burger King"]] → ["Shogun"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1651
# https://leetcode.cn/problems/minimum-index-sum-of-two-lists/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0599.Minimum%20Index%20Sum%20of%20Two%20Lists/README.md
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
# 两列表的共同字符串中，下标和最小的全部留下。对每个共同串扫描另一表求下标是 $O(nm)$。 把 $list2$ 做成「字符串 → 下标」哈希表，扫 $list1$ 时查表得到下标和。维护当前最小和，相等则追加，更小则重置答案。一次哈希后线性扫描。
# 两组字符串数量 n,m。计入散列字符串长度时，期望时间 O(字符串总长度)，索引 O(n+m)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0599.Minimum%20Index%20Sum%20of%20Two%20Lists/README.md
class SolutionV1:
    def findRestaurant(self, list1: list[str], list2: list[str]) -> list[str]:
        d = {s: i for i, s in enumerate(list2)}
        ans = []
        mi = inf
        for i, s in enumerate(list1):
            if s in d:
                # 样例 1 中的一步  d["Shogun"]=3, s="Shogun" → j=3。
                j = d[s]
                if i + j < mi:
                    mi = i + j
                    ans = [s]
                elif i + j == mi:
                    ans.append(s)
        return ans

Solution = SolutionV1



# 解法 2 · 索引求和，使用堆弹出最小元素
# 同样使用的是字典，保存的其实是两个里面共同出现的元素，然后求元素的索引和。需要使用小根堆把最小的索引和弹出来。因为可能有多个结果，所以需要保存所有的索引等于最小索引的元素。
# 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/599.%20Minimum%20Index%20Sum%20of%20Two%20Lists%20%E4%B8%A4%E4%B8%AA%E5%88%97%E8%A1%A8%E7%9A%84%E6%9C%80%E5%B0%8F%E7%B4%A2%E5%BC%95%E6%80%BB%E5%92%8C.md
class SolutionV2:
    def findRestaurant(self, list1, list2):
        """
        :type list1: List[str]
        :type list2: List[str]
        :rtype: List[str]
        """
        interest = dict()
        for i, l in enumerate(list1):
            interest[l] = [i, 100000]
        for j, l in enumerate(list2):
            if l in interest:
                interest[l][1] = j
        heap = [(sum(v), l) for l, v in interest.items()]
        heapq.heapify(heap)
        res = []
        smallest = -1
        while heap:
            cursum, curl = heapq.heappop(heap)
            if smallest == -1:
                smallest = cursum
            if smallest == cursum:
                res.append(curl)
            else:
                break
        return res
