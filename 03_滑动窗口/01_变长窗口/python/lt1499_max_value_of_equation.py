# LeetCode 1499 · 满足不等式的最大值 / Max Value of Equation · Hard
# 配套笔记  ../LT_1499_滑动窗口_满足不等式的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,0],[5,10],[6,-10]],1] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1916
# https://leetcode.cn/problems/max-value-of-equation/
# 优先队列（大根堆）、单调队列
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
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

# 解法 1 · 优先队列（大根堆）
# $x$ 严格递增， $n≤ 10^5$，枚举点对不可行。 $y_i+y_j+|x_i-x_j|=(y_i-x_i)+(x_j+y_j)$，对当前 $j$ 只需窗口 $x_j-x_i≤ k$ 内最大的 $y_i-x_i$。 堆中存 $(x_i-y_i,x_i)$（最小堆即最大 $y-x$），弹出过期点后与当前 $x+y$ 相加。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
class SolutionV1:
    def findMaxValueOfEquation(self, points: list[list[int]], k: int) -> int:
        ans = -inf
        pq = []
        for x, y in points:
            while pq and x - pq[0][1] > k:
                # 1. 样例 1 中的一步  pq=[(-2,1),(2,2)] → pq=[(2,2)]。
                heappop(pq)
            if pq:
                # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, x + y - pq[0][0])
            heappush(pq, (x - y, x))
        return ans

# 解法 2 · 单调队列
# 方法一每次操作 $O(log n)$。窗口内 $y-x$ 的最大值可用单调递减双端队列在摊还 $O(1)$ 内维护：过期弹队首，队尾不优于当前的弹出后再入队。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1499.Max%20Value%20of%20Equation/README.md
class SolutionV2:
    def findMaxValueOfEquation(self, points: list[list[int]], k: int) -> int:
        ans = -inf
        q = deque()
        for x, y in points:
            while q and x - q[0][0] > k:
                q.popleft()
            if q:
                # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, x + y + q[0][1] - q[0][0])
            while q and y - x >= q[-1][1] - q[-1][0]:
                q.pop()
            q.append((x, y))
        return ans

Solution = SolutionV1
