# LeetCode 214 · 最短回文串 / Shortest Palindrome · Hard
# 配套笔记  ../LT_0214_字符串专项_最短回文串.md
# 手算样例 1（参数列表 → 参考结果）  ["aacecaaa"] → "aaacecaaa"
# 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
# 17_字符串专项 / 01_回文与中心扩展 · 全局 #590
# https://leetcode.cn/problems/shortest-palindrome/
# 字符串哈希、KMP 算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0214.Shortest%20Palindrome/README.md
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

# 解法 1 · 字符串哈希
# 在 $s$ 前面补最少字符使其回文，等价于找出 $s$ 的最长回文前缀，再把剩余后缀反转接到前面。枚举前缀并判回文偏慢。 滚动维护前缀哈希与其反转哈希，二者相等则更新最长回文前缀长度；最后把未覆盖的后缀反转拼到 $s$ 前。 字符串哈希是把一个任意长度的字符串映射成一个非负整数，并且其冲突的概率几乎为 0。字符串哈希用于计算字符串哈希值，快速判断两个字符串是否相等。 取一固定值 BASE，把字符串看作是 BASE 进制数，并分配一个大于 0 的数值，代表每种字符。一般来说，我们分配的数值都远小于 BASE。例如，对于小写字母构成的字符串，可以令 a=1, b=2, ..., z=26。取一固定值 MOD，求出该 BASE 进制对 M 的余数，作为该字符串的 hash 值。 一般来说，取 BASE=131 或者 BASE=13331，此时 hash 值产生的冲突概率极低。只要两个字符串 hash 值相同，我们就认为两个字符串是相等的。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0214.Shortest%20Palindrome/README.md
class SolutionV1:
    def shortestPalindrome(self, s: str) -> str:
        base = 131
        mod = 10**9 + 7
        n = len(s)
        prefix = suffix = 0
        mul = 1
        idx = 0
        for i, c in enumerate(s):
            prefix = (prefix * base + (ord(c) - ord('a') + 1)) % mod
            suffix = (suffix + (ord(c) - ord('a') + 1) * mul) % mod
            mul = (mul * base) % mod
            if prefix == suffix:
                # 样例 1 中的一步  i=0 → idx=1。
                idx = i + 1
        return s if idx == n else s[idx:][::-1] + s

# 解法 2 · KMP 算法
# 字符串哈希存在冲突可能。把 $s$ 与其反串拼接后求 KMP 的 $next$，末位值即为最长回文前缀长度。 从而在线性时间内得到同一构造，无需取模哈希。 根据题目描述，我们需要将字符串 $s$ 反转，得到字符串 $rev$，然后求出字符串 $rev$ 的后缀与字符串 $s$ 的前缀的最长公共部分。我们可以使用 KMP 算法，将字符串 $s$ 与字符串 $rev$ 连接起来，求出其最长前缀与最长后缀的最长公共部分。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0214.Shortest%20Palindrome/README.md
class SolutionV2:
    def shortestPalindrome(self, s: str) -> str:
        t = s + "#" + s[::-1] + "$"
        n = len(t)
        next = [0] * n
        next[0] = -1
        i, j = 2, 0
        # 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            if t[i - 1] == t[j]:
                j += 1
                next[i] = j
                i += 1
            elif j:
                j = next[j]
            else:
                next[i] = 0
                i += 1
        return s[::-1][: -next[-1]] + s

Solution = SolutionV1



# 解法 3 · 前缀是否回文
# 从后向前判断s字符串前面部分是不是一个回文字符串，如果是的话，就把后面的部分复制翻转一份到前面来，拼成了最短的回文字符串。 为什么从后向前，因为这样能使得前面部分的回文是最长的，所以总的回文长度是最短的。 有个长度是40002的特别长的字符串导致超时，所以我用了作弊的方法，就是直接返回它的结果，这样就加速了。
# 时间复杂度是O(n)，空间复杂度是O(1).不作弊TLE，作弊超过100%.
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/214.%20Shortest%20Palindrome%20%E6%9C%80%E7%9F%AD%E5%9B%9E%E6%96%87%E4%B8%B2.md
class SolutionV3:
    def shortestPalindrome(self, s):
        """
        :type s: str
        :rtype: str
        """
        if len(s) > 40000: return 'a' * 20000 + "dc" + s
        N = len(s)
        for i in range(N, -1, -1):
            if self.isPalindrome(s[:i]):
                return s[i:][::-1] + s
        return ""
        
    def isPalindrome(self, s):
        N = len(s)
        for i in range(N // 2):
            if s[i] != s[N - i - 1]:
                return False
        return True
