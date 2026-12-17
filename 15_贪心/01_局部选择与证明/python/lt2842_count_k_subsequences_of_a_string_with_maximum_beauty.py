# LeetCode 2842 · 统计一个字符串的 k 子序列美丽值最大的数目 / Count K-Subsequences of a String With Maximum Beauty · Hard
# 配套笔记  ../LT_2842_贪心_统计一个字符串的_k_子序列美丽值最大的数目.md
# 手算样例 1（参数列表 → 参考结果）  ["bcca",2] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1921
# https://leetcode.cn/problems/count-k-subsequences-of-a-string-with-maximum-beauty/
# 贪心 + 组合数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2842.Count%20K-Subsequences%20of%20a%20String%20With%20Maximum%20Beauty/README.md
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

# 解法 1 · 贪心 + 组合数学
# 美丽值是子序列中各字符频次之和，且字符须互异。应优先选用频次最高的若干字符。将频次降序排列，严格大于第 $k$ 大频次的字符必须全选；并列在阈值上的字符用组合数从中选满剩余名额，再乘以该频次的幂。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集。本题中字符集为小写字母，因此 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2842.Count%20K-Subsequences%20of%20a%20String%20With%20Maximum%20Beauty/README.md
class SolutionV1:
    def countKSubsequencesWithMaxBeauty(self, s: str, k: int) -> int:
        # 样例 1 中的一步  s="bcca" → f={"b":1,"c":2,"a":1}。
        f = Counter(s)
        if len(f) < k:
            return 0
        mod = 10**9 + 7
        vs = sorted(f.values(), reverse=True)
        val = vs[k - 1]
        x = vs.count(val)
        ans = 1
        for v in vs:
            if v == val:
                break
            k -= 1
            ans = ans * v % mod
        ans = ans * comb(x, k) * pow(val, k, mod) % mod
        return ans


Solution = SolutionV1
