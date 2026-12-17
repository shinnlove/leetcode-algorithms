# LeetCode 2347 · 最好的扑克手牌 / Best Poker Hand · Easy
# 配套笔记  ../LT_2347_数组与哈希_最好的扑克手牌.md
# 手算样例 1（参数列表 → 参考结果）  [[13,2,3,1,9],["a","a","a","a","a"]] → "Flush"
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1807
# https://leetcode.cn/problems/best-poker-hand/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2347.Best%20Poker%20Hand/README.md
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

# 解法 1 · 计数
# 五张牌判定同花、三条、对子或高牌，按优先级只返回一种。牌数固定，计数即可。 先看花色是否全同；再用点数频次判断是否存在 $≥ 3$ 或恰好 $2$。都不满足则为高牌。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 ranks 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2347.Best%20Poker%20Hand/README.md
class SolutionV1:
    def bestHand(self, ranks: list[int], suits: list[str]) -> str:
        # if len(set(suits)) == 1:
        if all(a == b for a, b in pairwise(suits)):
            return 'Flush'
        # 样例 3 中的一步  ranks=[10,10,2,12,9] → cnt={10:2,2:1,12:1,9:1}。
        cnt = Counter(ranks)
        if any(v >= 3 for v in cnt.values()):
            return 'Three of a Kind'
        if any(v == 2 for v in cnt.values()):
            return 'Pair'
        return 'High Card'

Solution = SolutionV1
