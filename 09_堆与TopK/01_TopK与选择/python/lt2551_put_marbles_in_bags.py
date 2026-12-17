# LeetCode 2551 · 将珠子放入背包中 / Put Marbles in Bags · Hard
# 配套笔记  ../LT_2551_堆与TopK_将珠子放入背包中.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,5,1],2] → 4
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #611
# https://leetcode.cn/problems/put-marbles-in-bags/
# 问题转化 + 排序、动态规划 (自顶向下)、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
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

# 解法 1 · 问题转化 + 排序
# 把大理石按顺序分成 $k$ 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 $w_i+w_{i+1}$ 上加一次。 因此切点互不影响。把所有相邻和排序，最大的 $k-1$ 个之和减去最小的 $k-1$ 个之和即为两端固定贡献抵消后的差值。 我们可以将问题转化为：将数组 `weights` 分成 $k$ 个连续的子数组，也就是说，我们要找到 $k-1$ 个分割点，每个分割点的价格是分割点左右两个元素的和，求最大的 $k-1$ 个分割点的价格之和与最小的 $k-1$ 个分割点的价格之和的差值，即为答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 weights 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2551.Put%20Marbles%20in%20Bags/README.md
class SolutionV1:
    def putMarbles(self, weights: list[int], k: int) -> int:
        arr = sorted(a + b for a, b in pairwise(weights))
        return sum(arr[len(arr) - k + 1 :]) - sum(arr[: k - 1])

# 解法 2 · 动态规划 (自顶向下)
# 以 dfs(i, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We need to partition marbles into k bags and find the difference between maximum and minimum possible scores. Each bag's cost is the sum of its first and last marble weights. Using memoization, we can explore all possible partition points. At each position, we decide whether to make a cut (starting a new bag) or continue the current bag, tracking both max and min scores simultaneously.
# 时间: O(n * k) 空间: O(n * k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
class SolutionV2:
    def putMarbles(self, weights: List[int], k: int) -> int:
        n = len(weights)
        cache = {}

        def dfs(i, k):
            if (i, k) in cache:
                return cache[(i, k)]
            if k == 0:
                return [0, 0]
            if i == n - 1 or n - i - 1 < k:
                return [-float("inf"), float("inf")]

            res = [0, float("inf")]  # [maxScore, minScore]

            # make partition
            cur = dfs(i + 1, k - 1)
            res[0] = max(res[0], weights[i] + weights[i + 1] + cur[0])
            res[1] = min(res[1], weights[i] + weights[i + 1] + cur[1])

            # skip
            cur = dfs(i + 1, k)
            res[0] = max(res[0], cur[0])
            res[1] = min(res[1], cur[1])

            cache[(i, k)] = res
            return res

        ans = dfs(0, k - 1)
        return ans[0] - ans[1]

# 解法 3 · 堆
# Instead of sorting all adjacent pair sums, we can use two heaps to efficiently track just the k-1 largest and k-1 smallest values. A min-heap keeps the k-1 largest sums (evicting smaller ones), while a max-heap keeps the k-1 smallest sums (evicting larger ones). This is more efficient when k is small relative to n.
# 时间: O(n log k) 空间: O(k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/put-marbles-in-bags.md
class SolutionV3:
    def putMarbles(self, weights: List[int], k: int) -> int:
        if k == 1:
            return 0

        min_heap = []
        max_heap = []

        for i in range(len(weights) - 1):
            split = weights[i] + weights[i + 1]

            if len(min_heap) < k - 1:
                heapq.heappush(min_heap, split)
            else:
                heapq.heappushpop(min_heap, split)

            if len(max_heap) < k - 1:
                heapq.heappush(max_heap, -split)
            else:
                heapq.heappushpop(max_heap, -split)

        max_score = sum(min_heap)
        min_score = -sum(max_heap)
        return max_score - min_score

Solution = SolutionV1
