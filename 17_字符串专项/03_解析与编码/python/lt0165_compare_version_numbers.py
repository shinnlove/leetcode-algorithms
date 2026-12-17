# LeetCode 165 · 比较版本号 / Compare Version Numbers · Medium
# 配套笔记  ../LT_0165_字符串专项_比较版本号.md
# 版本各段比较，前导零不影响值。
# 手算样例 1（参数列表 → 参考结果）  ["1.2","1.10"] → -1
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #505
# https://leetcode.cn/problems/compare-version-numbers/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0165.Compare%20Version%20Numbers/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/165.%20Compare%20Version%20Numbers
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

# 解法 1 · 双指针
# 按修订号逐段比较，缺省段视为 $0$，前导零不影响数值。拆成整数数组再比较要额外空间。长度不超过 $500$，双指针同步扫，遇到点就结算当前段，较短的一侧用 $0$ 补齐，直到分出大小或两端结束。 同时遍历两个字符串，用两个指针 $i$ 和 $j$ 分别指向两个字符串的当前位置，初始时 $i = j = 0$。 每次取出两个字符串中对应的修订号，记为 $a$ 和 $b$，比较 $a$ 和 $b$ 的大小，如果 $a \lt b$，则返回 $-1$；如果 $a \gt b$，则返回 $1$；如果 $a = b$，则继续比较下一对修订号。
# 时间复杂度 O(max(m, n))，空间复杂度 O(1)。其中 m 和 n 分别是两个字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0165.Compare%20Version%20Numbers/README.md
class SolutionV1:
    def compareVersion(self, version1: str, version2: str) -> int:
        m, n = len(version1), len(version2)
        i = j = 0
        while i < m or j < n:
            a = b = 0
            while i < m and version1[i] != '.':
                # 1. a 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                a = a * 10 + int(version1[i])
                i += 1
            while j < n and version2[j] != '.':
                # 2. b 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                b = b * 10 + int(version2[j])
                j += 1
            if a != b:
                return -1 if a < b else 1
            i, j = i + 1, j + 1
        return 0

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/165.%20Compare%20Version%20Numbers
class SolutionV2:
  def compareVersion(self, version1: str, version2: str) -> int:
    levels1 = version1.split('.')
    levels2 = version2.split('.')
    length = max(len(levels1), len(levels2))

    for i in range(length):
      v1 = int(levels1[i]) if i < len(levels1) else 0
      v2 = int(levels2[i]) if i < len(levels2) else 0
      # 边界自测  令 v1 恰好等于 v2，不会进入这一分支。若改变比较符号，最小反例是什么？
      if v1 < v2:
        return -1
      if v1 > v2:
        return 1

    return 0

Solution = SolutionV1
