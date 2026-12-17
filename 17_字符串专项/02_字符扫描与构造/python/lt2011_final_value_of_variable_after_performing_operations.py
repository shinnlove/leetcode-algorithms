# LeetCode 2011 · 执行操作后的变量值 / Final Value of Variable After Performing Operations · Easy
# 配套笔记  ../LT_2011_字符串专项_执行操作后的变量值.md
# 手算样例 1（参数列表 → 参考结果）  [["--X","X++","X++"]] → 1
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1123
# https://leetcode.cn/problems/final-value-of-variable-after-performing-operations/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2011.Final%20Value%20of%20Variable%20After%20Performing%20Operations/README.md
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

# 解法 1 · 计数
# 操作仅四种，且 $n ≤ 100$，顺序模拟即可。`++X` 与 `X++` 都使变量加一，`--X` 与 `X--` 都减一，真正起作用的是中间那个字符。 因此对每个串看 $s[1]$ 是否为 `'+'`，将 $+1$ 或 $-1$ 求和。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 operations 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2011.Final%20Value%20of%20Variable%20After%20Performing%20Operations/README.md
class SolutionV1:
    def finalValueAfterOperations(self, operations: list[str]) -> int:
        return sum(1 if s[1] == '+' else -1 for s in operations)

Solution = SolutionV1
