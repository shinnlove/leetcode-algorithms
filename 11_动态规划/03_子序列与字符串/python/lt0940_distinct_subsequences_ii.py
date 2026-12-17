# LeetCode 940 · 不同的子序列 II / Distinct Subsequences II · Hard
# 配套笔记  ../LT_0940_动态规划_不同的子序列_II.md
# 动态规划：不同非空子序列的个数， n\le 2000，不能枚举子集。以末字符分类： f[c] 表示当前以 c 结尾的不同子序列数。
# 手算样例 1（参数列表 → 参考结果）  ["abc"] → 7
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #550
# https://leetcode.cn/problems/distinct-subsequences-ii/
# 动态规划、动态规划优化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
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

# 解法 1 · 动态规划
# 不同非空子序列的个数， $n≤ 2000$，不能枚举子集。以末字符分类： $f[c]$ 表示当前以 $c$ 结尾的不同子序列数。读入 $c$ 时，它可以接在此前任意子序列之后，也可以单独成串，故 $f[c]≤ftarrow \sum f+1$，重复字符会覆盖旧的以 $c$ 结尾的集合。 我们定义 $f[i]$ 表示以第 $i$ 个小写字母结尾的不同子序列的个数。初始时 $f$ 中所有元素均为 $0$。 遍历字符串 $s$，对于当前字符 $c$，我们将 $f[c]$ 更新为 $\sum_{i=0}^{25} f[i] + 1$。其中 $\sum_{i=0}^{25} f[i]$ 表示此前已经得到的所有不同子序列的个数，而 $+1$ 表示字符 $c$ 本身也可以作为一个子序列。 最后，答案为 $\sum_{i=0}^{25} f[i]$，对 $10^9 + 7$ 取余。
# 时间复杂度 O(n × C)，空间复杂度 O(C)。其中 n 是字符串 s 的长度，而 C 是字符集的大小，本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
class SolutionV1:
    def distinctSubseqII(self, s: str) -> int:
        mod = 10**9 + 7
        f = [0] * 26
        for c in s:
            f[ord(c) - ord("a")] = (sum(f) + 1) % mod
        return sum(f) % mod

# 解法 2 · 动态规划优化
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一每次更新要扫 $26$ 个格子。维护总和 $ans$，新增量为 $ans-f[i]+1$，即可 $O(1)$ 更新 $f[i]$ 与 $ans$。 在方法一的基础上，我们可以维护一个变量 $ans$ 表示当前 $f$ 数组中所有元素的和。每次更新 $f[i]$ 时，新增的不同子序列个数为 $ans - f[i] + 1$，据此同时更新 $ans$ 与 $f[i]$ 即可。 相似题目： - 1987. 不同的好子序列数目
# 时间复杂度 O(n)，空间复杂度 O(C)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
class SolutionV2:
    def distinctSubseqII(self, s: str) -> int:
        mod = 10**9 + 7
        f = [0] * 26
        ans = 0
        for c in s:
            i = ord(c) - ord("a")
            add = (ans + 1 - f[i]) % mod
            ans = (ans + add) % mod
            f[i] = (f[i] + add) % mod
        return ans

Solution = SolutionV1
