# LeetCode 3228 · 将 1 移动到末尾的最大操作次数 / Maximum Number of Operations to Move Ones to the End · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #901
# https://leetcode.cn/problems/maximum-number-of-operations-to-move-ones-to-the-end/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3228.Maximum%20Number%20of%20Operations%20to%20Move%20Ones%20to%20the%20End/README.md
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
# 每次把某个 $10$ 变成 $01$，即把一个 $1$ 右移一格。 $n≤ 10^5$，模拟每一步移位次数可能达平方。一次操作对应「某个 $1$ 越过其后的一个 $0$」，且同一段 $1$ 可以反复越过后续每个 $0$ 段。 从左统计已出现的 $1$ 的个数 $cnt$，每当遇到由 $1$ 转入 $0$ 的边界，这 $cnt$ 个 $1$ 都可以再向右移动一次，答案加上 $cnt$。一遍线性。 我们用一个变量 $ans$ 记录答案，用一个变量 $cnt$ 记录当前的 $1$ 的个数。 然后我们遍历字符串 $s$，如果当前字符是 $1$，则 $cnt$ 加一，否则如果存在前一个字符，且前一个字符是 $1$，那么前面的 $cnt$ 个 $1$ 可以往后移动，答案加上 $cnt$。 最后返回答案即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3228.Maximum%20Number%20of%20Operations%20to%20Move%20Ones%20to%20the%20End/README.md
class SolutionV1:
    def maxOperations(self, s: str) -> int:
        ans = cnt = 0
        for i, c in enumerate(s):
            if c == "1":
                cnt += 1
            elif i and s[i - 1] == "1":
                ans += cnt
        return ans

Solution = SolutionV1
