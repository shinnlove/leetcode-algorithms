# LeetCode 2114 · 句子中的最多单词数 / Maximum Number of Words Found in Sentences · Easy
# 配套笔记  ../LT_2114_字符串专项_句子中的最多单词数.md
# 手算样例 1（参数列表 → 参考结果）  [["alice and bob love leetcode","i think so too","this is great thanks very much"]] → 6
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1026
# https://leetcode.cn/problems/maximum-number-of-words-found-in-sentences/
# 空格计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2114.Maximum%20Number%20of%20Words%20Found%20in%20Sentences/README.md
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

# 解法 1 · 空格计数
# 一句中的单词由空格分隔，单词数等于空格数加一。句子总长有限，逐句统计空格即可。 无需分词成列表，对每个句子调用计数后取最大值。 答案为 $1+max_s s.count(\text{' '})$。 我们遍历数组 `sentences`，对于每个句子，我们计算其中的空格数，那么单词数就是空格数加 $1$。最后返回最大的单词数即可。
# 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 是数组 sentences 中所有字符串的长度之和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2114.Maximum%20Number%20of%20Words%20Found%20in%20Sentences/README.md
class SolutionV1:
    def mostWordsFound(self, sentences: list[str]) -> int:
        return 1 + max(s.count(' ') for s in sentences)

Solution = SolutionV1
