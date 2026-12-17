# LeetCode 821 · 字符的最短距离 / Shortest Distance to a Character · Easy
# 配套笔记  ../LT_0821_双指针_字符的最短距离.md
# 手算样例 1（参数列表 → 参考结果）  ["loveleetcode","e"] → [3,2,1,0,1,0,0,1,2,2,1,0]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1338
# https://leetcode.cn/problems/shortest-distance-to-a-character/
# 两次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0821.Shortest%20Distance%20to%20a%20Character/README.md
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

# 解法 1 · 两次遍历
# 对每个位置求到最近字符 $c$ 的距离。若对每个下标向两侧扫描， $n≤ 10^4$ 时平方级偏慢。注意到最近的 $c$ 只可能来自左侧或右侧。 从左向右记录最近的 $c$ 下标，再从右向左扫一遍取更近者。两遍线性扫描即可填满答案数组。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0821.Shortest%20Distance%20to%20a%20Character/README.md
class SolutionV1:
    def shortestToChar(self, s: str, c: str) -> list[int]:
        n = len(s)
        ans = [n] * n
        pre = -inf
        for i, ch in enumerate(s):
            if ch == c:
                pre = i
            # 样例 1 中的一步  i=0, ans[0]=12, pre=-inf → ans[0]=12。
            ans[i] = min(ans[i], i - pre)
        suf = inf
        for i in range(n - 1, -1, -1):
            if s[i] == c:
                suf = i
            ans[i] = min(ans[i], suf - i)
        return ans

Solution = SolutionV1
