# LeetCode 486 · 预测赢家 / Predict the Winner · Medium
# 11_动态规划 / 09_博弈状态 · 全局 #406
# https://leetcode.cn/problems/predict-the-winner/
# 记忆化搜索、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0486.Predict%20the%20Winner/README.md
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

# 解法 1 · 记忆化搜索
# 两人轮流取两端，求先手得分是否不少于后手。枚举取法树会重复同一区间。 $dfs(i,j)$ 表示当前玩家在 $[i,j]$ 上相对对手的最大分差：取左得 $nums[i]-dfs(i+1,j)$，取右对称。先手获胜当且仅当 $dfs(0,n-1)≥ 0$。 区间状态 $O(n^2)$，记忆化后每人总是面对已经最优的残局。 我们设计一个函数 $dfs(i, j)$，表示从第 $i$ 个数到第 $j$ 个数，当前玩家与另一个玩家的得分之差的最大值。那么答案就是 $dfs(0, n - 1) ≥ 0$。 函数 $dfs(i, j)$ 的计算方法如下： - 如果 $i > j$，说明当前没有数字了，所以当前玩家没有分数可以拿，差值为 $0$，即 $dfs(i, j) = 0$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0486.Predict%20the%20Winner/README.md
class SolutionV1:
    def predictTheWinner(self, nums: list[int]) -> bool:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int, j: int) -> int:
            if i > j:
                return 0
            return max(nums[i] - dfs(i + 1, j), nums[j] - dfs(i, j - 1))

        return dfs(0, len(nums) - 1) >= 0

# 解法 2 · 动态规划
# 方法一的转移可改成表： $f[i][j]$ 同义，先填长度为 $1$ 的对角线，再按区间从小到大（ $i$ 降 $j$ 升）填。去掉递归栈，复杂度相同。 我们也可以使用动态规划的方法，定义 $f[i][j]$ 表示当前玩家在 $nums[i..j]$ 这些数字中能够获得的最大得分的差值。那么最后答案就是 $f[0][n - 1] ≥ 0$。 初始时 $f[i][i]=nums[i]$，因为只有一个数，所以当前玩家只能拿取这个数，得分差值为 $nums[i]$。 考虑 $f[i][j]$，其中 $i < j$，有两种情况： - 如果当前玩家拿走了 $nums[i]$，那么剩下的数字为 $nums[i + 1..j]$，此时轮到另一个玩家进行游戏，所以 $f[i][j] = nums[i] - f[i + 1][j]$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0486.Predict%20the%20Winner/README.md
class SolutionV2:
    def predictTheWinner(self, nums: list[int]) -> bool:
        n = len(nums)
        f = [[0] * n for _ in range(n)]
        for i, x in enumerate(nums):
            f[i][i] = x
        for i in range(n - 2, -1, -1):
            for j in range(i + 1, n):
                f[i][j] = max(nums[i] - f[i + 1][j], nums[j] - f[i][j - 1])
        return f[0][n - 1] >= 0

Solution = SolutionV1



# 解法 3 · 反转顺序实现
# 代码使用反转顺序。与首解相比，省去记忆化、递归调用。 完整实现位于本题的 Python 文件。返回处 `return dp[-1] >= 0` 给出了这一版最终取值的位置。
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/predict-the-winner.cpp
# Time:  O(n^2)
# Space: O(n)

class SolutionV3(object):
    def predictTheWinner(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        if len(nums) % 2 == 0 or len(nums) == 1:
            return True

        dp = [0] * len(nums)
        for i in reversed(range(len(nums))):
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[i] = nums[i]
            for j in range(i+1, len(nums)):
                dp[j] = max(nums[i] - dp[j], nums[j] - dp[j - 1])

        return dp[-1] >= 0


