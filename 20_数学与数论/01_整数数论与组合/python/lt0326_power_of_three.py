# LeetCode 326 · 3 的幂 / Power of Three · Easy
# 配套笔记  ../LT_0326_数学与数论_3_的幂.md
# 三的幂可反复整除或使用上限常量性质。
# 手算样例 1（参数列表 → 参考结果）  [27] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #373
# https://leetcode.cn/problems/power-of-three/
# 试除法、数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0326.Power%20of%20Three/README.md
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

# 解法 1 · 试除法
# 判断 $n$ 是否为 $3$ 的幂。连乘直到溢出再比较亦可，但试除更直接：在 $n>2$ 时若不能被 $3$ 整除则否，否则除以 $3$。最终只剩 $1$ 则为是。 $n≤ 1$ 的情况自然落到最后的相等判断。 如果 $n \gt 2$，我们可以不断地将 $n$ 除以 $3$，如果不能整除，说明 $n$ 不是 $3$ 的幂，否则继续除以 $3$，直到 $n$ 小于等于 $2$。如果 $n$ 等于 $1$，说明 $n$ 是 $3$ 的幂，否则不是 $3$ 的幂。
# 时间复杂度 O(log_3n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0326.Power%20of%20Three/README.md
class SolutionV1:
    def isPowerOfThree(self, n: int) -> bool:
        # 1. 边界自测  令 n 恰好等于 2，不会进入循环体。若改变比较符号，最小反例是什么？
        while n > 2:
            if n % 3:
                return False
            # 2. 样例 1 中的一步  n=27 → n=9。
            n //= 3
        return n == 1

# 解法 2 · 数学
# 试除需 $O(log n)$ 次除法。 $32$ 位内最大 $3$ 的幂为 $3^{19}=1162261467$，正整数 $n$ 为 $3$ 的幂当且仅当它整除该值。一次取模即可。 如果 $n$ 是 $3$ 的幂，那么 $n$ 最大是 $3^{19} = 1162261467$，因此我们只需要判断 $n$ 是否是 $3^{19}$ 的约数即可。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0326.Power%20of%20Three/README.md
class SolutionV2:
    def isPowerOfThree(self, n: int) -> bool:
        return n > 0 and 1162261467 % n == 0

Solution = SolutionV1



# 解法 3 · 递归
# 递归解法速度反而更快。
# 按 3 反复约分最多 O(log₃ n) 次，使用固定最大幂整除判定则 O(1)；辅助 O(1)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/326.%20Power%20of%20Three%203%E7%9A%84%E5%B9%82.md
class SolutionV3(object):
    def isPowerOfThree(self, n):
        """
        :type n: int
        :rtype: bool
        """
        if n <= 0: return False
        if n == 1: return True
        if n % 3 == 0:
            return self.isPowerOfThree(n / 3)
        return False
