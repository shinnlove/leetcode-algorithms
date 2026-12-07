# LeetCode 650 · 两个键的键盘 / 2 Keys Keyboard · Medium
# 11_动态规划 / 06_多维状态与计数 · 全局 #636
# https://leetcode.cn/problems/2-keys-keyboard/
# 记忆化搜索、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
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
# 从 1 个 `A` 出发，只靠复制与粘贴得到 $n$ 个。操作序列对应把当前长度倍增或累加，搜索树很宽。 若最后一次是把长度为 $n/j$ 的文本粘贴到共 $j$ 份，则 $dfs(n)=min(dfs(n/j)+j)$。对因子记忆化， $n=1$ 为 $0$。 定义 $dfs(i)$ 为输出 $i$ 个字符的最少操作次数。初始化 `dfs(1)=0`。 当 $i\gt 1$ 时，有： $$ dfs(i)=min _{j \mid i} (dfs(\frac{i}{j})+j, i), 2≤ j\lt i $$
# 时间复杂度 O(n √{n})。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
class SolutionV1:
    def minSteps(self, n: int) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(n):
            if n == 1:
                return 0
            i, ans = 2, n
            while i * i <= n:
                if n % i == 0:
                    ans = min(ans, dfs(n // i) + i)
                i += 1
            return ans

        return dfs(n)

# 解法 2 · 动态规划
# 记忆化是自顶向下。改成 $dp[i]$ 自底向上枚举因子，转移相同，避免递归。 记忆化搜索也可以改成动态规划。 $$ dp[i]=min _{j \mid i} (dp[\frac{i}{j}]+j, i), 2≤ j\lt i $$
# 时间复杂度 O(n √{n})。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
class SolutionV2:
    def minSteps(self, n: int) -> int:
        dp = list(range(n + 1))
        # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[1] = 0
        for i in range(2, n + 1):
            j = 2
            while j * j <= i:
                if i % j == 0:
                    dp[i] = min(dp[i], dp[i // j] + j)
                j += 1
        return dp[-1]

Solution = SolutionV1



# 解法 3 · 状态递推
# 完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。
# 时间 O(sqrt(n))，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/2-keys-keyboard.cpp
# Time:  O(sqrt(n))
# Space: O(1)

class SolutionV3(object):
    def minSteps(self, n):
        """
        :type n: int
        :rtype: int
        """
        result = 0
        p = 2
        # the answer is the sum of prime factors
        while p**2 <= n:
            while n % p == 0:
                result += p
                n //= p
            p += 1
        if n > 1:
            result += n
        return result

