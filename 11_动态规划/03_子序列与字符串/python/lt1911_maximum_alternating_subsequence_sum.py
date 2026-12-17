# LeetCode 1911 · 最大交替子序列和 / Maximum Alternating Subsequence Sum · Medium
# 配套笔记  ../LT_1911_动态规划_最大交替子序列和.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,5,3]] → 7
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1587
# https://leetcode.cn/problems/maximum-alternating-subsequence-sum/
# 动态规划、动态规划（空间优化）、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1911.Maximum%20Alternating%20Subsequence%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-alternating-subsequence-sum.md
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

# 解法 1 · 动态规划
# 交替和按子序列中的奇偶位置加减。枚举所有子序列为指数级； $n≤ 10^5$ 必须线性递推。 记 $f[i]$ 为前 $i$ 个元素、末项处于奇数位（需减去）时的最大交替和， $g[i]$ 为末项处于偶数位（需加上）时的最大值。当前值 $x$ 要么接在另一奇偶之后，要么不选。 转移为 $f[i]=max(g[i-1]-x,f[i-1])$， $g[i]=max(f[i-1]+x,g[i-1])$，答案取二者在 $n$ 处的较大值。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1911.Maximum%20Alternating%20Subsequence%20Sum/README.md
class SolutionV1:
    def maxAlternatingSum(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=4 → f=[0,0,0,0,0]。
        f = [0] * (n + 1)
        g = [0] * (n + 1)
        for i, x in enumerate(nums, 1):
            # 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(g[i - 1] - x, f[i - 1])
            g[i] = max(f[i - 1] + x, g[i - 1])
        return max(f[n], g[n])

# 解法 2 · 动态规划（空间优化）
# 相邻状态只依赖上一位置的 $f$、 $g$，数组可以压成两个变量，按从左到右同时更新，空间由 $O(n)$ 降为 $O(1)$。
# f[i] 和 g[i] 只与上一位置有关，用两个变量滚动即可，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1911.Maximum%20Alternating%20Subsequence%20Sum/README.md
class SolutionV2:
    def maxAlternatingSum(self, nums: list[int]) -> int:
        f = g = 0
        for x in nums:
            f, g = max(g - x, f), max(f + x, g)
        return max(f, g)

# 解法 3 · 递归
# 以 dfs(i, even) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# An alternating subsequence sum adds elements at even positions and subtracts elements at odd positions. At each index, we have two choices: include the current element in our subsequence or skip it. If we include it, the sign depends on whether we are at an even or odd position in our chosen subsequence. The recursive approach explores both choices at every index and tracks whether the next element we pick would be at an ev…
# 时间: O(2 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-alternating-subsequence-sum.md
class SolutionV3:
    def maxAlternatingSum(self, nums: List[int]) -> int:
        def dfs(i, even):
            if i == len(nums):
                return 0
            total = nums[i] if even else -nums[i]
            return max(total + dfs(i + 1, not even), dfs(i + 1, even))

        return dfs(0, True)

Solution = SolutionV1
