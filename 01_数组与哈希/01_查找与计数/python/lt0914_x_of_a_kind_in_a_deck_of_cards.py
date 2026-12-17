# LeetCode 914 · 卡牌分组 / X of a Kind in a Deck of Cards · Easy
# 配套笔记  ../LT_0914_数组与哈希_卡牌分组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,4,3,2,1]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1353
# https://leetcode.cn/problems/x-of-a-kind-in-a-deck-of-cards/
# 最大公约数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0914.X%20of%20a%20Kind%20in%20a%20Deck%20of%20Cards/README.md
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

# 解法 1 · 最大公约数
# 要把牌分成若干组，每组张数相同且组内牌面相同，组大小 $X≥ 2$。 $X$ 必须整除每一种牌的张数，故 $X$ 是所有频次的公约数。求这些频次的 $\gcd$，判断是否不小于 $2$。
# 时间复杂度 O(n log M)，空间复杂度 O(n + log M)。其中 n 和 M 分别是数组 deck 的长度和数组 deck 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0914.X%20of%20a%20Kind%20in%20a%20Deck%20of%20Cards/README.md
class SolutionV1:
    def hasGroupsSizeX(self, deck: list[int]) -> bool:
        # 样例 1 中的一步  deck=[1,2,3,4,4,3,2,1] → cnt={1:2,2:2,3:2,4:2}。
        cnt = Counter(deck)
        return reduce(gcd, cnt.values()) >= 2

Solution = SolutionV1
