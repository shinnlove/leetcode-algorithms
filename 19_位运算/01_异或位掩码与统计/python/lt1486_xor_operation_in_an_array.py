# LeetCode 1486 · 数组异或操作 / XOR Operation in an Array · Easy
# 配套笔记  ../LT_1486_位运算_数组异或操作.md
# 手算样例 1（参数列表 → 参考结果）  [5,0] → 8
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1658
# https://leetcode.cn/problems/xor-operation-in-an-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1486.XOR%20Operation%20in%20an%20Array/README.md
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
# $n≤ 1000$，按下标生成 $start+2i$ 并依次异或即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1486.XOR%20Operation%20in%20an%20Array/README.md
class SolutionV1:
    def xorOperation(self, n: int, start: int) -> int:
        return reduce(xor, ((start + 2 * i) for i in range(n)))

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/xor-operation-in-an-array.cpp
# Time:  O(1)
# Space: O(1)

class SolutionV2(object):
    def xorOperation(self, n, start):
        """
        :type n: int
        :type start: int
        :rtype: int
        """
        def xorNums(n, start):
            def xorNumsBeginEven(n, start):
                assert(start%2 == 0)
                # 2*i ^ (2*i+1) = 1
                return ((n//2)%2)^((start+n-1) if n%2 else 0)

            return start^xorNumsBeginEven(n-1, start+1) if start%2 else xorNumsBeginEven(n, start)
        
        return int(n%2 and start%2) + 2*xorNums(n, start//2)


# Time:  O(n)
# Space: O(1)
import operator


