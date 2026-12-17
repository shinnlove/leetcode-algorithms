# LeetCode 1461 · 检查一个字符串是否包含所有长度为 K 的二进制子串 / Check If a String Contains All Binary Codes of Size K · Medium
# 配套笔记  ../LT_1461_字符串专项_检查一个字符串是否包含所有长度为_K_的二进制子串.md
# 手算样例 1（参数列表 → 参考结果）  ["00110110",2] → true
# 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
# 17_字符串专项 / 04_模式匹配 · 全局 #779
# https://leetcode.cn/problems/check-if-a-string-contains-all-binary-codes-of-size-k/
# 哈希表、滑动窗口、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1461.Check%20If%20a%20String%20Contains%20All%20Binary%20Codes%20of%20Size%20K/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-a-string-contains-all-binary-codes-of-size-k.md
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

# 解法 1 · 哈希表
# 长度为 $k$ 的二进制串共 $2^k$ 种， $k≤ 20$。若 $s$ 的 $k$ 子串个数不足 $2^k$，直接失败；否则把所有子串放入集合，看是否凑满。 首先，对于一个长度为 $n$ 的字符串 $s$，长度为 $k$ 的子串的个数为 $n - k + 1$，如果 $n - k + 1 < 2^k$，则一定存在长度为 $k$ 的二进制串不是 $s$ 的子串，返回 `false`。 接下来，我们遍历字符串 $s$，将所有长度为 $k$ 的子串存入集合 $ss$，最后判断集合 $ss$ 的大小是否等于 $2^k$。
# 时间复杂度 O(nk)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1461.Check%20If%20a%20String%20Contains%20All%20Binary%20Codes%20of%20Size%20K/README.md
class SolutionV1:
    def hasAllCodes(self, s: str, k: int) -> bool:
        # 样例 1 中的一步  s="00110110" → n=8。
        n = len(s)
        m = 1 << k
        if n - k + 1 < m:
            return False
        ss = {s[i : i + k] for i in range(n - k + 1)}
        return len(ss) == m

# 解法 2 · 滑动窗口
# 方法一每个窗口复制 $k$ 个字符。把窗口看成整数，滑入新位、滑出最高位，插入集合的代价降为 $O(1)$。 方法一中，我们存储了所有长度为 $k$ 的不同子串，子串的处理需要 $O(k)$ 的时间，我们可以改用滑动窗口，每次添加最新字符时，删除窗口最左边的字符。此过程中用一个整型数字 $x$ 来存放子串。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1461.Check%20If%20a%20String%20Contains%20All%20Binary%20Codes%20of%20Size%20K/README.md
class SolutionV2:
    def hasAllCodes(self, s: str, k: int) -> bool:
        n = len(s)
        m = 1 << k
        if n - k + 1 < m:
            return False
        ss = set()
        x = int(s[:k], 2)
        ss.add(x)
        for i in range(k, n):
            a = int(s[i - k]) << (k - 1)
            b = int(s[i])
            x = (x - a) << 1 | b
            ss.add(x)
        return len(ss) == m

# 解法 3 · 哈希集合
# Instead of checking each possible binary code one by one, we can flip the approach: extract all substrings of length `k` from `s` and store them in a set. If the set contains exactly $2^k$ unique substrings, then all binary codes are present. This is more efficient because we process each substring only once.
# 时间: O(n * k) 空间: O(2 ^ k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-a-string-contains-all-binary-codes-of-size-k.md
class SolutionV3:
    def hasAllCodes(self, s: str, k: int) -> bool:
        if len(s) < 2 ** k:
            return False

        codeSet = set()
        for i in range(len(s) - k + 1):
            codeSet.add(s[i:i + k])

        return len(codeSet) == 2 ** k

Solution = SolutionV1
