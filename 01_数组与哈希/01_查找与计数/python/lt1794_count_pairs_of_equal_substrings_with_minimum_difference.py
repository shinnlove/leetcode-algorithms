# LeetCode 1794 · 统计距离最小的子串对个数 / Count Pairs of Equal Substrings With Minimum Difference · Medium
# 配套笔记  ../LT_1794_数组与哈希_统计距离最小的子串对个数.md
# 手算样例 1（参数列表 → 参考结果）  ["abcd","bccda"] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1800
# https://leetcode.cn/problems/count-pairs-of-equal-substrings-with-minimum-difference/
# 贪心 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1794.Count%20Pairs%20of%20Equal%20Substrings%20With%20Minimum%20Difference/README.md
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

# 解法 1 · 贪心 + 哈希表
# 四元组要求两段子串相等且 $j-a$ 最小。子串相等可收缩到单字符：取 $firstString$ 尽量靠左的字符与 $secondString$ 尽量靠右的相同字符。 哈希表记下 $secondString$ 每个字符最后出现的位置。扫 $firstString$ 的每个 $i$，用 $i-last[c]$ 更新全局最小差及其出现次数。
# 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别是 firstString 和 secondString 的长度，而 C 是字符集的大小。本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1794.Count%20Pairs%20of%20Equal%20Substrings%20With%20Minimum%20Difference/README.md
class SolutionV1:
    def countQuadruples(self, firstString: str, secondString: str) -> int:
        # 1. 样例 1 中的一步  secondString="bccda" → last={"b":0,"c":2,"d":3,"a":4}。
        last = {c: i for i, c in enumerate(secondString)}
        ans, mi = 0, inf
        for i, c in enumerate(firstString):
            if c in last:
                t = i - last[c]
                if mi > t:
                    mi = t
                    ans = 1
                elif mi == t:
                    # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
        return ans

Solution = SolutionV1
