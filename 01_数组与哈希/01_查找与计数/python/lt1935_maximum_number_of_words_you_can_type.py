# LeetCode 1935 · 可以输入的最大单词数 / Maximum Number of Words You Can Type · Easy
# 配套笔记  ../LT_1935_数组与哈希_可以输入的最大单词数.md
# 手算样例 1（参数列表 → 参考结果）  ["hello world","ad"] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1522
# https://leetcode.cn/problems/maximum-number-of-words-you-can-type/
# 数组或哈希表、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1935.Maximum%20Number%20of%20Words%20You%20Can%20Type/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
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

# 解法 1 · 数组或哈希表
# 一个单词能打出，当且仅当它不含任何损坏字母。先把损坏字母放入集合，再对 $text$ 按空格分词。 对每个词检查全部字符均不在集合中，计数即可。字母表大小为常数，总时间与文本长度线性。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 text 的长度，而 ／\Sigma／ 是字母表的大小，本题中 ／\Sigma／=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1935.Maximum%20Number%20of%20Words%20You%20Can%20Type/README.md
class SolutionV1:
    def canBeTypedWords(self, text: str, brokenLetters: str) -> int:
        # 样例 1 中的一步  brokenLetters="ad" → s={"a","d"}。
        s = set(brokenLetters)
        return sum(all(c not in s for c in w) for w in text.split())

# 解法 2 · 优化前
# 把 $text$ 按照空格分割成单词。对于每个单词，如果单词中的所有字母都不在 $brokenLetters$ 中，那么把答案加一。
# 时间复杂度：O(nm)，其中 n 是 text 的长度，m 是 brokenLetters 的长度。 空间复杂度：O(n) 或 O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/250/a/1935.md
class SolutionV2:
    def canBeTypedWords(self, text: str, brokenLetters: str) -> int:
        ans = 0
        for word in text.split():
            if all(c not in brokenLetters for c in word):
                # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

Solution = SolutionV1
