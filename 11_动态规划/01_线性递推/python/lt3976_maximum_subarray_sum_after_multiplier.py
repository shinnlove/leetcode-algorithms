# LeetCode 3976 · 乘以系数后最大子数组和 / Maximum Subarray Sum After Multiplier · Medium
# 配套笔记  ../LT_3976_动态规划_乘以系数后最大子数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-2,3,4,-5],2] → 14
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1548
# https://leetcode.cn/problems/maximum-subarray-sum-after-multiplier/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3976.Maximum%20Subarray%20Sum%20After%20Multiplier/README.md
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
# 子数组至多选一段连续位置乘 $k$ 或整除 $k$，也可全程不操作。 $n≤ 10^5$，需在线性时间内同时决策「尚未操作 / 正在乘 / 正在除 / 已经结束操作」。 $f[i][j]$ 表示以 $i$ 结尾、处于状态 $j$ 的最大和。四种状态之间按「开始乘或除、继续、结束」转移，每步也可从 $0$ 重新开段。答案为所有状态的最大。 滚动后空间可降为常数，时间 $O(n)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3976.Maximum%20Subarray%20Sum%20After%20Multiplier/README.md
class SolutionV1:
    def maxSubarraySum(self, nums: list[int], k: int) -> int:
        n = len(nums)
        f = [[-inf] * 4 for _ in range(n + 1)]
        f[0][0] = 0
        ans = -inf
        for i, x in enumerate(nums, 1):
            # 1. 写入 f[i][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][0] = max(f[i - 1][0], 0) + x
            f[i][1] = max(f[i - 1][0], f[i - 1][1], 0) + x * k
            # 2. 写入 f[i][2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][2] = max(f[i - 1][0], f[i - 1][2], 0) + int(x / k)
            f[i][3] = max(f[i - 1][1], f[i - 1][2], f[i - 1][3]) + x
            # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, max(f[i]))
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划, kadane's algorithm
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-subarray-sum-after-multiplier.cpp
# Time:  O(n)
# Space: O(1)

# dp, kadane's algorithm
class SolutionV2(object):
    def maxSubarraySum(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        def sign(x):
            return 1 if x >= 0 else -1

        NEG_ING = float("-inf")
        INIT, MULT, DIV, DONE = range(4)
        result = NEG_ING
        dp = [NEG_ING]*4
        for x in nums:
            dp[:] = [
                max(dp[INIT], 0)+x,
                max(dp[MULT], dp[INIT], 0)+x*k,
                max(dp[DIV], dp[INIT], 0)+sign(x)*(abs(x)//k),
                max(dp[DONE], dp[MULT], dp[DIV], 0)+x,
            ]
            # result 是滚动维护的历史最大值。新候选 max(dp) 不能改进时保留原值。
            result = max(result, max(dp))
        return result
