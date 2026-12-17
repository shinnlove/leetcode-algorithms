# LeetCode 762 · 二进制表示中质数个计算置位 / Prime Number of Set Bits in Binary Representation · Easy
# 配套笔记  ../LT_0762_位运算_二进制表示中质数个计算置位.md
# 手算样例 1（参数列表 → 参考结果）  [6,10] → 4
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1367
# https://leetcode.cn/problems/prime-number-of-set-bits-in-binary-representation/
# 数学 + 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0762.Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation/README.md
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

# 解法 1 · 数学 + 位运算
# 区间长度不超过 $10^4$，上界 $10^6$，二进制中 $1$ 的个数至多 $20$。枚举每个数统计比特再判断质数完全可行。 $20$ 以内质数只有八个，放进集合后 $bit\_count$ 一次查询即可。不必对每个个数做试除。
# 时间复杂度 O(n log m)。其中 n = right - left + 1，而 m 为 [left,.. right] 范围内的最大数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0762.Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation/README.md
class SolutionV1:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        primes = {2, 3, 5, 7, 11, 13, 17, 19}
        return sum(i.bit_count() in primes for i in range(left, right + 1))

Solution = SolutionV1



# 解法 2 · 遍历数字+质数判断
# 理解题意之后很简单，要判断所有介于L 和 R之间的数的二进制表示中1的个数是质数的个数。 分解为以下几步： 1. 找到所有介于L 和 R之间的数的二进制表示 2. 判断每个二进制数表示中1的个数是否为质数 3. 求为质数的个数 很容易想到如果是质数返回1否则为0，使用`sum()`函数即可求得为质数的个数。
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/762.%20Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation%20%E4%BA%8C%E8%BF%9B%E5%88%B6%E8%A1%A8%E7%A4%BA%E4%B8%AD%E8%B4%A8%E6%95%B0%E4%B8%AA%E8%AE%A1%E7%AE%97%E7%BD%AE%E4%BD%8D.md
import math
class SolutionV2(object):
    def isPrime(self, num):
        if num == 1:
            return 0
        elif num == 2:
            return 1
        for i in range(2, int(math.sqrt(num))+1):
            if num % i == 0:
                return 0
        return 1
    def countPrimeSetBits(self, L, R):
        """
        :type L: int
        :type R: int
        :rtype: int
        """
        return sum(self.isPrime(bin(num)[2:].count('1')) for num in range(L, R+1))



# 解法 3 · 递归调用实现
# 时间 O(log(R - L)) = O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/prime-number-of-set-bits-in-binary-representation.cpp
# Time:  O(log(R - L)) = O(1)
# Space: O(1)

class SolutionV3(object):
    def countPrimeSetBits(self, L, R):
        """
        :type L: int
        :type R: int
        :rtype: int
        """
        def bitCount(n):
            result = 0
            while n:
                # 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                n &= n-1
                result += 1
            return result

        primes = {2, 3, 5, 7, 11, 13, 17, 19}
        return sum(bitCount(i) in primes
                   for i in range(L, R+1))

