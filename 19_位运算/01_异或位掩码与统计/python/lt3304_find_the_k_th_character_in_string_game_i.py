# LeetCode 3304 · 找出第 K 个字符 I / Find the K-th Character in String Game I · Easy
# 19_位运算 / 01_异或位掩码与统计 · 全局 #674
# https://leetcode.cn/problems/find-the-k-th-character-in-string-game-i/
# 模拟、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3304.Find%20the%20K-th%20Character%20in%20String%20Game%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3304.%20Find%20the%20K-th%20Character%20in%20String%20Game%20I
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
# 每次操作把当前串每位字母后移一位再拼到末尾，长度翻倍。 $k ≤ 500$，直接模拟直到长度不小于 $k$ 即可。 不必真正维护字符串对象：用 $0..25$ 表示相对 $a$ 的偏移，复制时统一加一并对 $26$ 取模。 长度足够后取下标 $k-1$ 对应的字母。 我们可以使用一个数组 $word$ 来存储每次操作后的字符串，当 $word$ 的长度小于 $k$ 时，我们不断地对 $word$ 进行操作。 最后返回 $word[k - 1]$ 即可。
# 时间复杂度 O(k)，空间复杂度 O(k)。其中 k 为输入参数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3304.Find%20the%20K-th%20Character%20in%20String%20Game%20I/README.md
class SolutionV1:
    def kthCharacter(self, k: int) -> str:
        word = [0]
        while len(word) < k:
            word.extend([(x + 1) % 26 for x in word])
        return chr(ord("a") + word[k - 1])

# 解法 2 · 位运算
# 完整实现位于本题的 Python 文件。返回处 `return string.ascii_lowercase[(k - 1).bit_count()]` 给出了这一版最终取值的位置。
# 时间 O(log k)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3304.%20Find%20the%20K-th%20Character%20in%20String%20Game%20I
class SolutionV2:
  def kthCharacter(self, k: int) -> str:
    return string.ascii_lowercase[(k - 1).bit_count()]

Solution = SolutionV1



# 解法 3 · 状态压缩
# 代码使用位集合、递归调用。 完整实现位于本题的 Python 文件。返回处 `return chr(ord('a')+popcount(k-1)%26)` 给出了这一版最终取值的位置。
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-k-th-character-in-string-game-i.cpp
# Time:  O(1)
# Space: O(1)

# bitmasks
class SolutionV3(object):
    def kthCharacter(self, k):
        """
        :type k: int
        :rtype: str
        """
        def popcount(x):
            return bin(x)[2:].count('1')

        return chr(ord('a')+popcount(k-1)%26)
