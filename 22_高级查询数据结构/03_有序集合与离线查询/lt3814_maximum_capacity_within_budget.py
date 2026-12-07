# LeetCode 3814 · 预算下的最大总容量 / Maximum Capacity Within Budget · Medium
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1608
# https://leetcode.cn/problems/maximum-capacity-within-budget/
# 排序 + 有序集合、优化前：二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3814.Maximum%20Capacity%20Within%20Budget/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/485/b/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 排序 + 有序集合
# 至多买两台，总成本严格小于 $budget$，求容量和最大。 $n ≤ 10^5$，枚举全部配对过慢。 单价不低于预算的机器永远无法单独购买，可先丢掉。单台最优即剩余中的最大容量。 两台时，将机器按成本排序后，对每个较便宜的 $i$，能与之配对的是成本小于 $budget-cost_i$ 的机器。该右边界随 $i$ 增大而左移。 用有序集合按容量维护当前可行的右侧机器，去掉自身后取最大容量相加。双指针收缩右端，保证对数更新。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为机器的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3814.Maximum%20Capacity%20Within%20Budget/README.md
class SolutionV1:
    def maxCapacity(self, costs: list[int], capacity: list[int], budget: int) -> int:
        arr = []
        for a, b in zip(costs, capacity):
            if a < budget:
                arr.append((a, b))
        if not arr:
            return 0
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr.sort()
        remain = SortedList()
        for i, (_, b) in enumerate(arr):
            remain.add((b, i))
        i, j = 0, len(arr) - 1
        ans = remain[-1][0]
        while i < j:
            remain.discard((arr[i][1], i))
            while i < j and arr[i][0] + arr[j][0] >= budget:
                remain.discard((arr[j][1], j))
                j -= 1
            if remain:
                ans = max(ans, arr[i][1] + remain[-1][0])
            i += 1
        return ans

# 解法 2 · 优化前：二分查找
# 考虑枚举其中一台机器 $i$，那么另一台机器的价格必须严格小于 $budget - costs[i]$。 如果把机器按照价格从小到大排序，那么价格小于 $budget - costs[i]$ 的机器在数组中是连续的，方便处理。我们可以在 $[0,i-1]$ 中二分查找最后一台价格小于 $budget - costs[i]$ 的机器 $j$。在 $[0,i-1]$ 中二分是为了避免选同一台机器。关于二分查找的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 然而，最后一台机器 $j$ 的容量并不是最大的，我们要计算 $[0,j]$ 中的最大容量。 这启发我们维护一个关于机器容量的前缀最大值数组 $preMax$。 具体地，定义 $preMax[j+1]$ 表示 $[0,j]$ 中的最大容量。$preMax[0]=0$ 当作哨兵。
# 时间复杂度：O(nlog n)，其中 n 是 costs 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/485/b/README.md
class SolutionV2:
    def maxCapacity(self, costs: List[int], capacity: List[int], budget: int) -> int:
        # 把 costs[i] 和 capacity[i] 绑在一起排序
        a = [(cost, cap) for cost, cap in zip(costs, capacity) if cost < budget]  # 太贵的机器直接忽略
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        a.sort(key=lambda p: p[0])  # 按照价格从小到大排序

        pre_max = [0] * (len(a) + 1)
        ans = 0
        for i, (cost, cap) in enumerate(a):
            # 二分第一台价格 >= budget-cost 的机器，下标减一，就是最后一台价格 < budget-cost 的机器
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(range(i), budget - cost, key=lambda j: a[j][0])
            # (j - 1) + 1 == j
            ans = max(ans, cap + pre_max[j])  # j=0 的情况对应单选一台机器
            pre_max[i + 1] = max(pre_max[i], cap)
        return ans

Solution = SolutionV1



# 解法 3 · 哈希表, 前缀和
# 完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。
# 时间 O(n + b)，空间 O(b)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-capacity-within-budget.cpp
# Time:  O(n + b)
# Space: O(b)

# hash table, prefix sum
class SolutionV3(object):
    def maxCapacity(self, costs, capacity, budget):
        """
        :type costs: List[int]
        :type capacity: List[int]
        :type budget: int
        :rtype: int
        """
        mid = (budget-1)//2
        lookup = [0]*budget
        for i in range(len(costs)):
            if costs[i] >= budget:
                continue
            lookup[costs[i]] = max(lookup[costs[i]], capacity[i])
        for i in range(mid):
            lookup[i+1] = max(lookup[i+1], lookup[i])
        result = mx = 0
        for i in range(len(costs)):
            if costs[i] > mid:
                continue
            result = max(result, mx+capacity[i])
            mx = max(mx, capacity[i])
        for i in range(mid+1, budget):
            result = max(result, lookup[i]+lookup[(budget-1)-i])
        return result


