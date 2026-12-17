# LeetCode 3753 · 范围内总波动值 II / Total Waviness of Numbers in Range II · Hard
# 配套笔记  ../LT_3753_动态规划_范围内总波动值_II.md
# 手算样例 1（参数列表 → 参考结果）  [120,130] → 3
# 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
# 11_动态规划 / 11_数位约束 · 全局 #1700
# https://leetcode.cn/problems/total-waviness-of-numbers-in-range-ii/
# 数位 DP
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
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

# 解法 1 · 数位 DP
# 上界到 $10^{15}$，不能再逐个数模拟。区间和化为 $calc(num2)-calc(num1-1)$。从高位填数时，峰谷只取决于已经写下的前两位，状态记录位置、前两位、是否已开始、是否贴上界，同时累加个数与波动值。
# 时间复杂度 O(log x)，空间复杂度 O(log x)。其中 x 为上界。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3753.Total%20Waviness%20of%20Numbers%20in%20Range%20II/README.md
class SolutionV1:
    def totalWaviness(self, num1: int, num2: int) -> int:
        def calc(x: int) -> int:
            if x < 0:
                return 0
            s = str(x)

            # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
            @cache
            def dfs(
                pos: int, prev2: int, prev1: int, started: int, limit: bool
            ) -> tuple:
                if pos == len(s):
                    return (started, 0)
                # 2. 样例 1 中的一步  limit=True, s[0]="1", pos=0 → up=1。
                up = int(s[pos]) if limit else 9
                cnt = wav = 0
                for d in range(up + 1):
                    nlimit = limit and d == up
                    add = 0
                    if started == 0:
                        if d == 0:
                            ns, np2, np1 = 0, 10, 10
                        else:
                            ns, np2, np1 = 1, 10, d
                    else:
                        ns, np2, np1 = 1, prev1, d
                        if prev2 != 10 and (
                            (prev1 > prev2 and prev1 > d)
                            or (prev1 < prev2 and prev1 < d)
                        ):
                            add = 1
                    c, w = dfs(pos + 1, np2, np1, ns, nlimit)
                    # 3. 本轮对 cnt 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += c
                    wav += w + c * add
                return cnt, wav

            return dfs(0, 10, 10, 0, True)[1]

        return calc(num2) - calc(num1 - 1)

Solution = SolutionV1



# 解法 2 · 记忆化 by list
# 时间 O(logn * 11 * 11 * 2 * 2 * 10)，空间 O(logn * 11 * 11 * 2 * 2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-waviness-of-numbers-in-range-ii.cpp
# Time:  O(logn * 11 * 11 * 2 * 2 * 10)
# Space: O(logn * 11 * 11 * 2 * 2)

# memoization by dict
class SolutionV2(object):
    def totalWaviness(self, num1, num2):
        """
        :type num1: int
        :type num2: int
        :rtype: int
        """
        def count(x):
            def dp(i, prev, prev2, zero, tight):
                if i == len(s):
                    return 1, 0
                key = (i, prev, prev2, zero, tight)
                if key not in lookup:
                    cnt = w = 0
                    mx = int(s[i]) if tight else 9
                    for d in range(mx+1):
                        new_tight = tight and (d == int(s[i]))
                        new_zero = zero and (d == 0)
                        new_prev2 = prev
                        new_prev = d if not new_zero else -1
                        new_cnt, nw = dp(i+1, new_prev, new_prev2, new_zero, new_tight)
                        # 1. 本轮对 cnt 的贡献是 new_cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += new_cnt
                        if not zero and prev2 != -1 and (prev2 < prev and prev > d or prev2 > prev and prev < d):
                            w += new_cnt
                        w += nw
                    lookup[key] = (cnt, w)
                # 2. 需要交出的状态是 lookup[key]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return lookup[key]

            s = str(x)
            lookup = {}
            return dp(0, -1, -1, True, True)[1]

        return count(num2)-count(num1-1)





# 解法 3 · 记忆化 by dict
# 时间 O(logn * 11 * 11 * 2 * 2 * 10)，空间 O(logn * 11 * 11 * 2 * 2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-waviness-of-numbers-in-range-ii.cpp

class SolutionV3(object):
    def totalWaviness(self, num1, num2):
        """
        :type num1: int
        :type num2: int
        :rtype: int
        """
        def count(x):
            s = str(x)
            dp = {}
            for prev in range(-1, 10):
                for prev2 in range(-1, 10):
                    for zero in range(2):
                        for tight in range(2):
                            dp[(prev, prev2, zero, tight)] = (1, 0)
            for i in reversed(range(len(s))):
                new_dp = {}
                for prev in range(-1, 10):
                    for prev2 in range(-1, 10):
                        for zero in range(2):
                            for tight in range(2):
                                cnt = w = 0
                                mx = int(s[i]) if tight else 9
                                for d in range(mx+1):
                                    new_tight = tight and (d == int(s[i]))
                                    new_zero = zero and (d == 0)
                                    new_prev2 = prev
                                    new_prev = d if not new_zero else -1
                                    key = (new_prev, new_prev2, new_zero, new_tight)
                                    if key in dp:
                                        new_cnt, nw = dp[key]
                                        # 本轮对 cnt 的贡献是 new_cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                                        cnt += new_cnt
                                        if not zero and prev2 != -1 and ((prev2 < prev and prev > d) or (prev2 > prev and prev < d)):
                                            w += new_cnt
                                        w += nw
                                new_dp[(prev, prev2, zero, tight)] = (cnt, w)
                dp = new_dp
            return dp[(-1, -1, True, True)][1]

        return count(num2)-count(num1-1)


