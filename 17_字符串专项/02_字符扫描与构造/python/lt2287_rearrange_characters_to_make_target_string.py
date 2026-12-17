# LeetCode 2287 · 重排字符形成目标字符串 / Rearrange Characters to Make Target String · Easy
# 配套笔记  ../LT_2287_字符串专项_重排字符形成目标字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["ilovecodingonleetcode","code"] → 2
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1963
# https://leetcode.cn/problems/rearrange-characters-to-make-target-string/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2287.Rearrange%20Characters%20to%20Make%20Target%20String/README.md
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
# 用 $s$ 中的字母复制 $target$ 尽量多次，字母不能重复使用。 $|s|≤ 100$，瓶颈是 $target$ 中需求最多、相对供给最少的那个字母。 分别计数后，对 $target$ 的每种字母取 $⌊ cnt_1[c]/cnt_2[c] ⌋$ 的最小值。
# 时间复杂度 O(n + m)，空间复杂度 O(／\Sigma／)。其中 n 和 m 分别是字符串 s 和 target 的长度。而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2287.Rearrange%20Characters%20to%20Make%20Target%20String/README.md
class SolutionV1:
    def rearrangeCharacters(self, s: str, target: str) -> int:
        cnt1 = Counter(s)
        # 样例 1 中的一步  target="code" → cnt2={"c":1,"o":1,"d":1,"e":1}。
        cnt2 = Counter(target)
        return min(cnt1[c] // v for c, v in cnt2.items())

Solution = SolutionV1
