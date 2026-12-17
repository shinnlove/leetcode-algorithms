# LeetCode 1544 · 整理字符串 / Make The String Great · Easy
# 配套笔记  ../LT_1544_栈与队列_整理字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["leEeetcode"] → "leetcode"
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1269
# https://leetcode.cn/problems/make-the-string-great/
# 栈模拟、双指针、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1544.Make%20The%20String%20Great/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-the-string-great.md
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

# 解法 1 · 栈模拟
# 整理好的串不含相邻的大小写同一字母。反复从左扫描删除在 $n≤ 100$ 时可行，但一次删除可能让更早的一对撞上，需要来回走。 栈保存当前已整理前缀：新字符若与栈顶相差 $32$（恰为一对大小写），则弹出栈顶，相当于删掉这一对；否则入栈。线性扫完即得结果。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1544.Make%20The%20String%20Great/README.md
class SolutionV1:
    def makeGood(self, s: str) -> str:
        stk = []
        for c in s:
            if not stk or abs(ord(stk[-1]) - ord(c)) != 32:
                # 样例 1 中的一步  c="l", stk=[] → stk=["l"]。
                stk.append(c)
            else:
                stk.pop()
        return "".join(stk)

# 解法 2 · 双指针
# Instead of using extra space for a stack, we can simulate it in-place using two pointers. The left pointer `l` represents the "top" of our virtual stack, while the right pointer `r` scans through the input. Characters before position `l` form our result. When we find a bad pair, we "pop" by decrementing `l`.
# 时间: O(n) 空间: O(1) or O(n) depending on the language.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-the-string-great.md
class SolutionV2:
    def makeGood(self, s: str) -> str:
        l = 0
        s = list(s)
        for r in range(len(s)):
            if l > 0 and abs(ord(s[r]) - ord(s[l - 1])) == 32:
                l -= 1
            else:
                s[l] = s[r]
                l += 1
        return ''.join(s[:l])

# 解法 3 · 枚举所有候选
# A "bad" pair consists of the same letter in different cases adjacent to each other (like "aA" or "Aa"). We repeatedly scan the string looking for such pairs. When we find one, we remove both characters and restart the scan since removing a pair might create a new bad pair from previously non-adjacent characters.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-the-string-great.md
class SolutionV3:
    def makeGood(self, s: str) -> str:
        n = len(s)
        i = 0
        # 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            if i and s[i] != s[i - 1] and s[i].lower() == s[i - 1].lower():
                s = s[:i - 1] + s[i + 1:]
                n -= 2
                i -= 2
            i += 1
        return s

Solution = SolutionV1
