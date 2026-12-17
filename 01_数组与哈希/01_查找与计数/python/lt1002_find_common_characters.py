# LeetCode 1002 · 查找共用字符 / Find Common Characters · Easy
# 配套笔记  ../LT_1002_数组与哈希_查找共用字符.md
# 手算样例 1（参数列表 → 参考结果）  [["bella","label","roller"]] → ["e","l","l"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #606
# https://leetcode.cn/problems/find-common-characters/
# 计数、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1002.Find%20Common%20Characters/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1002.%20Find%20Common%20Characters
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
# 对每个字符扫描全部单词可以统计公共出现次数， $n$ 与串长均不超过 $100$，时间足够。重复扫描同一字符集会做许多无用比较。 一个字符能进入答案的次数，等于它在所有单词中出现次数的最小值，即各单词字母多重集合的交。 为此先统计第一个单词的频次，再与其余单词逐个取 $min$，最后按频次展开即可，字符集大小为 $26$，额外空间为常数。 我们用一个长度为 $26$ 的数组 $cnt$ 记录每个字符在所有字符串中出现的最小次数，最后遍历 $cnt$ 数组，将出现次数大于 $0$ 的字符加入答案即可。
# 时间复杂度 O(n Σ w_i)，空间复杂度 O(／\Sigma／)。其中 n 为字符串数组 words 的长度，而 w_i 为字符串数组 words 中第 i 个字符串的长度，另外 ／\Sigma／ 为字符集的大小，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1002.Find%20Common%20Characters/README.md
class SolutionV1:
    def commonChars(self, words: list[str]) -> list[str]:
        # 样例 1 中的一步  words[0]="bella" → cnt={"b":1,"e":1,"l":2,"a":1}。
        cnt = Counter(words[0])
        for w in words:
            t = Counter(w)
            for c in cnt:
                cnt[c] = min(cnt[c], t[c])
        return list(cnt.elements())

# 解法 2 · 逐项维护状态
# 时间 O(\Sigma ／words[i]／)，空间 O(max(／words[i]／))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1002.%20Find%20Common%20Characters
class SolutionV2:
  def commonChars(self, words: list[str]) -> list[str]:
    return functools.reduce(lambda a, b: a & b,
                            map(collections.Counter, words)).elements()

Solution = SolutionV1
