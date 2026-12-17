# LeetCode 1859 · 将句子排序 / Sorting the Sentence · Easy
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1486
# https://leetcode.cn/problems/sorting-the-sentence/
# 字符串分割、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1859.Sorting%20the%20Sentence/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1859.%20Sorting%20the%20Sentence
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

# 解法 1 · 字符串分割
# 打乱后的单词末尾带有原位置编号，需要还原句子。编号范围与单词数一致，一次放置即可。 按空格切开后，用末位数字减一作为下标写入数组，去掉数字再按序拼接。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1859.Sorting%20the%20Sentence/README.md
class SolutionV1:
    def sortSentence(self, s: str) -> str:
        ws = s.split()
        ans = [None] * len(ws)
        for w in ws:
            ans[int(w[-1]) - 1] = w[:-1]
        return " ".join(ans)

# 解法 2 · 排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1859.%20Sorting%20the%20Sentence
class SolutionV2:
  def sortSentence(self, s: str) -> str:
    return ' '.join([word[:-1]
                     # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                     for word in sorted(s.split(), key=lambda x: x[-1])])

Solution = SolutionV1
