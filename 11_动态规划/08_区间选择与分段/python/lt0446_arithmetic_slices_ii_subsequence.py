# LeetCode 446 · 等差数列划分 II - 子序列 / Arithmetic Slices II - Subsequence · Hard
# 配套笔记  ../LT_0446_动态规划_等差数列划分_II_-_子序列.md
# 手算样例 1（参数列表 → 参考结果）  [[2,4,6,8,10]] → 7
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #1573
# https://leetcode.cn/problems/arithmetic-slices-ii-subsequence/
# 动态规划 + 哈希表、动态规划 (自底向上)、动态规划 (Optimization) - I
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0446.Arithmetic%20Slices%20II%20-%20Subsequence/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arithmetic-slices-ii-subsequence.md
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

# 解法 1 · 动态规划 + 哈希表
# 子序列不必连续，公差范围大，枚举长度至少为 $3$ 的子序列不可行。 $n≤ 1000$，可以接受 $O(n^2)$。 令 $f[i][d]$ 为以 $i$ 结尾、公差 $d$ 的弱等差子序列（至少两个元素）个数。枚举 $j<i$， $d=nums[i]-nums[j]$，已有的 $f[j][d]$ 条再接上 $nums[i]$ 就成为长度至少为 $3$ 的答案，同时 $f[i][d]$ 加上 $f[j][d]+1$（含新的数对）。 公差用哈希表而不开数组。先把 $f[j][d]$ 计入答案，再更新 $f[i][d]$，弱序列与真切片在同一次枚举中完成。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0446.Arithmetic%20Slices%20II%20-%20Subsequence/README.md
class SolutionV1:
    def numberOfArithmeticSlices(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[2,4,6,8,10] → f=[{},{},{},{},{}]。
        f = [defaultdict(int) for _ in nums]
        ans = 0
        for i, x in enumerate(nums):
            for j, y in enumerate(nums[:i]):
                d = x - y
                # 2. 本轮对 ans 的贡献是 f[j][d]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += f[j][d]
                f[i][d] += f[j][d] + 1
        return ans

# 解法 2 · 动态规划 (自底向上)
# Instead of recursion, we can build the solution iteratively. For each pair of indices `(i, j)` where `j < i`, we compute the difference and count how many arithmetic subsequences end at index `i` with that difference. The key insight is that `dp[i][diff]` stores the count of subsequences (of length 2 or more) ending at index `i` with the given difference. When we extend a subsequence from `j` to `i`, we add `dp[j][diff]` to…
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arithmetic-slices-ii-subsequence.md
class SolutionV2:
    def numberOfArithmeticSlices(self, nums: List[int]) -> int:
        res, n = 0, len(nums)
        dp = [defaultdict(int) for _ in range(n)]

        for i in range(n):
            for j in range(i):
                diff = nums[i] - nums[j]
                dp[i][diff] += 1 + dp[j][diff]
                # 本轮对 res 的贡献是 dp[j][diff]。手推时保留累加前后的两个值，检查是否多算了一次。
                res += dp[j][diff]

        return res

# 解法 3 · 动态规划 (Optimization) - I
# The standard DP approach stores counts for all differences at each index. However, we only need to track a difference if it could potentially extend further. If `nums[i] + diff` does not exist in the array, there is no point storing that state since no future element can continue the sequence. By checking if the next element in the sequence exists before storing, we reduce unnecessary hash map entries and improve practical …
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/arithmetic-slices-ii-subsequence.md
class SolutionV3:
    def numberOfArithmeticSlices(self, nums: List[int]) -> int:
        res, n = 0, len(nums)
        s = set(nums)
        dp = [defaultdict(int) for _ in range(n)]

        for i in range(n):
            for j in range(i):
                diff = nums[i] - nums[j]
                cnt = dp[j].get(diff, 0)
                if nums[i] + diff in s:
                    dp[i][diff] += cnt + 1
                # 本轮对 res 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                res += cnt

        return res

Solution = SolutionV1
