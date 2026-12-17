# LeetCode 1888 · 使二进制字符串字符交替的最少反转次数 / Minimum Number of Flips to Make the Binary String Alternating · Medium
# 配套笔记  ../LT_1888_滑动窗口_使二进制字符串字符交替的最少反转次数.md
# 手算样例 1（参数列表 → 参考结果）  ["111000"] → 2
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #789
# https://leetcode.cn/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/
# 滑动窗口、动态规划、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1888.Minimum%20Number%20of%20Flips%20to%20Make%20the%20Binary%20String%20Alternating/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-flips-to-make-the-binary-string-alternating.md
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

# 解法 1 · 滑动窗口
# 可把串看成环（类型 1 把首字符移到末尾），再翻转若干位变成交替串。枚举所有旋转再逐位比较为 $O(n^2)$， $n≤ 10^5$ 不可行。 目标只有 $0101\ldots$ 与 $1010\ldots$ 两种，且二者代价互补。把 $s+s$ 上长为 $n$ 的窗口看作一次旋转，滑动时增减两端与目标的差异，取 $min(cnt,n-cnt)$ 的最小值。 我们注意到，操作 $1$ 的作用实际上是让字符串成为一个环，而操作 $2$ 是使得环中的一段长度为 $n$ 的子串变成交替二进制串。 因此，我们只需要枚举每个长度为 $n$ 的子串，计算将其变成交替二进制串的代价，取最小值即可。 我们可以预先计算出字符串 $s$ 与两种交替二进制串的差异数量，记为 $cnt$，则将 $s$ 变成第一种交替二进制串的代价为 $cnt$，将 $s$ 变成第二种交替二进制串的代价为 $n - cnt$。我们初始化 $ans = min(cnt, n - cnt)$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1888.Minimum%20Number%20of%20Flips%20to%20Make%20the%20Binary%20String%20Alternating/README.md
class SolutionV1:
    def minFlips(self, s: str) -> int:
        n = len(s)
        target = "01"
        cnt = sum(c != target[i & 1] for i, c in enumerate(s))
        # 1. 样例 1 中的一步  cnt=4, n=6 → ans=2。
        ans = min(cnt, n - cnt)
        for i in range(n):
            cnt -= s[i] != target[i & 1]
            cnt += s[i] != target[(i + n) & 1]
            # 2. ans 是滚动维护的历史最小值。新候选 cnt, n - cnt 不能改进时保留原值。
            ans = min(ans, cnt, n - cnt)
        return ans

# 解法 2 · 动态规划
# First, count mismatches for the original string against pattern `"1010..."`. The mismatch count for `"0101..."` is simply `n - start_1` since every position either matches one pattern or the other. For odd-length strings, rotating changes parity. After one rotation, positions that needed a `'0'` now need a `'1'` and vice versa. We can compute the new mismatch counts by swapping and adjusting based on the character that move…
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-flips-to-make-the-binary-string-alternating.md
class SolutionV2:
    def minFlips(self, s: str) -> int:
        start_1 = 0
        for i in range(len(s)):
            if i & 1:
                start_1 += s[i] == "1"
            else:
                start_1 += s[i] == "0"

        start_0 = len(s) - start_1
        ans = min(start_0, start_1)
        if len(s) % 2 == 0:
            return ans

        dp0, dp1 = start_0, start_1
        for c in s:
            dp0, dp1 = dp1, dp0
            if c == "1":
                dp0 += 1
                dp1 -= 1
            else:
                dp0 -= 1
                dp1 += 1
            ans = min(dp0, dp1, ans)
        return ans

# 解法 3 · 枚举所有候选
# An alternating string is either `"010101..."` or `"101010..."`. The type-1 operation (moving first character to end) lets us try all possible rotations of the string. For each rotation, we count how many flips are needed to match either target pattern. We generate both alternating patterns of length `n`, then for each of the `n` possible rotations, compute the difference count against both patterns and track the minimum.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-flips-to-make-the-binary-string-alternating.md
class SolutionV3:
    def minFlips(self, s: str) -> int:
        res = n = len(s)
        alt1, alt2 = [], []
        for i in range(n):
            alt1.append("0" if i % 2 == 0 else "1")
            alt2.append("1" if i % 2 == 0 else "0")

        def diff(A, B):
            cnt = 0
            for i in range(n):
                cnt += 1 if (A[i] != B[i]) else 0
            return cnt

        for i in range(n):
            newS = s[i:] + s[:i]
            res = min(res, min(diff(alt1, newS), diff(alt2, newS)))
        return res

Solution = SolutionV1
