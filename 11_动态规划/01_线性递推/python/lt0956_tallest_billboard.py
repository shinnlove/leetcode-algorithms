# LeetCode 956 · 最高的广告牌 / Tallest Billboard · Hard
# 配套笔记  ../LT_0956_动态规划_最高的广告牌.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,6]] → 6
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1894
# https://leetcode.cn/problems/tallest-billboard/
# 记忆化搜索、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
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
# 三分配钢筋：左柱、右柱或丢弃，使两柱等高且尽量高。 $n$ 不大但子集和较大，枚举 $3^n$ 不可行。状态只需“用到第 $i$ 根、当前高度差 $j$”的最大共同高度。三选一转移，差为 $0$ 时即为可行高度。记忆化避免重复。
# 时间复杂度 O(n × S)，空间复杂度 O(n × S)。其中 n 和 S 分别为 rods 的长度和 rods 中所有元素的和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
class SolutionV1:
    def tallestBillboard(self, rods: list[int]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i >= len(rods):
                return 0 if j == 0 else -inf
            ans = max(dfs(i + 1, j), dfs(i + 1, j + rods[i]))
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, dfs(i + 1, abs(rods[i] - j)) + min(j, rods[i]))
            return ans

        return dfs(0, 0)

# 解法 2 · 动态规划
# 搜索可改成自底向上： $f[i][j]$ 为前 $i$ 根、高度差 $j$ 的最大共同高度。转移与搜索相同，避免递归常数，答案为 $f[n][0]$。
# 时间复杂度 O(n × S)，空间复杂度 O(n × S)。其中 n 和 S 分别为 rods 的长度和 rods 中所有元素的和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
class SolutionV2:
    def tallestBillboard(self, rods: list[int]) -> int:
        n = len(rods)
        s = sum(rods)
        f = [[-inf] * (s + 1) for _ in range(n + 1)]
        f[0][0] = 0
        t = 0
        for i, x in enumerate(rods, 1):
            t += x
            for j in range(t + 1):
                f[i][j] = f[i - 1][j]
                if j >= x:
                    # 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i][j], f[i - 1][j - x])
                if j + x <= t:
                    f[i][j] = max(f[i][j], f[i - 1][j + x] + x)
                if j < x:
                    f[i][j] = max(f[i][j], f[i - 1][x - j] + x - j)
        # 2. 需要交出的状态是 f[n][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][0]

Solution = SolutionV1



# 解法 3 · 动态规划、哈希计数
# 时间 O(n * 3^(n/2))，空间 O(3^(n/2))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/tallest-billboard.cpp
# Time:  O(n * 3^(n/2))
# Space: O(3^(n/2))

import collections


class SolutionV3(object):
    def tallestBillboard(self, rods):
        """
        :type rods: List[int]
        :rtype: int
        """
        def dp(A):
            lookup = collections.defaultdict(int)
            lookup[0] = 0
            for x in A:
                for d, y in list(lookup.items()):
                    lookup[d+x] = max(lookup[d+x], y)
                    lookup[abs(d-x)] = max(lookup[abs(d-x)], y + min(d, x))
            return lookup

        left, right = dp(rods[:len(rods)//2]), dp(rods[len(rods)//2:])
        return max(left[d]+right[d]+d for d in left if d in right)
