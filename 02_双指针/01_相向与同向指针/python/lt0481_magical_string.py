# LeetCode 481 · 神奇字符串 / Magical String · Medium
# 配套笔记  ../LT_0481_双指针_神奇字符串.md
# 手算样例 1（参数列表 → 参考结果）  [6] → 3
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1458
# https://leetcode.cn/problems/magical-string/
# 模拟构造过程
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0481.Magical%20String/README.md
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

# 解法 1 · 模拟构造过程
# 魔术串由自身的游程长度描述：第一组一个 $1$，第二组两个 $2$，之后 $1$ 与 $2$ 交替，组大小由串本身给出。要求前 $n$ 位中 $1$ 的个数。 从已知前缀 $122$ 出发，指针 $i$ 指向「下一组该出现几次」，末位决定下一组是 $1$ 还是 $2$（用 $3-pre$ 翻转），直到长度达到 $n$。 构造与计数同一趟完成。组大小读的是已经写下的字符，因此指针 $i$ 不会超过当前长度。
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0481.Magical%20String/README.md
class SolutionV1:
    def magicalString(self, n: int) -> int:
        s = [1, 2, 2]
        i = 2
        while len(s) < n:
            # 样例 1 中的一步  s[-1]=2 → pre=2。
            pre = s[-1]
            cur = 3 - pre
            s += [cur] * s[i]
            i += 1
        return s[:n].count(1)

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/magical-string.cpp
# Time:  O(n)
# Space: O(logn)

import itertools


class SolutionV2(object):
    def magicalString(self, n):
        """
        :type n: int
        :rtype: int
        """
        def gen():  # see figure 1 on page 3 of http://www.emis.ams.org/journals/JIS/VOL15/Nilsson/nilsson5.pdf
            for c in 1, 2, 2:
                yield c
            for i, c in enumerate(gen()):
                # 边界自测  令 i 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                if i > 1:
                    for _ in range(c):
                        yield i % 2 + 1

        return sum(c & 1 for c in itertools.islice(gen(), n))

