# LeetCode 1165 · 单行键盘 / Single-Row Keyboard · Easy
# 配套笔记  ../LT_1165_数组与哈希_单行键盘.md
# 手算样例 1（参数列表 → 参考结果）  ["abcdefghijklmnopqrstuvwxyz","cba"] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1915
# https://leetcode.cn/problems/single-row-keyboard/
# 哈希表或数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1165.Single-Row%20Keyboard/README.md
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

# 解法 1 · 哈希表或数组
# 每次移动代价是键盘上两字符下标之差的绝对值。先把键盘字符映射到位置，再从下标 $0$ 起依次累加 $|pos[c]-i|$ 并更新手指位置。不必每次在键盘串里线性查找。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 word 的长度；而 C 为字符集大小，本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1165.Single-Row%20Keyboard/README.md
class SolutionV1:
    def calculateTime(self, keyboard: str, word: str) -> int:
        pos = {c: i for i, c in enumerate(keyboard)}
        ans = i = 0
        for c in word:
            # 本轮对 ans 的贡献是 abs(pos[c] - i)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += abs(pos[c] - i)
            i = pos[c]
        return ans

Solution = SolutionV1
