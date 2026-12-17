# LeetCode 880 · 索引处的解码字符串 / Decoded String at Index · Medium
# 配套笔记  ../LT_0880_栈与队列_索引处的解码字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["leet2code3",10] → "o"
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1731
# https://leetcode.cn/problems/decoded-string-at-index/
# 逆向思维
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0880.Decoded%20String%20at%20Index/README.md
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

# 解法 1 · 逆向思维
# 解码串由字母与重复数字生成，长度可达 $10^{18}$ 量级， $k$ 达 $10^9$，不能真正展开。第 $k$ 个字符由最后一次使长度覆盖 $k$ 的操作决定。 先正向累加解码长度 $m$，再逆向：数字把 $k$ 对当前长度取模并缩短 $m$，字母在 $k\equiv 0$ 时即为所求。这样只走两遍原串。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0880.Decoded%20String%20at%20Index/README.md
class SolutionV1:
    def decodeAtIndex(self, s: str, k: int) -> str:
        m = 0
        for c in s:
            if c.isdigit():
                m *= int(c)
            else:
                # 样例 1 中的一步  m=0 → m=1。
                m += 1
        for c in s[::-1]:
            k %= m
            if k == 0 and c.isalpha():
                return c
            if c.isdigit():
                m //= int(c)
            else:
                m -= 1

Solution = SolutionV1
