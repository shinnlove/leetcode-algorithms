# LeetCode 2029 · 石子游戏 IX / Stone Game IX · Medium
# 配套笔记  ../LT_2029_贪心_石子游戏_IX.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1]] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1342
# https://leetcode.cn/problems/stone-game-ix/
# 贪心 + 分情况讨论、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2029.Stone%20Game%20IX/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2029.%20Stone%20Game%20IX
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

# 解法 1 · 贪心 + 分情况讨论
# 胜负只与价值和模 $3$ 有关， $n ≤ 10^5$ 不能模拟到取完。余 $0$ 不改变当前模，可穿插使用；先手第一枚不能取 $0$。 先手选 $1$ 后，最优序列为 $1,1,2,1,2,\ldots$（对称地从 $2$ 开始）。把余 $0$ 的个数计入回合长度后，若总回合为奇数且两种非零余数尚未耗尽成平局，则先手胜。 对 $cnt$ 与对调后的 $(cnt[0],cnt[2],cnt[1])$ 各判定一次，存在一种开局即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 stones 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2029.Stone%20Game%20IX/README.md
class SolutionV1:
    def stoneGameIX(self, stones: list[int]) -> bool:
        def check(cnt: list[int]) -> bool:
            if cnt[1] == 0:
                return False
            # 1. cnt 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[1] -= 1
            r = 1 + min(cnt[1], cnt[2]) * 2 + cnt[0]
            if cnt[1] > cnt[2]:
                cnt[1] -= 1
                r += 1
            return r % 2 == 1 and cnt[1] != cnt[2]

        c1 = [0] * 3
        for x in stones:
            # 2. c1 以 x % 3 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            c1[x % 3] += 1
        c2 = [c1[0], c1[2], c1[1]]
        return check(c1) or check(c2)

# 解法 2 · 哈希计数
# 时间 O(n)，空间 O(3) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2029.%20Stone%20Game%20IX
class SolutionV2:
  def stoneGameIX(self, stones: list[int]) -> bool:
    count = collections.Counter(stone % 3 for stone in stones)
    if count[0] % 2 == 0:
      return min(count[1], count[2]) > 0
    return abs(count[1] - count[2]) > 2

Solution = SolutionV1
