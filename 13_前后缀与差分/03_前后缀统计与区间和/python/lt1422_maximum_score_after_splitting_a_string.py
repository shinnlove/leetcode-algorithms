# LeetCode 1422 · 分割字符串的最大得分 / Maximum Score After Splitting a String · Easy
# 配套笔记  ../LT_1422_前后缀与差分_分割字符串的最大得分.md
# 手算样例 1（参数列表 → 参考结果）  ["011101"] → 5
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #673
# https://leetcode.cn/problems/maximum-score-after-splitting-a-string/
# 计数、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1422.Maximum%20Score%20After%20Splitting%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-after-splitting-a-string.md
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
# $n≤ 500$，对每个切点分别数左右 $0$、 $1$ 可行，但会重复扫描。分数是左段 $0$ 的个数加右段 $1$ 的个数。 先统计全串的 $1$ 作为右段初值，再从左到右移动切点：遇 $0$ 则左计数加一，遇 $1$ 则右计数减一，维护 $l+r$ 的最大值。最后一位不能切开。 我们用两个变量 $l$ 和 $r$ 分别记录左子字符串中 $0$ 的数量和右子字符串中 $1$ 的数量。初始时 $l = 0$，而 $r$ 则等于字符串 $s$ 中 $1$ 的数量。 遍历字符串 $s$ 的前 $n - 1$ 个字符，对于每一个位置 $i$，如果 $s[i] = 0$，则 $l$ 自增 $1$，否则 $r$ 自减 $1$。然后我们更新答案为 $l + r$ 的最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1422.Maximum%20Score%20After%20Splitting%20a%20String/README.md
class SolutionV1:
    def maxScore(self, s: str) -> int:
        l, r = 0, s.count("1")
        ans = 0
        for x in s[:-1]:
            # 1. 样例 1 中的一步  l=0, x="0" → l=1。
            l += int(x) ^ 1
            r -= int(x)
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, l + r)
        return ans

# 解法 2 · 枚举所有候选
# The score at any split point is the sum of zeros in the left substring plus the sum of ones in the right substring. The simplest approach is to try every valid split position and count directly. For each split, we scan the left portion to count zeros and the right portion to count ones, then track the maximum score found.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-after-splitting-a-string.md
class SolutionV2:
    def maxScore(self, s: str) -> int:
        n, res = len(s), 0
        for i in range(1, n):
            left_zero = 0
            for j in range(i):
                if s[j] == '0':
                    left_zero += 1
            right_one = 0
            for j in range(i, n):
                if s[j] == '1':
                    right_one += 1
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, left_zero + right_one)
        return res

Solution = SolutionV1
