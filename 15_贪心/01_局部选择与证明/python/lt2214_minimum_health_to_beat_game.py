# LeetCode 2214 · 通关游戏所需的最低生命值 / Minimum Health to Beat Game · Medium
# 配套笔记  ../LT_2214_贪心_通关游戏所需的最低生命值.md
# 手算样例 1（参数列表 → 参考结果）  [[2,7,4,3],4] → 13
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1820
# https://leetcode.cn/problems/minimum-health-to-beat-game/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2214.Minimum%20Health%20to%20Beat%20Game/README.md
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

# 解法 1 · 贪心
# 按顺序承受全部伤害，生命必须在每一回合后仍为正；护甲只能用在一回合，把该回合伤害变为 $max(0, d-armor)$。若枚举护甲用在哪一回合，需要 $O(n)$ 次前缀比较， $n$ 可以接受，但结论可以一次求出。 不使用护甲时，所需生命为全部伤害之和再加 $1$。护甲能减免的量不超过自身耐久，也不超过该回合伤害，因此减免上限是 $min(max(damage), armor)$。把它用在伤害最大的那一回合，即可少准备这么多生命。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 damage 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2214.Minimum%20Health%20to%20Beat%20Game/README.md
class SolutionV1:
    def minimumHealth(self, damage: list[int], armor: int) -> int:
        return sum(damage) - min(max(damage), armor) + 1

Solution = SolutionV1
