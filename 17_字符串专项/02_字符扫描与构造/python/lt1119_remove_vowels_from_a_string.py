# LeetCode 1119 · 删去字符串中的元音 / Remove Vowels from a String · Easy
# 配套笔记  ../LT_1119_字符串专项_删去字符串中的元音.md
# 手算样例 1（参数列表 → 参考结果）  ["leetcodeisacommunityforcoders"] → "ltcdscmmntyfrcdrs"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1952
# https://leetcode.cn/problems/remove-vowels-from-a-string/
# 模拟、哈希集合、双指针 (In-Place)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1119.Remove%20Vowels%20from%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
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
# 过滤元音是逐字符判定，一次扫描并跳过 `aeiou` 即可拼出结果。多次调用替换函数会重复遍历，没有必要。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1119.Remove%20Vowels%20from%20a%20String/README.md
class SolutionV1:
    def removeVowels(self, s: str) -> str:
        return "".join(c for c in s if c not in "aeiou")

# 解法 2 · 哈希集合
# 时间: O(n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
class SolutionV2:
    def removeVowels(self, s: str) -> str:
        vowels = set("aeiou")
        res = []
        for c in s:
            if c not in vowels:
                res.append(c)
        return "".join(res)

# 解法 3 · 双指针 (In-Place)
# 时间: O(n) 空间: O(n) for the character array.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
class SolutionV3:
    def removeVowels(self, s: str) -> str:
        chars = list(s)
        j = 0
        for i in range(len(chars)):
            if chars[i] not in "aeiou":
                chars[j] = chars[i]
                j += 1
        return "".join(chars[:j])

Solution = SolutionV1
