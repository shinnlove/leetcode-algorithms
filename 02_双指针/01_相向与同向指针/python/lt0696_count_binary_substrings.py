# LeetCode 696 · 计数二进制子串 / Count Binary Substrings · Easy
# 配套笔记  ../LT_0696_双指针_计数二进制子串.md
# 相邻 0/1 段贡献为两段长度较小值。
# 手算样例 1（参数列表 → 参考结果）  ["00110011"] → 6
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #436
# https://leetcode.cn/problems/count-binary-substrings/
# 遍历计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0696.Count%20Binary%20Substrings/README.md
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
# 统计由连续相同 $0$ 与连续相同 $1$ 组成、且两段长度相等的子串。枚举所有子串是平方级。 按连续段切分，相邻两段能贡献 $min(pre,cur)$ 个合法子串。扫完所有段即可。 我们可以遍历字符串 $s$，用一个变量 $pre$ 记录上一个连续字符的数量，另一个变量 $cur$ 记录当前连续字符的数量。那么以当前字符结尾的满足条件的子串数量为 $min(pre, cur)$。我们将 $min(pre, cur)$ 累加到答案中，并将 $cur$ 的值赋给 $pre$，继续遍历字符串 $s$ 直到结束。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0696.Count%20Binary%20Substrings/README.md
class SolutionV1:
    def countBinarySubstrings(self, s: str) -> int:
        n = len(s)
        ans = i = 0
        pre = 0
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            j = i + 1
            while j < n and s[j] == s[i]:
                # 2. 样例 1 中的一步  j=1 → j=2。
                j += 1
            cur = j - i
            ans += min(pre, cur)
            pre = cur
            i = j
        return ans

Solution = SolutionV1
