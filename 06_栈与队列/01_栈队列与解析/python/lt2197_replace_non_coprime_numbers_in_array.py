# LeetCode 2197 · 替换数组中的非互质数 / Replace Non-Coprime Numbers in Array · Hard
# 配套笔记  ../LT_2197_栈与队列_替换数组中的非互质数.md
# 手算样例 1（参数列表 → 参考结果）  [[6,4,3,2,7,6,2]] → [12,7,6]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1543
# https://leetcode.cn/problems/replace-non-coprime-numbers-in-array/
# 栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2197.Replace%20Non-Coprime%20Numbers%20in%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2197.%20Replace%20Non-Coprime%20Numbers%20in%20Array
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

# 解法 1 · 栈
# 相邻不互质则换成它们的 LCM，并继续与两侧合并，直到不能再合。三个数的合并与结合律无关，结果都是 LCM，因而可以只向左合。 栈顶与新来的数若不互质，就弹出并用 LCM 替换栈顶，循环直到互质或栈中不足两个。 每元素至多入出栈一次，中间 $\gcd$ 的代价为对数。
# 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 M 为数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2197.Replace%20Non-Coprime%20Numbers%20in%20Array/README.md
class SolutionV1:
    def replaceNonCoprimes(self, nums: list[int]) -> list[int]:
        stk = []
        for x in nums:
            # 样例 1 中的一步  x=6, stk=[] → stk=[6]。
            stk.append(x)
            while len(stk) > 1:
                x, y = stk[-2:]
                g = gcd(x, y)
                if g == 1:
                    break
                stk.pop()
                stk[-1] = x * y // g
        return stk

# 解法 2 · 逐项维护状态
# 时间 O(nlog 10^8)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2197.%20Replace%20Non-Coprime%20Numbers%20in%20Array
class SolutionV2:
  def replaceNonCoprimes(self, nums: list[int]) -> list[int]:
    ans = []

    for num in nums:
      while ans and math.gcd(ans[-1], num) > 1:
        num = math.lcm(ans.pop(), num)
      ans.append(num)

    return ans

Solution = SolutionV1



# 解法 3 · 数学, 栈
# 时间 O(nlogm), m is the max of nums，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/replace-non-coprime-numbers-in-array.cpp
# Time:  O(nlogm), m is the max of nums
# Space: O(1)

# math, stack
class SolutionV3(object):
    def replaceNonCoprimes(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        def gcd(a, b):  # Time: O(log(min(a, b)))
            while b:
                a, b = b, a%b
            return a

        result = []
        for x in nums:
            while True:
                g = gcd(result[-1] if result else 1, x)
                if g == 1:
                    break
                x *= result.pop()//g
            result.append(x)
        return result
