# LeetCode 1781 · 所有子字符串美丽值之和 / Sum of Beauty of All Substrings · Medium
# 配套笔记  ../LT_1781_字符串专项_所有子字符串美丽值之和.md
# 手算样例 1（参数列表 → 参考结果）  ["aabcb"] → 5
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #651
# https://leetcode.cn/problems/sum-of-beauty-of-all-substrings/
# 枚举 + 计数、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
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

# 解法 1 · 枚举 + 计数
# 子串美丽值是最高频减去最低频。 $n≤ 500$，枚举全部 $O(n^2)$ 个子串可行。 固定左端，向右加入字符并维护计数表，每次用 $max-min$ 累加。
# 时间复杂度 O(n^2C)，空间复杂度 O(C)。其中 n 为字符串的长度，而 C 为字符集的大小。本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
class SolutionV1:
    def beautySum(self, s: str) -> int:
        ans, n = 0, len(s)
        for i in range(n):
            cnt = Counter()
            for j in range(i, n):
                # cnt 以 s[j] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[s[j]] += 1
                ans += max(cnt.values()) - min(cnt.values())
        return ans

# 解法 2 · 哈希计数
# 方法一每次扫描计数表取最大最小。再维护频次的频次，以及当前 $mi,mx$，加入字符后 $O(1)$ 调整两端，省去内层对 $26$ 的扫描。
# 枚举 O(n²) 个子串，维护并查看 A 种字符的频数。时间 O(An²)，辅助 O(A)，题面 A=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1781.Sum%20of%20Beauty%20of%20All%20Substrings/README.md
class SolutionV2:
    def beautySum(self, s: str) -> int:
        ans, n = 0, len(s)
        for i in range(n):
            cnt = Counter()
            freq = Counter()
            mi = mx = 1
            for j in range(i, n):
                # 1. freq 以 cnt[s[j]] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                freq[cnt[s[j]]] -= 1
                cnt[s[j]] += 1
                # 2. freq 以 cnt[s[j]] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                freq[cnt[s[j]]] += 1

                if cnt[s[j]] == 1:
                    mi = 1
                if freq[mi] == 0:
                    mi += 1
                if cnt[s[j]] > mx:
                    mx = cnt[s[j]]

                ans += mx - mi
        return ans

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-beauty-of-all-substrings.cpp
# Time:  O(n^2)
# Space: O(1)

class SolutionV3(object):
    def beautySum(self, s):
        """
        :type s: str
        :rtype: int
        """
        result = 0 
        for i in range(len(s)):
            lookup = [0]*26
            for j in range(i, len(s)):
                # lookup 以 ord(s[j])-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                lookup[ord(s[j])-ord('a')] += 1
                result += max(lookup) - min(x for x in lookup if x)
        return result
