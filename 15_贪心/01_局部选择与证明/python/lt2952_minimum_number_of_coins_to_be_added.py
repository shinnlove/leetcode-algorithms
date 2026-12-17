# LeetCode 2952 · 需要添加的硬币的最小数量 / Minimum Number of Coins to be Added · Medium
# 配套笔记  ../LT_2952_贪心_需要添加的硬币的最小数量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,10],19] → 2
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1877
# https://leetcode.cn/problems/minimum-number-of-coins-to-be-added/
# 贪心 + 构造
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2952.Minimum%20Number%20of%20Coins%20to%20be%20Added/README.md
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

# 解法 1 · 贪心 + 构造
# 要用现有及新加的硬币凑出 $[1,target]$。若已能表示 $[0,s-1]$，加入 $x ≤ s$ 可将区间扩到 $s+x-1$；若下一个硬币太大，则必须先补一枚 $s$，区间翻倍。这是构造完全覆盖的经典贪心。 硬币先排序，指针只前进。 $s ≤ target$ 时循环，每次要么吃掉当前硬币，要么 $s ≤ftarrow 2s$ 并计数。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2952.Minimum%20Number%20of%20Coins%20to%20be%20Added/README.md
class SolutionV1:
    def minimumAddedCoins(self, coins: list[int], target: int) -> int:
        # 1. 先确定 coins 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        coins.sort()
        s = 1
        ans = i = 0
        while s <= target:
            if i < len(coins) and coins[i] <= s:
                # 2. 本轮对 s 的贡献是 coins[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += coins[i]
                i += 1
            else:
                s <<= 1
                # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

Solution = SolutionV1
