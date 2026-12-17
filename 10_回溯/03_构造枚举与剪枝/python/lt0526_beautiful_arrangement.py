# LeetCode 526 · 优美的排列 / Beautiful Arrangement · Medium
# 配套笔记  ../LT_0526_回溯_优美的排列.md
# 手算样例 1（参数列表 → 参考结果）  [2] → 2
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1048
# https://leetcode.cn/problems/beautiful-arrangement/
# 回溯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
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

# 解法 1 · 回溯
# 当前位置i只能选择满足i%v==0或v%i==0的未用数。回溯版本预计算可选值；位掩码DP用已用数字集合表示状态，下一位置由位数确定。 按位置枚举还能放的数字，满足整除条件则继续搜索。
# 回溯保守O(n·n!+n²)时间，预计算匹配表O(n²)、递归O(n)；位掩码DP时间O(n·2^n)、空间O(2^n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
class SolutionV1:
    def countArrangement(self, n: int) -> int:
        def dfs(i):
            nonlocal ans, n
            if i == n + 1:
                ans += 1
                return
            for j in match[i]:
                if not vis[j]:
                    # 1. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[j] = True
                    dfs(i + 1)
                    vis[j] = False

        ans = 0
        # 2. 样例 1 中的一步  n=2 → vis=[False,False,False]。
        vis = [False] * (n + 1)
        match = defaultdict(list)
        for i in range(1, n + 1):
            for j in range(1, n + 1):
                if j % i == 0 or i % j == 0:
                    match[i].append(j)

        dfs(1)
        return ans

Solution = SolutionV1



# 解法 2 · 状态递推
# 时间 O(n!)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/beautiful-arrangement.cpp
# Time:  O(n!)
# Space: O(n)


class SolutionV2(object):
    def countArrangement(self, N):
        """
        :type N: int
        :rtype: int
        """
        def countArrangementHelper(n, arr):
            # 边界自测  令 n 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if n <= 0:
                return 1
            count = 0
            for i in list(range(n)):
                if arr[i] % n == 0 or n % arr[i] == 0:
                    arr[i], arr[n-1] = arr[n-1], arr[i]
                    count += countArrangementHelper(n - 1, arr)
                    arr[i], arr[n-1] = arr[n-1], arr[i]
            return count

        return countArrangementHelper(N, list(range(1, N+1)))

