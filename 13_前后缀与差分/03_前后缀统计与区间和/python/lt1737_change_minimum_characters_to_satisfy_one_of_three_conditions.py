# LeetCode 1737 · 满足三条件之一需改变的最少字符数 / Change Minimum Characters to Satisfy One of Three Conditions · Medium
# 配套笔记  ../LT_1737_前后缀与差分_满足三条件之一需改变的最少字符数.md
# 手算样例 1（参数列表 → 参考结果）  ["aba","caa"] → 2
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1797
# https://leetcode.cn/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/
# 计数 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1737.Change%20Minimum%20Characters%20to%20Satisfy%20One%20of%20Three%20Conditions/README.md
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

# 解法 1 · 计数 + 枚举
# 三种目标：整段 $a$ 严格小于整段 $b$、相反、或两串都变成同一字母。字母只有 $26$ 个，可枚举分界或目标字母。 先计数。第三种对每个字母 $c$ 统计两串中非 $c$ 的个数。前两种枚举分界 $c$，把一侧全部改到 $c$ 之前、另一侧改到 $c$ 及之后。 三种最小值即为答案。
# 时间复杂度 O(m + n + C^2)。其中 m 和 n 分别为字符串 a 和 b 的长度，而 C 为字符集大小。本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1737.Change%20Minimum%20Characters%20to%20Satisfy%20One%20of%20Three%20Conditions/README.md
class SolutionV1:
    def minCharacters(self, a: str, b: str) -> int:
        def f(cnt1, cnt2):
            for i in range(1, 26):
                t = sum(cnt1[i:]) + sum(cnt2[:i])
                nonlocal ans
                # 1. ans 是滚动维护的历史最小值。新候选 t 不能改进时保留原值。
                ans = min(ans, t)

        m, n = len(a), len(b)
        cnt1 = [0] * 26
        cnt2 = [0] * 26
        for c in a:
            # 2. cnt1 以 ord(c) - ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt1[ord(c) - ord('a')] += 1
        for c in b:
            # 3. cnt2 以 ord(c) - ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt2[ord(c) - ord('a')] += 1
        ans = m + n
        for c1, c2 in zip(cnt1, cnt2):
            # 4. 样例 1 中的一步  ans=6, m=3, n=3 → ans=2。
            ans = min(ans, m + n - c1 - c2)
        f(cnt1, cnt2)
        f(cnt2, cnt1)
        return ans

Solution = SolutionV1



# 解法 2 · 哈希计数
# 时间 O(m + n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/change-minimum-characters-to-satisfy-one-of-three-conditions.cpp
# Time:  O(m + n)
# Space: O(1)

import collections


class SolutionV2(object):
    def minCharacters(self, a, b):
        """
        :type a: str
        :type b: str
        :rtype: int
        """
        count1 = collections.Counter(ord(c)-ord('a') for c in a)
        count2 = collections.Counter(ord(c)-ord('a') for c in b)
        result = len(a) + len(b) - max((count1+count2).values())  # condition 3
        for i in range(26-1):
            # 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if i > 0:
                count1[i] += count1[i-1]
                count2[i] += count2[i-1]
            result = min(result, len(a) - count1[i] + count2[i])  # condition 1
            result = min(result, len(b) - count2[i] + count1[i])  # condition 2
        return result
