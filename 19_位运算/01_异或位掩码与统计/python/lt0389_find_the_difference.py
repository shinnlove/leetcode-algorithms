# LeetCode 389 · 找不同 / Find the Difference · Easy
# 配套笔记  ../LT_0389_位运算_找不同.md
# 多出的一个字符可异或抵消求得。
# 手算样例 1（参数列表 → 参考结果）  ["abcd","abcde"] → "e"
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #386
# https://leetcode.cn/problems/find-the-difference/
# 计数、求和、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0389.Find%20the%20Difference/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference.md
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

# 解法 1 · 计数
# $t$ 由 $s$ 打乱后再加一个字母。统计差即可。 计数 $s$，扫 $t$ 减一，减成负数的字符即多出的那个。 我们可以用一个哈希表或数组 $cnt$ 统计字符串 $s$ 中每个字符出现的次数，再遍历字符串 $t$，对于每个字符，我们在 $cnt$ 中减去一次出现的次数，如果对应次数为负数，则说明该字符在 $t$ 中出现的次数大于在 $s$ 中出现的次数，因此该字符为被添加的字符。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串的长度，而 \Sigma 表示字符集，这里字符集为所有小写字母，所以 ／\Sigma／=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0389.Find%20the%20Difference/README.md
class SolutionV1:
    def findTheDifference(self, s: str, t: str) -> str:
        # 样例 1 中的一步  s="abcd" → cnt={"a":1,"b":1,"c":1,"d":1}。
        cnt = Counter(s)
        for c in t:
            cnt[c] -= 1
            if cnt[c] < 0:
                return c

# 解法 2 · 求和
# 计数需 $O(\Sigma)$ 空间。两边 ASCII 之和的差即多出字符的码点，常数空间。 我们可以将字符串 $t$ 中每个字符的 ASCII 码的值求和，再减去字符串 $s$ 中每个字符的 ASCII 码的值求和，最后的结果即为被添加的字符的 ASCII 码对应的值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0389.Find%20the%20Difference/README.md
class SolutionV2:
    def findTheDifference(self, s: str, t: str) -> str:
        a = sum(ord(c) for c in s)
        b = sum(ord(c) for c in t)
        return chr(b - a)

# 解法 3 · 排序
# After sorting both strings, corresponding characters at each position should match since `t` is a shuffled version of `s` plus one character. The first position where they differ reveals the added character. If all positions match, the added character is at the end of `t`.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference.md
class SolutionV3:
    def findTheDifference(self, s: str, t: str) -> str:
        s, t = sorted(s), sorted(t)
        for c1, c2 in zip(s, t):
            if c1 != c2:
                return c2
        return t[-1]

Solution = SolutionV1
