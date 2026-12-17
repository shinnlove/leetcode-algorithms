# LeetCode 1910 · 删除一个字符串中所有出现的给定子字符串 / Remove All Occurrences of a Substring · Medium
# 配套笔记  ../LT_1910_栈与队列_删除一个字符串中所有出现的给定子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["daabcbaabcbc","abc"] → "dab"
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #569
# https://leetcode.cn/problems/remove-all-occurrences-of-a-substring/
# 暴力替换、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1910.Remove%20All%20Occurrences%20of%20a%20Substring/README.md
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

# 解法 1 · 暴力替换
# $s$ 与 $part$ 长度分别不超过 $10^3$，反复寻找并删除一次出现的代价可接受，不必先构造自动机。 每次用库函数替换最左侧的 $part$，直到不再出现。删除后可能拼出新的 $part$，因此必须循环而非只扫一遍。 总长度每次至少缩短 $|part|$，循环次数有上界，实现与题意一致。 我们循环判断 $s$ 中是否存在字符串 $part$，是则进行一次替换，继续循环此操作，直至 $s$ 中不存在字符串 $part$，返回此时的 $s$ 作为答案字符串。
# 时间复杂度 O(n^2 + nm)，空间复杂度 O(n + m)。其中 n 和 m 分别是字符串 s 和字符串 part 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1910.Remove%20All%20Occurrences%20of%20a%20Substring/README.md
class SolutionV1:
    def removeOccurrences(self, s: str, part: str) -> str:
        while part in s:
            # 样例 1 中的一步  part="abc", s="daabcbaabcbc" → s="dabaabcbc"。
            s = s.replace(part, '', 1)
        return s

# 解法 2 · 栈
# 方法一每删掉一次就要重新扫描整串。 $|s|$ 每次至少减少 $1$，轮数可达 $O(n)$，总时间是 $O(n^2)$。 从左往右读时，当前结果里若还有 $part$，最左侧的那一次一定贴在当前结果的末尾：更早的出现在读到它的时候就已经删掉了。 因此用一个栈保存还没被删掉的字符。每压入一个字符，若末尾的 $m$ 个字符等于 $part$ 就弹出。一遍扫描即按题意完成所有删除。 用字符串 $st$ 模拟栈，从左到右扫描 $s$。把当前字符追加到 $st$ 末尾；若 $st$ 的长度至少为 $m = |part|$，且末尾 $m$ 个字符恰好是 $part$，则删掉这 $m$ 个字符。扫描结束后， $st$ 就是答案。 这样做与方法一等价：任意时刻 $st$ 中都不含 $part$，下一次能匹配上的 $part$ 必然以当前字符结尾，也就是剩余字符串中最左侧的一次出现。
# 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别是 s 和 part 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1910.Remove%20All%20Occurrences%20of%20a%20Substring/README.md
class SolutionV2:
    def removeOccurrences(self, s: str, part: str) -> str:
        m = len(part)
        st = []
        for c in s:
            st.append(c)
            if len(st) >= m and ''.join(st[-m:]) == part:
                del st[-m:]
        return ''.join(st)

Solution = SolutionV1



# 解法 3 · kmp solution
# 时间 O(n + m)，空间 O(n + m)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/remove-all-occurrences-of-a-substring.cpp
# Time:  O(n + m)
# Space: O(n + m)

# kmp solution
class SolutionV3(object):
    def removeOccurrences(self, s, part):
        """
        :type s: str
        :type part: str
        :rtype: str
        """
        def getPrefix(pattern):
            prefix = [-1]*len(pattern)
            j = -1
            for i in range(1, len(pattern)):
                while j != -1 and pattern[j+1] != pattern[i]:
                    j = prefix[j]
                if pattern[j+1] == pattern[i]:
                    j += 1
                prefix[i] = j
            return prefix
        
        prefix = getPrefix(part)
        result, lookup = [], []
        i = -1
        for c in s:
            while i != -1 and part[i+1] != c:
                i = prefix[i]
            if part[i+1] == c:
                i += 1
            result.append(c)
            lookup.append(i)
            if i == len(part)-1:
                result[len(result)-len(part):] = []
                lookup[len(lookup)-len(part):] = []
                i = lookup[-1] if lookup else -1
        return "".join(result)
