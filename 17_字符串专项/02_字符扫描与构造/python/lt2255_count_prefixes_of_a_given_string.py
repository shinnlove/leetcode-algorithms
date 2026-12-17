# LeetCode 2255 · 统计是给定字符串前缀的字符串数目 / Count Prefixes of a Given String · Easy
# 配套笔记  ../LT_2255_字符串专项_统计是给定字符串前缀的字符串数目.md
# 手算样例 1（参数列表 → 参考结果）  [["a","b","c","ab","bc","abc"],"abc"] → 3
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1989
# https://leetcode.cn/problems/count-prefixes-of-a-given-string/
# 遍历计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2255.Count%20Prefixes%20of%20a%20Given%20String/README.md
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

# 解法 1 · 遍历计数
# 统计 $words$ 中有多少个串是 $s$ 的前缀。词数与串长均不超过 $10^3$ 与 $10$，对每个词判断 $s$ 是否以其开头即可，无需字典树。 直接调用 $startswith$，命中则计入。总比较次数与词数乘 $s$ 长度同阶。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是数组 words 的长度和字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2255.Count%20Prefixes%20of%20a%20Given%20String/README.md
class SolutionV1:
    def countPrefixes(self, words: list[str], s: str) -> int:
        return sum(s.startswith(w) for w in words)

Solution = SolutionV1
