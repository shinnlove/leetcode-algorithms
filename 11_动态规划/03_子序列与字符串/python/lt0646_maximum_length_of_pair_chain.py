# LeetCode 646 · 最长数对链 / Maximum Length of Pair Chain · Medium
# 11_动态规划 / 03_子序列与字符串 · 全局 #991
# https://leetcode.cn/problems/maximum-length-of-pair-chain/
# 排序 + 贪心、动态规划 (自顶向下)、动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0646.Maximum%20Length%20of%20Pair%20Chain/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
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

# 解法 1 · 排序 + 贪心
# 数对链要求严格递增，类似最长递增子序列，DP 为 $O(n^2)$，对数可达 $10^3$ 以上时希望更快。 按右端点排序后，能接就接：右端越小越容易再接后面的对。一次扫描即得多条链的最大长度。 我们将所有数对按照第二个数的升序排序，用一个变量 $pre$ 维护已经选择的数对的第二个数的最大值。 遍历排序后的数对，如果当前数对的第一个数大于 $pre$，那么我们可以贪心地选择当前数对，答案加一，并将 $pre$ 更新为当前数对的第二个数。 遍历结束后，返回答案即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数对的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0646.Maximum%20Length%20of%20Pair%20Chain/README.md
class SolutionV1:
    def findLongestChain(self, pairs: list[list[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        pairs.sort(key=lambda x: x[1])
        ans, pre = 0, -inf
        for a, b in pairs:
            if pre < a:
                ans += 1
                pre = b
        return ans

# 解法 2 · 动态规划 (自顶向下)
# The recursive solution has overlapping subproblems since we may reach the same state `(i, j)` through different paths. By caching results in a 2D array, we avoid redundant computation. Each state represents the maximum chain length achievable starting from index `i` when the last included pair was at index `j`.
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
class SolutionV2:
    def findLongestChain(self, pairs: List[List[int]]) -> int:
        n = len(pairs)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        pairs.sort(key=lambda x: x[1])
        dp = [[-1] * (n + 1) for _ in range(n)]

        def dfs(i, j):
            if i == n:
                return 0
            if dp[i][j + 1] != -1:
                return dp[i][j + 1]

            res = dfs(i + 1, j)
            if j == -1 or pairs[j][1] < pairs[i][0]:
                res = max(res, 1 + dfs(i + 1, i))

            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[i][j + 1] = res
            return res

        return dfs(0, -1)

# 解法 3 · 动态规划 (自底向上)
# We can build the solution iteratively. For each pair, we look at all previous pairs and find the longest chain that can be extended by the current pair. After sorting by end values, `dp[i]` represents the longest chain ending at pair `i`.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-length-of-pair-chain.md
class SolutionV3:
    def findLongestChain(self, pairs: List[List[int]]) -> int:
        n = len(pairs)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        pairs.sort(key=lambda x: x[1])
        dp = [1] * n

        for i in range(n):
            for j in range(i):
                if pairs[j][1] < pairs[i][0]:
                    # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[i] = max(dp[i], dp[j] + 1)

        return max(dp)

Solution = SolutionV1
