# LeetCode 2325 · 解密消息 / Decode the Message · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1212
# https://leetcode.cn/problems/decode-the-message/
# 数组或哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2325.Decode%20the%20Message/README.md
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

# 解法 1 · 数组或哈希表
# 密钥按首次出现的字母依次对应 $a,b,c,\ldots$。 $key$ 与 $message$ 均不超过 $2000$，建表后替换即可。 用哈希表记下每个字母第一次出现时分到的明文，空格保持空格。遍历 $message$ 按表写出译文，避免对每个字符重新扫描密钥。
# 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别为 key 和 message 的长度；而 C 为字符集大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2325.Decode%20the%20Message/README.md
class SolutionV1:
    def decodeMessage(self, key: str, message: str) -> str:
        d = {" ": " "}
        i = 0
        for c in key:
            if c not in d:
                d[c] = ascii_lowercase[i]
                i += 1
        return "".join(d[c] for c in message)

Solution = SolutionV1



# 解法 2 · string, 哈希表
# 代码使用字符编码表。 完整实现位于本题的 Python 文件。返回处 `return "".join(map(lambda x: chr(ord('a')+x), (lookup[x] if x >= 0 else x for x in map(f, message))))` 给出了这一版最终取值的位置。
# 时间 O(n + m)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/decode-the-message.cpp
# Time:  O(n + m)
# Space: O(1)

import itertools


# string, hash table
class SolutionV2(object):
    def decodeMessage(self, key, message):
        """
        :type key: str
        :type message: str
        :rtype: str
        """
        f = lambda x: ord(x)-ord('a')
        lookup = [-1]*26
        i = 0
        for x in map(f, key):
            if x < 0 or lookup[x] != -1:
                continue
            lookup[x] = i
            i += 1
        return "".join(map(lambda x: chr(ord('a')+x), (lookup[x] if x >= 0 else x for x in map(f, message))))
    
