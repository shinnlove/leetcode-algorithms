# LeetCode 967 · 连续差相同的数字 / Numbers With Same Consecutive Differences · Medium
# 配套笔记  ../LT_0967_回溯_连续差相同的数字.md
# 手算样例 1（参数列表 → 参考结果）  [3,7] → [181,292,707,818,929]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1422
# https://leetcode.cn/problems/numbers-with-same-consecutive-differences/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0967.Numbers%20With%20Same%20Consecutive%20Differences/README.md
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

# 解法 1 · DFS
# 以 dfs(x * 10 + last + k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 构造 $n$ 位整数，相邻数位差的绝对值为 $k$。 $n≤ 9$，从最高位 $1..9$ 出发 DFS，下一位为 $last\pm k$（落在 $0..9$ 内）； $k=0$ 时只走一次以免重复。达到 $n$ 位后收入答案。
# 时间复杂度 O(n 2^n／\Sigma／)，空间复杂度 O(2^n)。其中 ／\Sigma／ 表示数字集合，本题中 ／\Sigma／ = 9。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0967.Numbers%20With%20Same%20Consecutive%20Differences/README.md
class SolutionV1:
    def numsSameConsecDiff(self, n: int, k: int) -> list[int]:
        def dfs(x: int):
            if x >= boundary:
                ans.append(x)
                return
            # 样例 1 中的一步  x=1 → last=1。
            last = x % 10
            if last + k <= 9:
                dfs(x * 10 + last + k)
            if last - k >= 0 and k != 0:
                dfs(x * 10 + last - k)

        ans = []
        boundary = 10 ** (n - 1)
        for i in range(1, 10):
            dfs(i)
        return ans

Solution = SolutionV1



# 解法 2 · 哈希集合
# 时间 O(2^n)，空间 O(2^n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/numbers-with-same-consecutive-differences.cpp
# Time:  O(2^n)
# Space: O(2^n)

class SolutionV2(object):
    def numsSameConsecDiff(self, N, K):
        """
        :type N: int
        :type K: int
        :rtype: List[int]
        """
        curr = list(range(10))
        for i in range(N-1):
            curr = [x*10 + y for x in curr for y in set([x%10 + K, x%10 - K]) 
                    if x and 0 <= y < 10]
        return curr
