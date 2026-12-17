# LeetCode 2070 · 每一个查询的最大美丽值 / Most Beautiful Item for Each Query · Medium
# 配套笔记  ../LT_2070_高级查询数据结构_每一个查询的最大美丽值.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,2],[2,4],[5,6],[3,5]],[1,2,3,4,5,6]] → [2,4,5,5,6,6]
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1538
# https://leetcode.cn/problems/most-beautiful-item-for-each-query/
# 排序 + 离线查询、排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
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

# 解法 1 · 排序 + 离线查询
# 每个查询要价格 $≤ q$ 的最大美丽值。 $n,m ≤ 10^5$，在线对每个 $q$ 扫描物品不可行。离线后查询与物品都按价格升序，指针只向前。 扫到价格不超过当前 $q$ 的物品时更新美丽最大值，写入对应下标。排序决定复杂度。
# 时间复杂度 O(n log n + m log m)，空间复杂度 O(log n + m)。其中 n 和 m 分别为物品数组和查询数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
class SolutionV1:
    def maximumBeauty(self, items: list[list[int]], queries: list[int]) -> list[int]:
        # 1. 直接重排 items 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        items.sort()
        n, m = len(items), len(queries)
        # 2. 样例 1 中的一步  queries=[1,2,3,4,5,6] → ans=[0,0,0,0,0,0]。
        ans = [0] * len(queries)
        i = mx = 0
        for q, j in sorted(zip(queries, range(m))):
            while i < n and items[i][0] <= q:
                # 3. mx 是滚动维护的历史最大值。新候选 items[i][1] 不能改进时保留原值。
                mx = max(mx, items[i][1])
                i += 1
            ans[j] = mx
        return ans

# 解法 2 · 排序 + 二分查找
# 方法一打乱查询顺序。若需在线回答，可在物品按价格排序后预处理「不超过该价的最大美丽」，再对每个 $q$ 二分。 `mx` 数组单调，`bisect_right` 找到最后一个可买下标。
# 时间复杂度 O((m + n) log n)，空间复杂度 O(n)。其中 n 和 m 分别为物品数组和查询数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2070.Most%20Beautiful%20Item%20for%20Each%20Query/README.md
class SolutionV2:
    def maximumBeauty(self, items: list[list[int]], queries: list[int]) -> list[int]:
        # 先使 items 有序，后面的二分才能根据中点判断整侧元素。
        items.sort()
        prices = [p for p, _ in items]
        n = len(items)
        mx = [items[0][1]]
        for i in range(1, n):
            mx.append(max(mx[i - 1], items[i][1]))
        ans = []
        for q in queries:
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            j = bisect_right(prices, q) - 1
            ans.append(0 if j < 0 else mx[j])
        return ans

Solution = SolutionV1
