# LeetCode 1317 · 将整数转换为两个无零整数的和 / Convert Integer to the Sum of Two No-Zero Integers · Easy
# 配套笔记  ../LT_1317_数学与数论_将整数转换为两个无零整数的和.md
# 手算样例 1（参数列表 → 参考结果）  [2] → [1,1]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1339
# https://leetcode.cn/problems/convert-integer-to-the-sum-of-two-no-zero-integers/
# 直接枚举、直接枚举（另一种写法）、暴力枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1317.Convert%20Integer%20to%20the%20Sum%20of%20Two%20No-Zero%20Integers/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/171/a/1317.md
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

# 解法 1 · 直接枚举
# $n ≤ 10^4$，满足 $a+b=n$ 且十进制均不含 $0$ 的拆分一定存在。从 $a=1$ 递增，令 $b=n-a$，把两数拼成字符串检查是否出现 `'0'`，第一次命中即可返回。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1317.Convert%20Integer%20to%20the%20Sum%20of%20Two%20No-Zero%20Integers/README.md
class SolutionV1:
    def getNoZeroIntegers(self, n: int) -> list[int]:
        for a in count(1):
            # 样例 1 中的一步  n=2, a=1 → b=1。
            b = n - a
            if "0" not in f"{a}{b}":
                return [a, b]

# 解法 2 · 直接枚举（另一种写法）
# 方法一借助字符串拼接判断零。改为对 $a$、 $b$ 分别除十检查余数，避免构造字符串，额外空间降为常数，枚举顺序不变。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1317.Convert%20Integer%20to%20the%20Sum%20of%20Two%20No-Zero%20Integers/README.md
class SolutionV2:
    def getNoZeroIntegers(self, n: int) -> list[int]:
        def f(x: int) -> bool:
            while x:
                if x % 10 == 0:
                    return False
                x //= 10
            return True

        for a in count(1):
            b = n - a
            if f(a) and f(b):
                return [a, b]

# 解法 3 · 暴力枚举
# 枚举 $a=1,2,3,\dots,n-1$，如果 $a$ 和 $n-a$ 都不包含 $0$，那么返回 $[a,n-a]$。 由于方法三给出了具体的构造方法，所以答案是一定存在的。注意题目保证 $n≥ 2$。
# 时间复杂度：O(nlog n)。每个数字需要 O(log n) 的时间判断是否包含 0。 空间复杂度：O(log n) 或 O(1)，取决于是否用到字符串。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/171/a/1317.md
class SolutionV3:
    def getNoZeroIntegers(self, n: int) -> List[int]:
        for a in count(1):  # 枚举 a=1,2,3,...
            if '0' not in str(a) and '0' not in str(n - a):
                return [a, n - a]

Solution = SolutionV1
