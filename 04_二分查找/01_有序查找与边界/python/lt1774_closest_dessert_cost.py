# LeetCode 1774 · 最接近目标价格的甜点成本 / Closest Dessert Cost · Medium
# 配套笔记  ../LT_1774_二分查找_最接近目标价格的甜点成本.md
# 手算样例 1（参数列表 → 参考结果）  [[1,7],[3,4],10] → 10
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1799
# https://leetcode.cn/problems/closest-dessert-cost/
# 枚举子集和 + 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1774.Closest%20Dessert%20Cost/README.md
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

# 解法 1 · 枚举子集和 + 排序 + 二分查找
# 基料必选一种，每种配料 $0/1/2$ 份，成本和尽量接近 $target$。配料种数很小，可枚举配料子集和。 把配料复制一份后 DFS 得到所有可达和并排序。枚举基料与一半子集和，在另一半里二分最接近 $target$ 的补齐，并列时取较小成本。
# 时间复杂度 O(n 2^m log {2^m})。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1774.Closest%20Dessert%20Cost/README.md
class SolutionV1:
    def closestCost(
        self, baseCosts: list[int], toppingCosts: list[int], target: int
    ) -> int:
        def dfs(i, t):
            if i >= len(toppingCosts):
                # 1. 样例 1 中的一步  t=0, arr=[] → arr=[0]。
                arr.append(t)
                return
            dfs(i + 1, t)
            dfs(i + 1, t + toppingCosts[i])

        arr = []
        dfs(0, 0)
        # 2. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        arr.sort()
        d = ans = inf

        for x in baseCosts:
            for y in arr:
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                i = bisect_left(arr, target - x - y)
                for j in (i, i - 1):
                    if 0 <= j < len(arr):
                        t = abs(x + y + arr[j] - target)
                        if d > t or (d == t and ans > x + y + arr[j]):
                            d = t
                            ans = x + y + arr[j]
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划
# 时间 O(m * max(max_base, target + max_topping / 2)) ~= O(m * t)，空间 O(max(max_base, target + max_topping / 2)) ~= O(t)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-dessert-cost.cpp
# Time:  O(m * max(max_base, target + max_topping / 2)) ~= O(m * t)
# Space: O(max(max_base, target + max_topping / 2)) ~= O(t)

class SolutionV2(object):
    def closestCost(self, baseCosts, toppingCosts, target):
        """
        :type baseCosts: List[int]
        :type toppingCosts: List[int]
        :type target: int
        :rtype: int
        """
        max_count = 2
        max_base, max_topping = max(baseCosts), max(toppingCosts)
        dp = [False]*(max(max_base, target+max_topping//2)+1)
        for b in baseCosts:
            dp[b] = True
        for t in toppingCosts:
            for _ in range(max_count):
                for i in reversed(range(len(dp)-t)):
                    if dp[i]:
                        dp[i+t] = True
        result = float("inf")
        for i in range(1, len(dp)):
            if not dp[i]:
                continue
            if abs(i-target) < abs(result-target):
                result = i
            # 边界自测  令 i 恰好等于 target，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if i >= target:
                break
        return result
            


# 解法 3 · 哈希集合、回溯
# 时间 O(n * 3^m)，空间 O(m * t)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-dessert-cost.cpp

class SolutionV3(object):
    def closestCost(self, baseCosts, toppingCosts, target):
        """
        :type baseCosts: List[int]
        :type toppingCosts: List[int]
        :type target: int
        :rtype: int
        """
        max_count = 2
        def backtracking(toppingCosts, i, cost, target, lookup, result):
            if (i, cost) in lookup:
                return
            lookup.add((i, cost))
            if cost >= target or i == len(toppingCosts):
                if (abs(cost-target), cost) < (abs(result[0]-target), result[0]):
                    result[0] = cost
                return
            for j in range(max_count+1):
                backtracking(toppingCosts, i+1, cost+j*toppingCosts[i], target, lookup, result)

        result = [float("inf")]
        lookup = set()
        for b in baseCosts:
            backtracking(toppingCosts, 0, b, target, lookup, result)
        return result[0]


# Time:  O(3^m*log(3^m)) + O(n*log(3^m)) = O(m*(3^m + n))
# Space: O(3^m)
import bisect


