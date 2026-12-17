# LeetCode 372 · 超级次方 / Super Pow · Medium
# 配套笔记  ../LT_0372_数组与哈希_超级次方.md
# 手算样例 1（参数列表 → 参考结果）  [2,[3]] → 8
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1484
# https://leetcode.cn/problems/super-pow/
# 快速幂
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0372.Super%20Pow/README.md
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

# 解法 1 · 快速幂
# $a$ 的指数是大整数 $b$ 的十进制数组，求 $a^b \bmod 1337$。直接把 $b$ 拼成整数再幂在语言限制下不便。按位展开 $b=…+e_i· 10^i$。 自低位向高位：答案乘 $a^{e}$，再把底数换成 $a^{10}$。快速幂取模保证每步 $O(log e)$。
# 时间复杂度 O(Σ_{i=0}^{n-1} log b_i)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0372.Super%20Pow/README.md
class SolutionV1:
    def superPow(self, a: int, b: list[int]) -> int:
        mod = 1337
        ans = 1
        for e in b[::-1]:
            # 样例 1 中的一步  ans=1, a=2, e=3 → ans=8。
            ans = ans * pow(a, e, mod) % mod
            a = pow(a, 10, mod)
        return ans

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 这个题是[50. Pow(x, n)][1]的拓展题，都是求幂的问题，但是这个题由于数值大，需要模1337，对于模什么数一般都是瞎选的，不用考虑这个题为什么模这个数。 我觉得这个题的难点在于，如何求数组表示的超级大的数字b次幂。原来是求幂也可以做展开，比如求2^23，相当于求(2^2)^10 * (2^3).也就是说把前面以求的结果求一次10次幂，然后再去求后面的幂。 注意这里每次计算的结果都要%1337，保留后面的部分。前面被模掉的部分对结果不影响的，所以不用顾虑太多，直接求模。
# 时间复杂度是O(N)，空间复杂度是O(1)。N是b的长度。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/372.%20Super%20Pow%20%E8%B6%85%E7%BA%A7%E6%AC%A1%E6%96%B9.md
class SolutionV2(object):
    def superPow(self, a, b):
        """
        :type a: int
        :type b: List[int]
        :rtype: int
        """
        res = 1
        for x in b:
            res = self.pow(res, 10) * self.pow(a, x) % 1337
        return res
        
    def pow(self, a, b):
        if b == 0 or a == 1: return 1
        if b % 2:
            return a * self.pow(a, b - 1) % 1337
        return self.pow((a * a) % 1337, b / 2) % 1337
