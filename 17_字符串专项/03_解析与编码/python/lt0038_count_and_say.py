# LeetCode 38 · 外观数列 / Count and Say · Medium
# 配套笔记  ../LT_0038_字符串专项_外观数列.md
# 对上一项按连续段计数后编码。
# 手算样例 1（参数列表 → 参考结果）  [4] → "1211"
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #324
# https://leetcode.cn/problems/count-and-say/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0038.Count%20and%20Say/README.md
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

# 解法 1 · 游程分组生成下一项
# 第 $n$ 项由第 $n-1$ 项描述而来，没有更直接的通项公式。 $n ≤ 30$，从 `"1"` 出发迭代 $n-1$ 次即可。 每一项都是对上一项做行程长度编码：将连续相同字符写成「次数 + 字符」。我们可以用双指针扫描当前串 $s$，把每一段的长度与字符追加到新串。题目进阶要求使用迭代，可以避免递归带来的调用栈开销。
# Lⱼ 为第 j 项长度。逐项编码时间 O(Σ Lⱼ)，保存上一项和当前项 O(max Lⱼ)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0038.Count%20and%20Say/README.md
class SolutionV1:
    def countAndSay(self, n: int) -> str:
        s = '1'
        for _ in range(n - 1):
            i = 0
            t = []
            while i < len(s):
                j = i
                while j < len(s) and s[j] == s[i]:
                    # 样例 1 中的一步  j=0 → j=1。
                    j += 1
                t.append(str(j - i))
                t.append(str(s[i]))
                i = j
            s = ''.join(t)
        return s

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n * 2^n)，空间 O(2^n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-and-say.cpp
# Time:  O(n * 2^n)
# Space: O(2^n)

class SolutionV2(object):
    # @return a string
    def countAndSay(self, n):
        seq = "1"
        for i in range(n - 1):
            seq = self.getNext(seq)
        return seq

    def getNext(self, seq):
        i, next_seq = 0, ""
        while i < len(seq):
            cnt = 1
            while i < len(seq) - 1 and seq[i] == seq[i + 1]:
                cnt += 1
                i += 1
            next_seq += str(cnt) + seq[i]
            i += 1
        return next_seq

