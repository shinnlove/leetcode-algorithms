# LeetCode 738 · 单调递增的数字 / Monotone Increasing Digits · Medium
# 配套笔记  ../LT_0738_贪心_单调递增的数字.md
# 手算样例 1（参数列表 → 参考结果）  [10] → 9
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1420
# https://leetcode.cn/problems/monotone-increasing-digits/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0738.Monotone%20Increasing%20Digits/README.md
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

# 解法 1 · 贪心
# 求不超过 $n$ 的最大各位非降数。从 $n$ 向下逐个检查位数过多；需要直接改数字本身。 从高位找到第一处下降后，若只把后面改成 $9$，前面可能仍大于原数。应把下降处左侧连续偏大的位都减一，直到重新非降，再把右侧全部置 $9$，得到的是不超过 $n$ 的最大非降数。 先扫到第一处 $s[i-1]>s[i]$，再回退减一，最后把 $i$ 之后写成 $9$。位数为 $O(log n)$。
# 时间复杂度 O(log n)，空间复杂度 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0738.Monotone%20Increasing%20Digits/README.md
class SolutionV1:
    def monotoneIncreasingDigits(self, n: int) -> int:
        # 样例 1 中的一步  n=10 → s=["1","0"]。
        s = list(str(n))
        i = 1
        while i < len(s) and s[i - 1] <= s[i]:
            i += 1
        if i < len(s):
            while i and s[i - 1] > s[i]:
                s[i - 1] = str(int(s[i - 1]) - 1)
                i -= 1
            i += 1
            while i < len(s):
                s[i] = '9'
                i += 1
        return int(''.join(s))

Solution = SolutionV1
