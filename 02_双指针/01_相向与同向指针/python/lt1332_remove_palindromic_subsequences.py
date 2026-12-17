# LeetCode 1332 · 删除回文子序列 / Remove Palindromic Subsequences · Easy
# 配套笔记  ../LT_1332_双指针_删除回文子序列.md
# 手算样例 1（参数列表 → 参考结果）  ["ababa"] → 1
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1398
# https://leetcode.cn/problems/remove-palindromic-subsequences/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1332.Remove%20Palindromic%20Subsequences/README.md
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

# 解法 1 · 脑筋急转弯
# 每次删除一个回文子序列，字符只有 `'a'`、`'b'`。任意同字母子序列都是回文，故至多两次（先删完 `'a'` 再删完 `'b'`）。若 $s$ 本身已是回文，一次即可。判断 $s$ 是否等于其反转即可在两者之间抉择。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1332.Remove%20Palindromic%20Subsequences/README.md
class SolutionV1:
    def removePalindromeSub(self, s: str) -> int:
        return 1 if s[::-1] == s else 2

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/remove-palindromic-subsequences.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV2(object):
    def removePalindromeSub(self, s):
        """
        :type s: str
        :rtype: int
        """
        def is_palindrome(s):
            for i in range(len(s)//2):
                if s[i] != s[-1-i]:
                    return False
            return True
        
        return 2 - is_palindrome(s) - (s == "")
