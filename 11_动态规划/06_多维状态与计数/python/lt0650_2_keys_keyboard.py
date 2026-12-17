# LeetCode 650 · 两个键的键盘 / 2 Keys Keyboard · Medium
# 配套笔记  ../LT_0650_动态规划_两个键的键盘.md
# 手算样例 1（参数列表 → 参考结果）  [3] → 3
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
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
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(n):
            if n == 1:
                return 0
            i, ans = 2, n
            while i * i <= n:
                if n % i == 0:
                    # 2. ans 是滚动维护的历史最小值。新候选 dfs(n // i) + i 不能改进时保留原值。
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
        dp[1] = 0
        for i in range(2, n + 1):
            j = 2
            while j * j <= i:
                if i % j == 0:
                    # 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i] = min(dp[i], dp[i // j] + j)
                j += 1
        # 2. 需要交出的状态是 dp[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[-1]

Solution = SolutionV1



# 解法 3 · 状态递推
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
        # 边界自测  令 n 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
        if n > 1:
            result += n
        return result

