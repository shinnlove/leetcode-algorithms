# LeetCode 2942 · 查找包含给定字符的单词 / Find Words Containing Character · Easy
# 配套笔记  ../LT_2942_字符串专项_查找包含给定字符的单词.md
# 手算样例 1（参数列表 → 参考结果）  [["leet","code"],"e"] → [0,1]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #888
# https://leetcode.cn/problems/find-words-containing-character/
# 遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2942.Find%20Words%20Containing%20Character/README.md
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

# 解法 1 · 遍历
# 返回含字符 $x$ 的单词下标。 $words$ 长度与串长均 $≤ 50$，对每个单词做一次成员判断即可。 列表推导按枚举顺序收集下标，无需额外索引结构。
# 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为字符串数组 words 中所有字符串的长度和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2942.Find%20Words%20Containing%20Character/README.md
class SolutionV1:
    def findWordsContaining(self, words: list[str], x: str) -> list[int]:
        return [i for i, w in enumerate(words) if x in w]

Solution = SolutionV1
