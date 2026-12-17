# LeetCode 1079 · 活字印刷 / Letter Tile Possibilities · Medium
# 配套笔记  ../LT_1079_回溯_活字印刷.md
# 手算样例 1（参数列表 → 参考结果）  ["AAB"] → 8
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1134
# https://leetcode.cn/problems/letter-tile-possibilities/
# 计数 + 回溯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1079.Letter%20Tile%20Possibilities/README.md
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

# 解法 1 · 计数 + 回溯
# 以 dfs(cnt: Counter) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 不同序列由字母的可重排列组成， $n≤ 7$，全排列规模可接受，但相同字母会重复计数。应按剩余次数搜索而非按位置。 $dfs(cnt)$ 枚举当前还剩正数的字母，选用一次后递归，每次选用都对应一个非空序列。 回溯加减计数，入口对整袋字母的频次调用一次。
# 时间复杂度 O(nn!)，空间复杂度 O(n)。其中 n 为字母种类数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1079.Letter%20Tile%20Possibilities/README.md
class SolutionV1:
    def numTilePossibilities(self, tiles: str) -> int:
        def dfs(cnt: Counter) -> int:
            ans = 0
            for i, x in cnt.items():
                if x > 0:
                    ans += 1
                    cnt[i] -= 1
                    ans += dfs(cnt)
                    cnt[i] += 1
            return ans

        # 样例 1 中的一步  tiles="AAB" → cnt={"A":2,"B":1}。
        cnt = Counter(tiles)
        return dfs(cnt)

Solution = SolutionV1



# 解法 2 · 哈希计数
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/letter-tile-possibilities.cpp
# Time:  O(n^2)
# Space: O(n)

import collections


class SolutionV2(object):
    def numTilePossibilities(self, tiles):
        """
        :type tiles: str
        :rtype: int
        """
        fact = [0.0]*(len(tiles)+1)
        fact[0] = 1.0
        for i in range(1, len(tiles)+1):
            fact[i] = fact[i-1]*i
        count = collections.Counter(tiles)

        # 1. we can represent each alphabet 1..26 as generating functions:
        #    G1(x) = 1 + x^1/1! + x^2/2! + x^3/3! + ... + x^count1/count1!
        #    G2(x) = 1 + x^1/1! + x^2/2! + x^3/3! + ... + x^count2/count2!
        #    ...
        #    G26(x) = 1 + x^1/1! + x^2/2! + x^3/3! + ... + x^count26/count26!
        #
        # 2. let G1(x)*G2(x)*...*G26(x) = c0 + c1*x1 + ... + ck*x^k, k is the max number s.t. ck != 0
        #    => ci (1 <= i <= k) is the number we need to divide when permuting i letters
        #    => the answer will be : c1*1! + c2*2! + ... + ck*k!
        
        coeff = [0.0]*(len(tiles)+1)
        coeff[0] = 1.0
        for i in count.values():
            new_coeff = [0.0]*(len(tiles)+1)
            for j in range(len(coeff)):
                for k in range(i+1):
                    if k+j >= len(new_coeff):
                        break
                    new_coeff[j+k] += coeff[j]*1.0/fact[k]
            coeff = new_coeff

        result = 0
        for i in range(1, len(coeff)):
            result += int(round(coeff[i]*fact[i]))
        return result


