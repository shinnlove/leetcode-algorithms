# LeetCode 238 · 除了自身以外数组的乘积 / Product of Array Except Self · Medium
# 配套笔记  ../LT_0238_前后缀与差分_除了自身以外数组的乘积.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [24,12,8,6]
# 自测  [2,0,3] 应得到 [0,6,0]。每格只乘严格位于它左右两侧的元素，空侧的乘积为 1。
# 13_前后缀与差分 / 01_前后缀乘积 · 全局 #19
# https://leetcode.cn/problems/product-of-array-except-self/
# 结果数组存前缀积，逆向累乘后缀、独立前缀积与后缀积数组、逐个排除下标并枚举乘积
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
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

# 解法 1 · 结果数组存前缀积，逆向累乘后缀
# We can compute the product of all elements except the current one without using extra prefix and suffix arrays. Instead, we reuse the result array and build the answer in two simple passes: - In the first pass, we fill `res[i]` with the product of all elements to the left of `i` (prefix product). - In the second pass, we multiply each `res[i]` with the product of all elements to the right of `i` (`postfix` product).
# 时间: O(n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
class SolutionV1:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        res = [1] * (len(nums))

        prefix = 1
        for i in range(len(nums)):
            res[i] = prefix
            prefix *= nums[i]
        postfix = 1
        for i in range(len(nums) - 1, -1, -1):
            # 先使用右侧乘积更新答案，再乘当前元素供下一轮使用。
            res[i] *= postfix
            postfix *= nums[i]
        return res

# 解法 2 · 独立前缀积与后缀积数组
# For each index, we need the product of all elements before it and all elements after it. Instead of recomputing the product repeatedly, we can pre-compute two helpful arrays: - Prefix product: `pref[i]` = product of all elements to the left of `i` - Suffix product: `suff[i]` = product of all elements to the right of `i` Then, the final answer for each index is simply: result[i] = pref[i] × suff[i] This works because: - The …
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
class SolutionV2:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n
        pref = [0] * n
        suff = [0] * n

        pref[0] = suff[n - 1] = 1
        for i in range(1, n):
            pref[i] = nums[i - 1] * pref[i - 1]
        for i in range(n - 2, -1, -1):
            suff[i] = nums[i + 1] * suff[i + 1]
        for i in range(n):
            res[i] = pref[i] * suff[i]
        return res

# 解法 3 · 逐个排除下标并枚举乘积
# For each position in the array, we can compute the product of all other elements by multiplying every value except the one at the current index. This directly follows the problem statement and is the most straightforward approach: for each index, multiply all elements except itself. Although simple, this method is inefficient because it repeats a full pass through the array for every element.
# 时间: O(n ^ 2) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/products-of-array-discluding-self.md
class SolutionV3:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n

        for i in range(n):
            prod = 1
            for j in range(n):
                if i == j:
                    continue
                prod *= nums[j]

            res[i] = prod
        return res

Solution = SolutionV1
