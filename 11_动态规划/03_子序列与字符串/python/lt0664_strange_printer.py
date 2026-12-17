# LeetCode 664 · 奇怪的打印机 / Strange Printer · Hard
# 配套笔记  ../LT_0664_动态规划_奇怪的打印机.md
# 手算样例 1（参数列表 → 参考结果）  ["aaabbb"] → 2
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1705
# https://leetcode.cn/problems/strange-printer/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0664.Strange%20Printer/README.md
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
# 打印机一次可把一段连续位置打成同一字符，求最少次数。长度为 $n≤ 100$，区间划分适合 DP。 $f[i][j]$ 为打完 $s[i..j]$ 的最少次数。两端同色则可并入上一次印刷，否则枚举切点。按区间长度递推保证子区间已算出。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0664.Strange%20Printer/README.md
class SolutionV1:
    def strangePrinter(self, s: str) -> int:
        n = len(s)
        f = [[inf] * n for _ in range(n)]
        for i in range(n - 1, -1, -1):
            f[i][i] = 1
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if s[i] == s[j]:
                    # 2. 样例 1 中的一步  j=5, f[4][4]=1, i=4 → f[4][5]=1。
                    f[i][j] = f[i][j - 1]
                else:
                    for k in range(i, j):
                        # 3. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = min(f[i][j], f[i][k] + f[k + 1][j])
        return f[0][-1]

Solution = SolutionV1



# 解法 2 · 动态规划、哈希表
# 时间 O(n^3)，辅助 O(n^2)
# 参考 https://github.com/zqfang/leetcode/blob/e9deacf0082492474a2576ac662e4a601e233f21/Python/strange-printer.py
# Time:  O(n^3)
# Space: O(n^2)

# There is a strange printer with the following two special requirements:
# At each turn, the printer can print new characters starting from
# and ending at any places, and will cover the original existing characters.
# your job is to count the minimum number of turns the printer needed in order to print it.
# Input: "aaabbb"
# Output: 2
# Explanation: Print "aaa" first and then print "bbb".
# Example 2:
# Input: "aba"
# Output: 2
# Explanation: Print "aaa" first and then print "b" from
# the second place of the string, which will cover the existing character 'a'.

class SolutionV2(object):
    def strangePrinter(self, s):
        """
        :type s: str
        :rtype: int
        """
        def dp(s, i, j, lookup):
            if i > j:
                return 0
            if (i, j) not in lookup:
                lookup[(i, j)]  = dp(s, i, j-1, lookup) + 1
                for k in range(i, j):
                    if s[k] == s[j]:
                        lookup[(i, j)] = min(lookup[(i, j)], \
                                             dp(s, i, k, lookup) + dp(s, k+1, j-1, lookup))
            # 需要交出的状态是 lookup[(i, j)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return lookup[(i, j)]

        lookup = {}
        return dp(s, 0, len(s)-1, lookup)
