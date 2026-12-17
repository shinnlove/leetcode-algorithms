# LeetCode 1567 · 乘积为正数的最长子数组长度 / Maximum Length of Subarray With Positive Product · Medium
# 配套笔记  ../LT_1567_动态规划_乘积为正数的最长子数组长度.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-2,-3,4]] → 4
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1392
# https://leetcode.cn/problems/maximum-length-of-subarray-with-positive-product/
# 动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1567.Maximum%20Length%20of%20Subarray%20With%20Positive%20Product/README.md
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
# 求乘积为正的最长子数组。 $n≤ 10^5$，枚举两端再求积会溢出且超时。零把数组切开，负号只改变符号，适合按结尾位置记录正、负两种长度。 令 $f[i]$、 $g[i]$ 分别为以 $i$ 结尾的最长正积、负积长度。正数延续原符号；负数把正负对调；零则两长度皆断。答案取所有 $f[i]$ 的最大者。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1567.Maximum%20Length%20of%20Subarray%20With%20Positive%20Product/README.md
class SolutionV1:
    def getMaxLen(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=4 → f=[0,0,0,0]。
        f = [0] * n
        g = [0] * n
        f[0] = int(nums[0] > 0)
        g[0] = int(nums[0] < 0)
        ans = f[0]
        for i in range(1, n):
            if nums[i] > 0:
                f[i] = f[i - 1] + 1
                g[i] = 0 if g[i - 1] == 0 else g[i - 1] + 1
            elif nums[i] < 0:
                f[i] = 0 if g[i - 1] == 0 else g[i - 1] + 1
                g[i] = f[i - 1] + 1
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f[i])
        return ans

# 解法 2 · 动态规划（空间优化）
# 每个状态只依赖前一位置的 $f,g$，数组可以压成两个变量。时间仍是线性，额外空间降为常数。
# 我们发现，对于每个 i， f[i] 和 g[i] 的值只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量 f 和 g 分别记录 f[i - 1] 和 g[i - 1] 的值，从而将空间复杂度优化至 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1567.Maximum%20Length%20of%20Subarray%20With%20Positive%20Product/README.md
class SolutionV2:
    def getMaxLen(self, nums: list[int]) -> int:
        n = len(nums)
        f = int(nums[0] > 0)
        g = int(nums[0] < 0)
        ans = f
        for i in range(1, n):
            ff = gg = 0
            if nums[i] > 0:
                ff = f + 1
                gg = 0 if g == 0 else g + 1
            elif nums[i] < 0:
                ff = 0 if g == 0 else g + 1
                gg = f + 1
            f, g = ff, gg
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f)
        return ans

Solution = SolutionV1
