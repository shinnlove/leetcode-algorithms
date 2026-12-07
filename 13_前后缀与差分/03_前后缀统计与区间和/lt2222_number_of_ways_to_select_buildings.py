# LeetCode 2222 · 选择建筑的方案数 / Number of Ways to Select Buildings · Medium
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1627
# https://leetcode.cn/problems/number-of-ways-to-select-buildings/
# 计数 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2222.Number%20of%20Ways%20to%20Select%20Buildings/README.md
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

# 解法 1 · 计数 + 枚举
# 要从 $01$ 串中选三个位置，相邻所选不能同色，即子序列只能是 $010$ 或 $101$。 $n ≤ 10^5$，枚举三元组不可行。固定中间那一座楼后，左右必须都是相反颜色，方案数等于左侧相反色个数乘右侧相反色个数。 先统计全串两种颜色的个数作为右侧计数 $r$，再从左扫描：经过 $x$ 前先从 $r$ 中去掉它，把 $l[x\oplus 1]× r[x\oplus 1]$ 加入答案，再把 $x$ 计入左侧。线性即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2222.Number%20of%20Ways%20to%20Select%20Buildings/README.md
class SolutionV1:
    def numberOfWays(self, s: str) -> int:
        l = [0, 0]
        r = [s.count("0"), s.count("1")]
        ans = 0
        for x in map(int, s):
            r[x] -= 1
            ans += l[x ^ 1] * r[x ^ 1]
            l[x] += 1
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划
# 完整实现位于本题的 Python 文件。返回处 `return dp[-1][0]+dp[-1][1]` 给出了这一版最终取值的位置。
# 时间 O(k * n) = O(n)，空间 O(k) = O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-ways-to-select-buildings.cpp
# Time:  O(k * n) = O(n)
# Space: O(k) = O(1)

# dp
class SolutionV2(object):
    def numberOfWays(self, s):
        """
        :type s: str
        :rtype: int
        """
        K = 3
        dp = [[0]*2 for _ in range(K)]  # dp[i][j]: number of ways of selecting i+1 buildings ending with type j
        for c in s:
            j = ord(c)-ord('0')
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[0][j] += 1
            for i in range(1, len(dp)):
                dp[i][j] += dp[i-1][1^j]
        return dp[-1][0]+dp[-1][1]
