# LeetCode 1400 · 构造 K 个回文字符串 / Construct K Palindrome Strings · Medium
# 配套笔记  ../LT_1400_贪心_构造_K_个回文字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["annabelle",2] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1417
# https://leetcode.cn/problems/construct-k-palindrome-strings/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1400.Construct%20K%20Palindrome%20Strings/README.md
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
# 若枚举将 $s$ 划分成 $k$ 段并逐段验证回文，划分方案数随 $n$ 指数增长。 $n,k≤ 10^5$，因此只能依据回文的计数性质直接判定可否构造。 每个回文串至多有一个出现奇数次的字符作为中心，其余字符必须成对出现。 $k$ 个回文串至多消耗 $k$ 个奇数字符；同时每个回文至少占用一个字符，故 $|s|<k$ 时必然不可行。 为此先比较长度与 $k$，再用哈希表统计各字符频次，判断奇数频次的个数是否不超过 $k$。偶对可任意拆分到各串中，不必真正构造。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是字符串 s 的长度；而 C 是字符集大小，这里 C=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1400.Construct%20K%20Palindrome%20Strings/README.md
class SolutionV1:
    def canConstruct(self, s: str, k: int) -> bool:
        if len(s) < k:
            return False
        # 样例 1 中的一步  s="annabelle" → cnt={"a":2,"n":2,"b":1,"e":2,"l":2}。
        cnt = Counter(s)
        return sum(v & 1 for v in cnt.values()) <= k

Solution = SolutionV1
