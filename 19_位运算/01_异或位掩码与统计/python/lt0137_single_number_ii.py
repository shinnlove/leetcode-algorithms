# LeetCode 137 · 只出现一次的数字 II / Single Number II · Medium
# 配套笔记  ../LT_0137_位运算_只出现一次的数字_II.md
# 其余每个数出现三次，按位模三或有限状态机。
# 手算样例 1（参数列表 → 参考结果）  [[2,2,3,2]] → 3
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #172
# https://leetcode.cn/problems/single-number-ii/
# 位运算、数字电路
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0137.Single%20Number%20II/README.md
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
# 其余数出现三次、一个出现一次，异或不再直接可用，因为 $x\oplus x\oplus x=x$。进阶仍要常数空间。按位统计 $1$ 的个数再模 $3$，出现三次的位被清掉，余数即答案对应位。符号位单独处理以免溢出。 我们可以枚举每个二进制位 $i$，对于每个二进制位，我们统计所有数字在该二进制位上的和，如果该二进制位上的和能被 $3$ 整除，那么只出现一次的数字在该二进制位上为 $0$，否则为 $1$。 C++ 在处理符号位时直接加上 INT_MIN，避免对有符号整数进行可能溢出的左移。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组的长度和数组中元素的范围。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0137.Single%20Number%20II/README.md
class SolutionV1:
    def singleNumber(self, nums: list[int]) -> int:
        ans = 0
        for i in range(32):
            # 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
            cnt = sum(num >> i & 1 for num in nums)
            if cnt % 3:
                if i == 31:
                    # 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    ans -= 1 << i
                else:
                    ans |= 1 << i
        return ans

# 解法 2 · 数字电路
# 方法一对每个位扫描整数组。用两个整数 $a,b$ 按位表示「该位出现次数模 $3$」，读入下一个数时按真值表更新，一遍扫描完成同样的模 $3$ 计数。 我们考虑一种更高效的方法，该方法使用数字电路来模拟上述的位运算。 一个整数的每个二进制位是 $0$ 或 $1$，只能表示 $2$ 种状态。但我们需要表示当前遍历过的所有整数的第 $i$ 位之和模 $3$ 的结果，因此，我们可以使用 $a$ 和 $b$ 两个整数来表示。那么会有以下三种情况： 1. 整数 $a$ 的第 $i$ 位为 $0$ 且整数 $b$ 的第 $i$ 位为 $0$，表示模 $3$ 结果是 $0$； 1. 整数 $a$ 的第 $i$ 位为 $0$ 且整数 $b$ 的第 $i$ 位为 $1$，表示模 $3$ 结果是 $1$； 1. 整数 $a$ 的第 $i$ 位为 $1$ 且整数 $b$ 的第 $i$ 位为 $0$，表示模 $3$ 结果是 $2$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0137.Single%20Number%20II/README.md
class SolutionV2:
    def singleNumber(self, nums: list[int]) -> int:
        a = b = 0
        for c in nums:
            aa = (~a & b & c) | (a & ~b & ~c)
            bb = ~a & (b ^ c)
            a, b = aa, bb
        return b

Solution = SolutionV1
