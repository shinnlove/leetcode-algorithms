# LeetCode 1071 · 字符串的最大公因子 / Greatest Common Divisor of Strings · Easy
# 配套笔记  ../LT_1071_字符串专项_字符串的最大公因子.md
# 公共重复单元长度受最大公约数约束。
# 手算样例 1（参数列表 → 参考结果）  ["ABCABC","ABC"] → "ABC"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #169
# https://leetcode.cn/problems/greatest-common-divisor-of-strings/
# 数学、Iteration (空间压缩)、Greatest Common Divisor (空间压缩)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1071.Greatest%20Common%20Divisor%20of%20Strings/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/greatest-common-divisor-of-strings.md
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

# 解法 1 · 数学
# 枚举仍要按长度尝试多种前缀。若存在公因子，则 $s_1+s_2=s_2+s_1$，且最长因子长度恰为 $\gcd(|s_1|,|s_2|)$。 先判断拼接交换是否相等，再直接取 $s_1$ 的前 $\gcd$ 个字符，省去逐长度验证。 若存在公因子串，则 $s_1+s_2=s_2+s_1$。此时最长公因子串的长度等于 $\gcd(|s_1|,|s_2|)$。
# 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为两个字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1071.Greatest%20Common%20Divisor%20of%20Strings/README.md
class SolutionV1:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        if str1 + str2 != str2 + str1:
            return ''
        # 样例 1 中的一步  str1="ABCABC", str2="ABC" → n=3。
        n = gcd(len(str1), len(str2))
        return str1[:n]

# 解法 2 · 迭代推进 (空间压缩)
# Instead of constructing repeated strings and comparing them (which uses extra space), we can validate a candidate divisor by checking character-by-character using modular indexing. Each character at position `i` should match the character at position `i % l` in the candidate prefix.
# 时间: O(min(m, n) * (m + n)) 空间: O(g) for the output string.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/greatest-common-divisor-of-strings.md
class SolutionV2:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        m, n = len(str1), len(str2)
        # 边界自测  令 m 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
        if m < n:
            m, n = n, m
            str1, str2 = str2, str1

        for l in range(n, 0, -1):
            if m % l != 0 or n % l != 0:
                continue

            valid = True
            for i in range(m):
                if str1[i] != str2[i % l]:
                    valid = False
                    break
            if not valid: continue

            for i in range(l, n):
                if str2[i] != str2[i % l]:
                    valid = False
                    break
            if valid: return str2[:l]

        return ""

# 解法 3 · Greatest Common Divisor (空间压缩)
# We can avoid the concatenation check (which requires O(m+n) space) by directly validating the divisor property. Compute the GCD of the lengths, then verify that every character in both strings matches the corresponding character in the first `g` characters, using modular indexing.
# 时间: O(m + n) 空间: O(g) for the output string.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/greatest-common-divisor-of-strings.md
class SolutionV3:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        g = math.gcd(len(str1), len(str2))

        if all(str1[i] == str1[i % g] for i in range(len(str1))) and \
           all(str2[i] == str1[i % g] for i in range(len(str2))):
            return str1[:g]
        return ""

Solution = SolutionV1
