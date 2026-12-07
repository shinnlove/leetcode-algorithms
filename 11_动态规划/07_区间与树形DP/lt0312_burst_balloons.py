# LeetCode 312 · 戳气球 / Burst Balloons · Hard
# 11_动态规划 / 07_区间与树形DP · 全局 #382
# https://leetcode.cn/problems/burst-balloons/
# 动态规划、动态规划 (自顶向下)、动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0312.Burst%20Balloons/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/burst-balloons.md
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
# 戳气球的顺序会改变两侧相邻关系，直接按戳破次序搜索会重复子区间。两端各补 $1$ 后，区间边界成为固定乘数。 若 $k$ 是开区间 $(i,j)$ 中最后戳破的气球，则左右子区间互不干扰，得分多出 $arr[i]· arr[k]· arr[j]$。为此定义 $f[i][j]$ 为戳完 $(i,j)$ 内全部气球的最大得分，按区间长度递增（代码中 $i$ 降序、 $j$ 升序）填表，答案为 $f[0][n+1]$。 我们记数组 $nums$ 的长度为 $n$。根据题目描述，我们可以在数组 $nums$ 的左右两端各添加一个 $1$，记为 $arr$。 然后，我们定义 $f[i][j]$ 表示戳破区间 $[i, j]$ 内的所有气球能得到的最多硬币数，那么答案即为 $f[0][n+1]$。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0312.Burst%20Balloons/README.md
class SolutionV1:
    def maxCoins(self, nums: list[int]) -> int:
        n = len(nums)
        arr = [1] + nums + [1]
        f = [[0] * (n + 2) for _ in range(n + 2)]
        for i in range(n - 1, -1, -1):
            for j in range(i + 2, n + 2):
                for k in range(i + 1, j):
                    f[i][j] = max(f[i][j], f[i][k] + f[k][j] + arr[i] * arr[k] * arr[j])
        return f[0][-1]

# 解法 2 · 动态规划 (自顶向下)
# The brute-force recursion tries every possible bursting order, which repeats the same work many times. A useful way to think about this problem is: instead of choosing the first balloon to burst, choose the last balloon to burst in a subarray. Why this helps: - If balloon `i` is the last one to burst between indices `l` and `r`, then at that moment: - everything inside `(l..r)` except `i` is already gone - the neighbors of …
# 时间: O(n ^ 3) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/burst-balloons.md
class SolutionV2:
    def maxCoins(self, nums: List[int]) -> int:
        nums = [1] + nums + [1]
        dp = {}
        def dfs(l, r):
            if l > r:
                return 0
            if (l, r) in dp:
                return dp[(l, r)]

            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[(l, r)] = 0
            for i in range(l, r + 1):
                coins = nums[l - 1] * nums[i] * nums[r + 1]
                coins += dfs(l, i - 1) + dfs(i + 1, r)
                dp[(l, r)] = max(dp[(l, r)], coins)
            return dp[(l, r)]

        return dfs(1, len(nums) - 2)

# 解法 3 · 动态规划 (自底向上)
# We want the maximum coins we can get by bursting balloons in the best order. The key trick is to think in reverse: Instead of choosing which balloon to burst first, we choose which balloon is burst last in a range. If we are only looking at balloons between `l` and `r`, and balloon `i` is the last one burst in that range, then: - all balloons inside `(l..r)` except `i` are already gone - so the neighbors of `i` are fixed as…
# 时间: O(n^3) 空间: O(n^2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/burst-balloons.md
class SolutionV3:
    def maxCoins(self, nums):
        n = len(nums)
        new_nums = [1] + nums + [1]

        dp = [[0] * (n + 2) for _ in range(n + 2)]
        for l in range(n, 0, -1):
            for r in range(l, n + 1):
                for i in range(l, r + 1):
                    coins = new_nums[l - 1] * new_nums[i] * new_nums[r + 1]
                    coins += dp[l][i - 1] + dp[i + 1][r]
                    # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    dp[l][r] = max(dp[l][r], coins)

        return dp[1][n]

Solution = SolutionV1
