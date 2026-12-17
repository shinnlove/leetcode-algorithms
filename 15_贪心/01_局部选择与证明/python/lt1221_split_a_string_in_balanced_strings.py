# LeetCode 1221 · 分割平衡字符串 / Split a String in Balanced Strings · Easy
# 配套笔记  ../LT_1221_贪心_分割平衡字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["RLRRLLRLRL"] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #950
# https://leetcode.cn/problems/split-a-string-in-balanced-strings/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1221.Split%20a%20String%20in%20Balanced%20Strings/README.md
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

# 解法 1 · 贪心
# 题目保证整串平衡，并求最多切成多少个平衡子串。尽可能早地切开不会妨碍后面再切：每多切一刀答案加一，且剩余后缀仍是平衡串。 用计数器记录 $L$ 与 $R$ 的差额，归零即得到一段平衡前缀，计入答案并继续。贪心切分与计数器同步，一遍线性完成。 我们用变量 $l$ 维护当前字符串的平衡度，即 $l$ 的值为当前字符串中 $L$ 的数量减去 $R$ 的数量。当 $l$ 的值为 0 时，我们就找到了一个平衡字符串。 遍历字符串 $s$，当遍历到第 $i$ 个字符时，如果 $s[i] = L$，则 $l$ 的值加 1，否则 $l$ 的值减 1。当 $l$ 的值为 0 时，我们将答案加 1。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1221.Split%20a%20String%20in%20Balanced%20Strings/README.md
class SolutionV1:
    def balancedStringSplit(self, s: str) -> int:
        ans = l = 0
        for c in s:
            if c == 'L':
                l += 1
            else:
                # 1. 样例 1 中的一步  l=0 → l=-1。
                l -= 1
            if l == 0:
                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

Solution = SolutionV1
