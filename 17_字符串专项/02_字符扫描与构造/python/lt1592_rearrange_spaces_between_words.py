# LeetCode 1592 · 重新排列单词间的空格 / Rearrange Spaces Between Words · Easy
# 配套笔记  ../LT_1592_字符串专项_重新排列单词间的空格.md
# 手算样例 1（参数列表 → 参考结果）  ["  this   is  a sentence "] → "this   is   a   sentence"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1985
# https://leetcode.cn/problems/rearrange-spaces-between-words/
# 字符串模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1592.Rearrange%20Spaces%20Between%20Words/README.md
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

# 解法 1 · 字符串模拟
# 把原串里的空格尽量均分到单词之间，多出的空格放在末尾。单词数与空格数都可由一次扫描得到，无需复杂结构。 统计空格并用 $split$ 取出单词。仅一个单词时全部空格跟在后面；否则 $divmod$ 得到间隔空格与余数，用间隔拼接单词后再追加余数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示字符串 text 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1592.Rearrange%20Spaces%20Between%20Words/README.md
class SolutionV1:
    def reorderSpaces(self, text: str) -> str:
        spaces = text.count(" ")
        # 样例 1 中的一步  text="  this   is  a sentence " → words=["this","is","a","sentence"]。
        words = text.split()
        if len(words) == 1:
            return words[0] + " " * spaces
        cnt, mod = divmod(spaces, len(words) - 1)
        return (" " * cnt).join(words) + " " * mod

Solution = SolutionV1
