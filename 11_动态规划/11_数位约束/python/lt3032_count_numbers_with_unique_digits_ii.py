# LeetCode 3032 · 统计各位数字都不同的数字个数 II / Count Numbers With Unique Digits II · Easy
# 配套笔记  ../LT_3032_动态规划_统计各位数字都不同的数字个数_II.md
# 手算样例 1（参数列表 → 参考结果）  [1,20] → 19
# 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
# 11_动态规划 / 11_数位约束 · 全局 #1596
# https://leetcode.cn/problems/count-numbers-with-unique-digits-ii/
# 状态压缩 + 数位 DP、枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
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

# 解法 1 · 状态压缩 + 数位 DP
# 统计 $[a,b]$ 中各位互不相同的整数。区间可写成 $f(b)-f(a-1)$。按位枚举会遇到前导零与重复数字。 用二进制掩码记录已用数字，并带上是否贴上界，即可按数位 DP 计数。 $b ≤ 1000$，状态很少。 记忆化 $dfs(pos, mask, limit)$，前导零不占用掩码，空掩码表示尚未形成数字。
# 时间复杂度 O(10m 2^{10})，空间复杂度 O(m 2^{10})。其中 m 为 b 的位数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
class SolutionV1:
    def numberCount(self, a: int, b: int) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(pos: int, mask: int, limit: bool) -> int:
            if pos >= len(num):
                return 1 if mask else 0
            up = int(num[pos]) if limit else 9
            ans = 0
            for i in range(up + 1):
                if mask >> i & 1:
                    continue
                # 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                nxt = 0 if mask == 0 and i == 0 else mask | 1 << i
                ans += dfs(pos + 1, nxt, limit and i == up)
            return ans

        # 3. 样例 1 中的一步  a=1 → num="0"。
        num = str(a - 1)
        x = dfs(0, 0, True)
        dfs.cache_clear()
        num = str(b)
        y = dfs(0, 0, True)
        return y - x

# 解法 2 · 枚举
# $a,b ≤ 1000$，数位 DP 的状态开销并无必要。 直接枚举区间内每个整数，用集合判断各位是否互异即可，实现更短。
# 时间复杂度 O((b - a + 1) log b)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3032.Count%20Numbers%20With%20Unique%20Digits%20II/README.md
class SolutionV2:
    def numberCount(self, a: int, b: int) -> int:
        return sum(len(set(str(num))) == len(str(num)) for num in range(a, b + 1))

Solution = SolutionV1



# 解法 3 · 哈希表, bitmask, 组合计数
# 时间 O(logb)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-numbers-with-unique-digits-ii.cpp
# Time:  O(logb)
# Space: O(1)

# hash table, bitmasks, combinatorics
class SolutionV3(object):
    def numberCount(self, a, b):
        """
        :type a: int
        :type b: int
        :rtype: int
        """
        def popcount(x):
            return bin(x).count('1')

        def count2(n):
            if n == 0:
                return 0
            result = cnt = 1
            for i in range(n-1):
                cnt *= 9-i
                result += cnt
            return 9*result

        def count(x):
            n = base = 1
            while x//(base*10):
                base *= 10
                n += 1
            result = count2(n-1)
            lookup = 0
            cnt = functools.reduce(lambda accu, i: accu*(9-i), range(n-1), 1)
            for i in range(n):
                d = (x//base)%10
                base //= 10
                mask = lookup&(((1<<d)-1)-int(i == 0))
                result += ((d-int(i == 0))-popcount(mask))*cnt
                cnt //= 9-i
                if lookup&(1<<d):
                    break
                lookup |= 1<<d
            return result

        return count(b+1)-count(a)


