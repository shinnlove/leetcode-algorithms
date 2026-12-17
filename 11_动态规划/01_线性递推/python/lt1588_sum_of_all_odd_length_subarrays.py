# LeetCode 1588 · 所有奇数长度子数组的和 / Sum of All Odd Length Subarrays · Easy
# 配套笔记  ../LT_1588_动态规划_所有奇数长度子数组的和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,2,5,3]] → 58
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1751
# https://leetcode.cn/problems/sum-of-all-odd-length-subarrays/
# 动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1588.Sum%20of%20All%20Odd%20Length%20Subarrays/README.md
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

# 解法 1 · 动态规划
# 求所有奇数长度子数组的元素和。 $n$ 通常不超过 $100$，三重循环可过，但会重复累加同一元素。以 $i$ 结尾的奇数长、偶数长子数组个数有闭式。 令 $f[i]$、 $g[i]$ 分别为以 $i$ 结尾的奇数长、偶数长子数组之和。奇数段由上一位置的偶数段接上 $arr[i]$ 得到，个数为 $i/2+1$；偶数段对称。答案累加全部 $f[i]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1588.Sum%20of%20All%20Odd%20Length%20Subarrays/README.md
class SolutionV1:
    def sumOddLengthSubarrays(self, arr: list[int]) -> int:
        n = len(arr)
        # 1. 样例 1 中的一步  n=5 → f=[0,0,0,0,0]。
        f = [0] * n
        g = [0] * n
        ans = f[0] = arr[0]
        for i in range(1, n):
            f[i] = g[i - 1] + arr[i] * (i // 2 + 1)
            g[i] = f[i - 1] + arr[i] * ((i + 1) // 2)
            # 2. 本轮对 ans 的贡献是 f[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f[i]
        return ans

# 解法 2 · 动态规划（空间优化）
# 每个状态只读前一位的 $f,g$，两个滚动变量即可。时间仍线性，额外数组可以去掉。
# 时间复杂度 O(n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1588.Sum%20of%20All%20Odd%20Length%20Subarrays/README.md
class SolutionV2:
    def sumOddLengthSubarrays(self, arr: list[int]) -> int:
        ans, f, g = arr[0], arr[0], 0
        for i in range(1, len(arr)):
            ff = g + arr[i] * (i // 2 + 1)
            gg = f + arr[i] * ((i + 1) // 2)
            f, g = ff, gg
            # 本轮对 ans 的贡献是 f。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f
        return ans

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-all-odd-length-subarrays.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV3(object):
    def sumOddLengthSubarrays(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        def ceil_divide(a, b):
            return (a+(b-1))//b
 
        # begin\pos |0   i       (n-1)
        # ----------------------------
        # 0          --101....      ↑
        # 1           -010....    i-0+1
        # i            101....      ↓
        #              ← (n-1-i+1) →
        #
        # for each number x with its position i, we want to know how many odd length subarrays is with x,
        # as the graph depicted above,
        # (begin, pos) pair represents a subarray arr[begin:pos+1] containing x, marked 1 if odd length else 0,
        # so the total number of 0 and 1 are exactly the total number of subarrays with x, which is (i-0+1)*((len(arr)-1)-i+1),
        # because the number of 1 is always equal to or one more than the number of 0, (always begins with 1010... and alternatively flips)
        # so there are ceil((i-0+1)*((len(arr)-1)-i+1)/2) odd length subarrays with x
        # 
        return sum(x * ceil_divide((i-0+1)*((len(arr)-1)-i+1), 2) for i, x in enumerate(arr))
