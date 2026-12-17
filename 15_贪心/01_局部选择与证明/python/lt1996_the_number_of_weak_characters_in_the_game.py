# LeetCode 1996 · 游戏中弱角色的数量 / The Number of Weak Characters in the Game · Medium
# 配套笔记  ../LT_1996_贪心_游戏中弱角色的数量.md
# 手算样例 1（参数列表 → 参考结果）  [[[5,5],[6,3],[3,6]]] → 0
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1644
# https://leetcode.cn/problems/the-number-of-weak-characters-in-the-game/
# 排序 + 遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1996.The%20Number%20of%20Weak%20Characters%20in%20the%20Game/README.md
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

# 解法 1 · 排序 + 遍历
# 弱角色存在另一人攻防都严格更大。二维偏序若对每人对扫描为平方。按攻击降序、同攻击按防御升序排序后，扫描时左侧攻击已更大（或相同但防御更小，无法构成严格双优）。 维护已见最大防御，当前防御更小则为弱角色。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为角色数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1996.The%20Number%20of%20Weak%20Characters%20in%20the%20Game/README.md
class SolutionV1:
    def numberOfWeakCharacters(self, properties: list[list[int]]) -> int:
        # 1. 样例 1 中的一步  properties=[[5,5],[6,3],[3,6]] → properties=[[6,3],[5,5],[3,6]]。
        properties.sort(key=lambda x: (-x[0], x[1]))
        ans = mx = 0
        for _, x in properties:
            ans += x < mx
            # 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x)
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1996.%20The%20Number%20of%20Weak%20Characters%20in%20the%20Game
class SolutionV2:
  def numberOfWeakCharacters(self, properties: list[list[int]]) -> int:
    ans = 0
    maxAttack = max(attack for attack, _ in properties)
    # maxDefenses[i] := the maximum defense for the i-th attack
    maxDefenses = [0] * (maxAttack + 2)

    for attack, defense in properties:
      maxDefenses[attack] = max(maxDefenses[attack], defense)

    for i in range(maxAttack, 0, -1):
      maxDefenses[i] = max(maxDefenses[i], maxDefenses[i + 1])

    for attack, defense in properties:
      if maxDefenses[attack + 1] > defense:
        # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 1

    return ans



# 解法 3 · 排序、哈希计数
# 时间 O(nlogn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/the-number-of-weak-characters-in-the-game.cpp

class SolutionV3(object):
    def numberOfWeakCharacters(self, properties):
        """
        :type properties: List[List[int]]
        :rtype: int
        """
        lookup = collections.defaultdict(list)
        for a, d in properties:
            lookup[a].append(d)
        result = max_d = 0
        for a in sorted(lookup.keys(), reverse=True):
            result += sum(d < max_d for d in lookup[a])
            # max_d 是滚动维护的历史最大值。新候选 max(lookup[a]) 不能改进时保留原值。
            max_d = max(max_d, max(lookup[a]))
        return result
