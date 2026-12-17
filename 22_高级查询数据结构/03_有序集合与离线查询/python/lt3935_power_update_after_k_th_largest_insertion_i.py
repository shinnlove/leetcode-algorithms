# LeetCode 3935 · 插入后第 K 大更新的幂 I / Power Update After K-th Largest Insertion I · Medium
# 配套笔记  ../LT_3935_高级查询数据结构_插入后第_K_大更新的幂_I.md
# 手算样例 1（参数列表 → 参考结果）  [[2],4,[[3,1],[1,2]]] → [64,4096]
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1805
# https://leetcode.cn/problems/power-update-after-k-th-largest-insertion-i/
# 两个有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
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


from sortedcontainers import SortedDict, SortedSet, SortedList
from sortedcontainers import SortedList

# 解法 1 · 两个有序集合
# 询问中 $k$ 在相邻两次之间变化不超过 $10$，适合把「当前第 $k$ 大所在的一侧」做成滑动窗口。用两个有序集合 $l$、 $r$ 分割数组： $r$ 始终保存最大的 $k$ 个元素。 插入新值后先放进 $r$，再按 $|r|$ 与 $k$ 的关系在两侧之间搬运最小/最大元素，使 $r[0]$ 恰为第 $k$ 大，再快速幂更新 $p$。 相邻 $k$ 变化很小，摊还搬运次数有限。
# 时间复杂度 O((n + m) log (n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是 nums 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
class SolutionV1:
    def powerUpdate(
        self, nums: list[int], p: int, queries: list[list[int]]
    ) -> list[int]:
        l = SortedList()
        # 样例 1 中的一步  nums=[2] → r=[2]。
        r = SortedList(nums)
        ans = []
        mod = 10**9 + 7
        for val, k in queries:
            r.add(val)
            l.add(r.pop(0))
            while len(r) < k:
                r.add(l.pop())
            while len(r) > k:
                l.add(r.pop(0))
            x = r[0]
            p = pow(p, x, mod)
            ans.append(p)
        return ans

# 解法 2 · 有序列表
# 方法一要维护两个有序集合并按 $k$ 搬运。本题数据范围同样允许一份有序列表：插入后直接取 $sl[-k]$ 作为第 $k$ 大。 实现更短，不再依赖「 $k$ 变化幅度小」这一条件，常数与代码量都更低。
# 时间复杂度 O((n + m) log (n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是 nums 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3935.Power%20Update%20After%20K-th%20Largest%20Insertion%20I/README.md
class SolutionV2:
    def powerUpdate(
        self, nums: list[int], p: int, queries: list[list[int]]
    ) -> list[int]:
        ans = []
        sl = SortedList(nums)
        mod = 10**9 + 7
        for val, k in queries:
            sl.add(val)
            x = sl[-k]
            p = pow(p, x, mod)
            ans.append(p)
        return ans


Solution = SolutionV1
