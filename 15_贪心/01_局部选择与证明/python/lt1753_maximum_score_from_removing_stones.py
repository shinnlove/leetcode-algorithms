# LeetCode 1753 · 移除石子的最大得分 / Maximum Score From Removing Stones · Medium
# 配套笔记  ../LT_1753_贪心_移除石子的最大得分.md
# 手算样例 1（参数列表 → 参考结果）  [2,4,6] → 6
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1798
# https://leetcode.cn/problems/maximum-score-from-removing-stones/
# 贪心 + 模拟、贪心 + 数学、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1753.Maximum%20Score%20From%20Removing%20Stones/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/227/b/1753.md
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

# 解法 1 · 贪心 + 模拟
# 每次从两堆非空堆各取一石。贪心总是削减当前最大的两堆，直到至少两堆为空。石子总数有限，模拟可行。 将三元组排序后反复减少后两堆并重新排序，计数即得分。
# 时间复杂度 O(n)。其中 n 为石子总数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1753.Maximum%20Score%20From%20Removing%20Stones/README.md
class SolutionV1:
    def maximumScore(self, a: int, b: int, c: int) -> int:
        # 1. 样例 1 中的一步  a=2, b=4, c=6 → s=[2,4,6]。
        s = sorted([a, b, c])
        ans = 0
        while s[1]:
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
            s[1] -= 1
            # 3. s 以 2 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            s[2] -= 1
            s.sort()
        return ans

# 解法 2 · 贪心 + 数学
# 方法一按步模拟。设 $a≤ b≤ c$：若 $a+b≤ c$，较小两堆都会先被耗尽，得分为 $a+b$；否则最终得分是 $⌊(a+b+c)/2⌋$。 $O(1)$ 求出。
# 时间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1753.Maximum%20Score%20From%20Removing%20Stones/README.md
class SolutionV2:
    def maximumScore(self, a: int, b: int, c: int) -> int:
        a, b, c = sorted([a, b, c])
        if a + b < c:
            return a + b
        return (a + b + c) >> 1

# 解法 3 · 逐项维护状态
# 设 $s = a+b+c$，$m = max(a,b,c)$。 定理：最大分数为 $min≤ft(≤ft⌊\dfrac{s}{2}\right⌋,s-m\right)$。 证明+具体操作方案
# 时间复杂度：O(1)。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/227/b/1753.md
class SolutionV3:
    def maximumScore(self, a: int, b: int, c: int) -> int:
        s = a + b + c
        m = max(a, b, c)
        return min(s // 2, s - m)

Solution = SolutionV1
