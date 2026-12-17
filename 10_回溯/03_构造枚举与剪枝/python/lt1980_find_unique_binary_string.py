# LeetCode 1980 · 找出不同的二进制字符串 / Find Unique Binary String · Medium
# 配套笔记  ../LT_1980_回溯_找出不同的二进制字符串.md
# 手算样例 1（参数列表 → 参考结果）  [["01","10"]] → "11"
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1203
# https://leetcode.cn/problems/find-unique-binary-string/
# 计数 + 枚举、构造、回溯 (递归)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1980.Find%20Unique%20Binary%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-unique-binary-string.md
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

# 解法 1 · 计数 + 枚举
# $n$ 个长为 $n$ 的串，全集有 $2^n$ 个，必存在未出现者。按 Hamming 重量分类： $0$ 到 $n$ 共 $n+1$ 种重量，而串只有 $n$ 个，必缺一种重量。 用掩码记下已出现的 $1$ 的个数，再构造该个数个 $1$ 后补 $0$。
# 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为 nums 中字符串的总长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1980.Find%20Unique%20Binary%20String/README.md
class SolutionV1:
    def findDifferentBinaryString(self, nums: list[str]) -> str:
        mask = 0
        for x in nums:
            mask |= 1 << x.count("1")
        for i in count(0):
            if mask >> i & 1 ^ 1:
                return "1" * i + "0" * (len(nums) - i)

# 解法 2 · 构造
# 计数法需扫描全部比特。康托对角线更短：第 $i$ 位取与 $nums[i][i]$ 相反的值，所得串与每一个输入至少差一位。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是 nums 中字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1980.Find%20Unique%20Binary%20String/README.md
class SolutionV2:
    def findDifferentBinaryString(self, nums: list[str]) -> str:
        ans = [None] * len(nums)
        for i, s in enumerate(nums):
            ans[i] = "1" if s[i] == "0" else "0"
        return "".join(ans)

# 解法 3 · 回溯 (递归)
# We need to find any binary string of length `n` that is not in the given array. Since there are `2^n` possible strings but only `n` strings in the input, at least one must be missing. We can systematically try building strings character by character, checking at each complete string whether it exists in the set.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-unique-binary-string.md
class SolutionV3:
    def findDifferentBinaryString(self, nums: List[str]) -> str:
        strSet = {s for s in nums}

        def backtrack(i, cur):
            if i == len(nums):
                res = "".join(cur)
                return None if res in strSet else res

            res = backtrack(i + 1, cur)
            if res: return res

            cur[i] = "1"
            return backtrack(i + 1, cur)

        return backtrack(0, ["0" for _ in nums])

Solution = SolutionV1
