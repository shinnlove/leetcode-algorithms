# LeetCode 3498 · 字符串的反转度 / Reverse Degree of a String · Easy
# 配套笔记  ../LT_3498_字符串专项_字符串的反转度.md
# 手算样例 1（参数列表 → 参考结果）  ["abc"] → 148
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1221
# https://leetcode.cn/problems/reverse-degree-of-a-string/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3498.Reverse%20Degree%20of%20a%20String/README.md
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

# 解法 1 · 模拟
# 反转度定义为：字母在倒序字母表中的序号乘以它的 $1$ 起始下标，再求和。 $|s|≤ 1000$，一遍扫描即可。 $a$ 对应 $26$， $z$ 对应 $1$，即 $26-(ord(c)-ord(a))$。 枚举 $(i,c)$（ $i$ 从 $1$ 计），累加 $i$ 与该序号之积。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3498.Reverse%20Degree%20of%20a%20String/README.md
class SolutionV1:
    def reverseDegree(self, s: str) -> int:
        ans = 0
        for i, c in enumerate(s, 1):
            x = 26 - (ord(c) - ord("a"))
            # 样例 1 中的一步  ans=0, i=1, x=26 → ans=26。
            ans += i * x
        return ans

Solution = SolutionV1



# 解法 2 · 字符编码表实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3498.%20Reverse%20Degree%20of%20a%20String
class SolutionV2:
  def reverseDegree(self, s: str) -> int:
    return sum((26 - (ord(c) - ord('a'))) * (i + 1)
               for i, c in enumerate(s))
