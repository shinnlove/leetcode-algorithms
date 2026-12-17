# LeetCode 1009 · 十进制整数的反码 / Complement of Base 10 Integer · Easy
# 配套笔记  ../LT_1009_位运算_十进制整数的反码.md
# 手算样例 1（参数列表 → 参考结果）  [5] → 2
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #687
# https://leetcode.cn/problems/complement-of-base-10-integer/
# 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1009.Complement%20of%20Base%2010%20Integer/README.md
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

# 解法 1 · 位运算
# 写成二进制再按位取反可以得到补数，但 $n$ 可达 $10^9$，且补数不含前导零对应的高位翻转， $n=0$ 还需单独得到 $1$。 从低到高逐位处理时，只需对 $n$ 中实际出现过的位取反并写入答案，处理完后 $n$ 右移为空即停，自然不会碰到更高的零位。 用 $i$ 记录当前位数，将 $(n\bmod 2)$ 取反后或入 $ans$ 的第 $i$ 位，直到 $n$ 变为 $0$。 我们首先判断 $n$ 是否为 $0$，如果是，则返回 $1$。 接着我们定义两个变量 $ans$ 和 $i$，初始化为 $0$。然后我们遍历 $n$，在每次遍历中，我们将 $ans$ 的第 $i$ 位设置为 $n$ 的第 $i$ 位取反，然后将 $i$ 加 $1$，并且 $n$ 右移 $1$ 位。 最后返回 $ans$ 即可。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为给定的十进制数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1009.Complement%20of%20Base%2010%20Integer/README.md
class SolutionV1:
    def bitwiseComplement(self, n: int) -> int:
        if n == 0:
            return 1
        ans = i = 0
        while n:
            ans |= (n & 1 ^ 1) << i
            # 样例 1 中的一步  i=0 → i=1。
            i += 1
            n >>= 1
        return ans

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(logn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/complement-of-base-10-integer.cpp
# Time:  O(logn)
# Space: O(1)

class SolutionV2(object):
    def bitwiseComplement(self, N):
        """
        :type N: int
        :rtype: int
        """
        mask = 1
        # 边界自测  令 N 恰好等于 mask，不会进入循环体。若改变比较符号，最小反例是什么？
        while N > mask:
            mask = mask*2+1
        return mask-N
