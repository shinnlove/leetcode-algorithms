# LeetCode 2075 · 解码斜向换位密码 / Decode the Slanted Ciphertext · Medium
# 配套笔记  ../LT_2075_字符串专项_解码斜向换位密码.md
# 手算样例 1（参数列表 → 参考结果）  ["ch   ie   pr",3] → "cipher"
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #1444
# https://leetcode.cn/problems/decode-the-slanted-ciphertext/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2075.Decode%20the%20Slanted%20Ciphertext/README.md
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

# 解法 1 · 模拟
# 密文按行填入矩阵后再沿对角线读出。已知行数则可还原列数，按对角线模拟即可。 $n ≤ 10^6$，每个字符访问一次。 从每一列顶出发向右下走，追加字符，最后去掉题面保证的尾随空格。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 encodedText 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2075.Decode%20the%20Slanted%20Ciphertext/README.md
class SolutionV1:
    def decodeCiphertext(self, encodedText: str, rows: int) -> str:
        ans = []
        # 样例 1 中的一步  encodedText="ch   ie   pr", rows=3 → cols=4。
        cols = len(encodedText) // rows
        for j in range(cols):
            x, y = 0, j
            while x < rows and y < cols:
                ans.append(encodedText[x * cols + y])
                x, y = x + 1, y + 1
        return ''.join(ans).rstrip()

Solution = SolutionV1
