# LeetCode 728 · 自除数 / Self Dividing Numbers · Easy
# 配套笔记  ../LT_0728_数学与数论_自除数.md
# 手算样例 1（参数列表 → 参考结果）  [1,22] → [1,2,3,4,5,6,7,8,9,11,12,15,22]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #951
# https://leetcode.cn/problems/self-dividing-numbers/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0728.Self%20Dividing%20Numbers/README.md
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
# 区间上界为 $10^4$，判断一个数是否能被自己的每一位整除只需拆位。线性枚举区间内每个数完全可行。 含 $0$ 的数无法整除对应位，应直接排除。其余位则检查 $x$ 能否被该位整除。 对每个 $x$ 用 $y$ 逐位取末位，遇 $0$ 或不能整除则否，全部通过则收入答案。
# 时间复杂度 O(n log_{10} M)。其中 n 是区间 [left, right] 中的元素个数，而 M = right，表示区间中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0728.Self%20Dividing%20Numbers/README.md
class SolutionV1:
    def selfDividingNumbers(self, left: int, right: int) -> list[int]:
        def check(x: int) -> bool:
            # 样例 1 中的一步  x=18 → y=18。
            y = x
            while y:
                if y % 10 == 0 or x % (y % 10):
                    return False
                y //= 10
            return True

        return [x for x in range(left, right + 1) if check(x)]

Solution = SolutionV1
