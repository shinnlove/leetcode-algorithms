# LeetCode 1304 · 和为零的 N 个不同整数 / Find N Unique Integers Sum up to Zero · Easy
# 配套笔记  ../LT_1304_数学与数论_和为零的_N_个不同整数.md
# 手算样例 1（参数列表 → 参考结果）  [5] → [-7,-1,1,3,4]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #852
# https://leetcode.cn/problems/find-n-unique-integers-sum-up-to-zero/
# 构造、构造 + 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1304.Find%20N%20Unique%20Integers%20Sum%20up%20to%20Zero/README.md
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

# 解法 1 · 构造
# 需要 $n$ 个互不相同且和为 $0$ 的整数。随机选取后再调整容易破坏互异性。互为相反数的一对已经和为 $0$，因此放入 $1,-1,\ldots,k,-k$。若 $n$ 为奇数，再补一个 $0$，和与互异性同时成立。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1304.Find%20N%20Unique%20Integers%20Sum%20up%20to%20Zero/README.md
class SolutionV1:
    def sumZero(self, n: int) -> list[int]:
        ans = []
        for i in range(n >> 1):
            # 样例 1 中的一步  i=0, ans=[] → ans=[1]。
            ans.append(i + 1)
            ans.append(-(i + 1))
        if n & 1:
            ans.append(0)
        return ans

# 解法 2 · 构造 + 数学
# 成对构造需要处理奇偶。将 $1$ 到 $n-1$ 直接放入，最后一项取前 $n-1$ 项之和的相反数，和必为 $0$，且该项不等于已有任一正整数。写法更短，仍保证互异。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1304.Find%20N%20Unique%20Integers%20Sum%20up%20to%20Zero/README.md
class SolutionV2:
    def sumZero(self, n: int) -> list[int]:
        ans = list(range(1, n))
        ans.append(-sum(ans))
        return ans

Solution = SolutionV1



# 解法 3 · 前后缀
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/python/1304_Find_N_Unique_Integers_Sum_up_to_Zero.py
class SolutionV3:
    def sumZero(self, n: int) -> List[int]:
        prefix_sum = 0
        res = []
        # 1, n-1
        for i in range(1, n):
            res.append(i)
            prefix_sum = prefix_sum + i
        # sum(from 1 to n-1)
        res.append(-prefix_sum)
        return res
    
    # def sumZero(self, n: int) -> List[int]:
    #     prefix = list(range(1, n))
    #     return prefix + [-sum(prefix)]
