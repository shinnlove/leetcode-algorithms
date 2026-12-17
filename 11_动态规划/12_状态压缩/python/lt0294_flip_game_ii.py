# LeetCode 294 · 翻转游戏 II / Flip Game II · Medium
# 配套笔记  ../LT_0294_动态规划_翻转游戏_II.md
# 手算样例 1（参数列表 → 参考结果）  ["++++"] → true
# 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
# 11_动态规划 / 12_状态压缩 · 全局 #1780
# https://leetcode.cn/problems/flip-game-ii/
# 状态压缩 + 记忆化搜索、Sprague-Grundy 定理、记忆化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/294.%20Flip%20Game%20II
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

# 解法 1 · 状态压缩 + 记忆化搜索
# 双方轮流翻 $++$，无法行动者负。状态可用长度为 $n$ 的位掩码表示 $+$ 的位置，枚举合法翻转后看对手是否必败。 同一掩码会反复出现，记忆化 $dfs(mask)$：存在一步使对手返回假则先手胜。
# 时间复杂度 O(n^2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
class SolutionV1:
    def canWin(self, currentState: str) -> bool:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(mask):
            for i in range(n - 1):
                # 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                if (mask & (1 << i)) == 0 or (mask & (1 << (i + 1)) == 0):
                    continue
                if dfs(mask ^ (1 << i) ^ (1 << (i + 1))):
                    continue
                return True
            return False

        mask, n = 0, len(currentState)
        for i, c in enumerate(currentState):
            if c == '+':
                mask |= 1 << i
        return dfs(mask)

# 解法 2 · Sprague-Grundy 定理
# 记忆化搜索状态数为 $2^n$。连续的 $+$ 段彼此独立，可用 SG 函数：整局 SG 为各段异或，非零则先手胜。
# 时间复杂度 O(n^2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
class SolutionV2:
    def canWin(self, currentState: str) -> bool:
        def win(i):
            if sg[i] != -1:
                # 需要交出的状态是 sg[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return sg[i]
            vis = [False] * n
            for j in range(i - 1):
                vis[win(j) ^ win(i - j - 2)] = True
            for j in range(n):
                if not vis[j]:
                    sg[i] = j
                    return j
            return 0

        n = len(currentState)
        sg = [-1] * (n + 1)
        sg[0] = sg[1] = 0
        ans = i = 0
        while i < n:
            j = i
            while j < n and currentState[j] == '+':
                j += 1
            ans ^= win(j - i)
            i = j + 1
        return ans > 0

# 解法 3 · 记忆化
# 时间 O(3^{n / 2})，空间 O(3^{n / 2})
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/294.%20Flip%20Game%20II
class SolutionV3:
  @functools.lru_cache(None)
  def canWin(self, currentState: str) -> bool:
    # If any of currentState[i:i + 2] == "++" and your friend can't win after
    # changing currentState[i:i + 2] to "--" (or "-"), then you can win.
    return any(True
               for i, (a, b) in enumerate(zip(currentState, currentState[1:]))
               if a == '+' and b == '+' and
               not self.canWin(currentState[:i] + '-' + currentState[i + 2:]))

Solution = SolutionV1
