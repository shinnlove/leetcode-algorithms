# LeetCode 1773 · 统计匹配检索规则的物品数量 / Count Items Matching a Rule · Easy
# 配套笔记  ../LT_1773_字符串专项_统计匹配检索规则的物品数量.md
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1317
# https://leetcode.cn/problems/count-items-matching-a-rule/
# 计数模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1773.Count%20Items%20Matching%20a%20Rule/README.md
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

# 解法 1 · 计数模拟
# 规则键只有 $type/color/name$ 三种，对应物品三元组的三个下标。扫一遍计数匹配即可。 用键的首字母映射到 $0/1/2$，统计 $v[i]=ruleValue$ 的个数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 items 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1773.Count%20Items%20Matching%20a%20Rule/README.md
class SolutionV1:
    def countMatches(self, items: list[list[str]], ruleKey: str, ruleValue: str) -> int:
        i = 0 if ruleKey[0] == 't' else (1 if ruleKey[0] == 'c' else 2)
        return sum(v[i] == ruleValue for v in items)

Solution = SolutionV1
