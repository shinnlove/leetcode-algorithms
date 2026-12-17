# LeetCode 3199 · 用偶数异或设置位计数三元组 I / Count Triplets with Even XOR Set Bits I · Easy
# 配套笔记  ../LT_3199_位运算_用偶数异或设置位计数三元组_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1],[2],[3]] → 1
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1970
# https://leetcode.cn/problems/count-triplets-with-even-xor-set-bits-i/
# 位运算、哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3199.Count%20Triplets%20with%20Even%20XOR%20Set%20Bits%20I/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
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

# 解法 1 · 位运算
# 统计 $a_i\oplus b_j\oplus c_k$ 的置位数为偶数的三元组。三重循环在长度同为 $n$ 时是 $O(n^3)$。 异或的置位数奇偶等于三个数各自置位数奇偶之和的奇偶，只需 $0/1$ 两个桶。 分别统计三个数组的 $bit\_count\bmod 2$，再枚举 $i,j,k\in\{0,1\}$，当 $i+j+k$ 为偶数时累加桶的乘积。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 a、 b、 c 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3199.Count%20Triplets%20with%20Even%20XOR%20Set%20Bits%20I/README.md
class SolutionV1:
    def tripletCount(self, a: list[int], b: list[int], c: list[int]) -> int:
        cnt1 = Counter(x.bit_count() & 1 for x in a)
        cnt2 = Counter(x.bit_count() & 1 for x in b)
        cnt3 = Counter(x.bit_count() & 1 for x in c)
        ans = 0
        for i in range(2):
            for j in range(2):
                for k in range(2):
                    if (i + j + k) & 1 ^ 1:
                        # 样例 1 中的一步  ans=0, cnt1={1:1}, i=0 → ans=0。
                        ans += cnt1[i] * cnt2[j] * cnt3[k]
        return ans

# 解法 2 · 哈希表
# 时间: O(n + d ^ 3 log m) 空间: O(d)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
class SolutionV2:
    def tripletCount(self, a: List[int], b: List[int], c: List[int]) -> int:
        countA, countB, countC = Counter(a), Counter(b), Counter(c)
        res = 0
        for x, p in countA.items():
            for y, q in countB.items():
                for z, r in countC.items():
                    if bin(x ^ y ^ z).count("1") % 2 == 0:
                        res += p * q * r
        return res

# 解法 3 · 枚举所有候选
# 时间: O(n ^ 3 log m) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
class SolutionV3:
    def tripletCount(self, a: List[int], b: List[int], c: List[int]) -> int:
        res = 0
        for x in a:
            for y in b:
                for z in c:
                    if bin(x ^ y ^ z).count("1") % 2 == 0:
                        # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += 1
        return res

Solution = SolutionV1
