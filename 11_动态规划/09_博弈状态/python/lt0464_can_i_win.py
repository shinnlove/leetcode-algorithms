# LeetCode 464 · 我能赢吗 / Can I Win · Medium
# 配套笔记  ../LT_0464_动态规划_我能赢吗.md
# 手算样例 1（参数列表 → 参考结果）  [10,11] → false
# 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
# 11_动态规划 / 09_博弈状态 · 全局 #899
# https://leetcode.cn/problems/can-i-win/
# 状态压缩 + 记忆化搜索、记忆化、动态规划、位运算、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0464.Can%20I%20Win/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/464.%20Can%20I%20Win
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/can-i-win.cpp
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
# 两人轮流从 $1..n$ 里不放回取数，累计先达到目标者胜。 $n≤ 20$，状态是已选集合，全集枚举博弈树会重复。 总和不足则无人能赢。否则 $dfs(mask,s)$：枚举未选的 $i$，若 $s+i$ 已达目标或对手在新状态下必败，则当前赢。对 $mask$ 记忆化。 位掩码把集合压成整数，子问题至多 $2^{n}$ 个。先判总和，避免在必输局面上搜索。 我们首先判断可以选择的所有整数的和是否小于目标值，如果是，说明无论如何都无法赢，直接返回 `false`。 然后，我们设计一个函数 $dfs(mask, s)$，其中 $mask$ 表示当前已选择的整数的状态，`s` 表示当前的累计和。函数返回值为当前玩家是否能赢。
# 时间复杂度 O(2^n)，空间复杂度 O(2^n)。其中 n 是 maxChoosableInteger。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0464.Can%20I%20Win/README.md
class SolutionV1:
    def canIWin(self, maxChoosableInteger: int, desiredTotal: int) -> bool:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(mask: int, s: int) -> bool:
            for i in range(1, maxChoosableInteger + 1):
                if mask >> i & 1 ^ 1:
                    # 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    if s + i >= desiredTotal or not dfs(mask | 1 << i, s + i):
                        return True
            return False

        if (1 + maxChoosableInteger) * maxChoosableInteger // 2 < desiredTotal:
            return False
        return dfs(0, 0)

# 解法 2 · 记忆化、动态规划、位运算
# 时间 O(n \codt turns)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/464.%20Can%20I%20Win
class SolutionV2:
  def canIWin(self, maxChoosableInteger: int, desiredTotal: int) -> bool:
    if desiredTotal <= 0:
      return True

    totalSum = maxChoosableInteger * (maxChoosableInteger + 1) // 2
    if totalSum < desiredTotal:
      return False

    @functools.lru_cache(None)
    def dp(total: int, used: int) -> bool:
      """
      Returns true if the first player can we, where `used` represents the use
      numbers.
      """
      if total <= 0:
        return False
      return any((used >> i & 1) == 0
                 # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                 and not dp(total - i, used | 1 << i)
                 for i in range(1, maxChoosableInteger + 1))

    return dp(desiredTotal, 0)

# 解法 3 · 位运算
# 我们首先判断可以选择的所有整数的和是否小于目标值，如果是，说明无论如何都无法赢，直接返回 `false`。 然后，我们设计一个函数 $dfs(mask, s)$，其中 $mask$ 表示当前已选择的整数的状态，`s` 表示当前的累计和。函数返回值为当前玩家是否能赢。 函数 $dfs(mask, s)$ 的执行过程如下： 我们遍历 $1$ 到 $maxChoosableInteger$ 中的每个整数 $i$，如果 $i$ 还没有被选择，我们可以选择 $i$，如果选择 $i$ 后的累计和 $s + i$ 大于等于目标值 `desiredTotal`，或者对手选择 $i$ 后的结果是输的，那么当前玩家就是赢的，返回 `true`。 如果没有任何一个选择能让当前玩家赢，那么当前玩家就是输的，返回 `false`。 为了避免重复计算，我们使用一个哈希表 `f` 记录已经计算过的状态，键为 $mask$，值为当前玩家是否能赢。
# 时间 O(n!)，空间 O(n)；时间复杂度 O(2^n)，空间复杂度 O(2^n)。其中 n 是 maxChoosableInteger。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/can-i-win.cpp
# Time:  O(n!)
# Space: O(n)

class SolutionV3(object):
    def canIWin(self, maxChoosableInteger, desiredTotal):
        """
        :type maxChoosableInteger: int
        :type desiredTotal: int
        :rtype: bool
        """
        def canIWinHelper(maxChoosableInteger, desiredTotal, visited, lookup):
            if visited in lookup:
                # 需要交出的状态是 lookup[visited]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return lookup[visited]

            mask = 1
            for i in range(maxChoosableInteger):
                if visited & mask == 0:
                    if i + 1 >= desiredTotal or \
                       not canIWinHelper(maxChoosableInteger, desiredTotal - (i + 1), visited | mask, lookup):
                        lookup[visited] = True
                        return True
                mask <<= 1
            lookup[visited] = False
            return False

        if (1 + maxChoosableInteger) * (maxChoosableInteger / 2) < desiredTotal:
            return False

        return canIWinHelper(maxChoosableInteger, desiredTotal, 0, {})

Solution = SolutionV1
