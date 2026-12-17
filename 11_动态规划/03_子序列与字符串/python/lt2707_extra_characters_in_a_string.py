# LeetCode 2707 · 字符串中的额外字符 / Extra Characters in a String · Medium
# 配套笔记  ../LT_2707_动态规划_字符串中的额外字符.md
# 手算样例 1（参数列表 → 参考结果）  ["leetscode",["leet","code","leetcode"]] → 1
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1413
# https://leetcode.cn/problems/extra-characters-in-a-string/
# 哈希表 + 动态规划、字典树 + 动态规划、递归 (May Exceed Time Limit)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2707.Extra%20Characters%20in%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/extra-characters-in-a-string.md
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

# 解法 1 · 哈希表 + 动态规划
# 划分 $s$ 使被字典覆盖的段尽可能多，剩下的字符尽量少。枚举所有划分在 $n≤ 50$ 下虽不至于过大，但重复前缀会被反复计算。 前 $i$ 个字符的最少额外数只依赖更短前缀：要么把 $s[i-1]$ 当作额外字符，要么存在 $j$ 使 $s[j..i)$ 落在字典中并接到 $f[j]$。哈希集合给出 $O(1)$ 的单词判定，按 $i$ 递增递推即可。
# 时间复杂度 O(n^3 + L)，空间复杂度 O(n + L)。其中 n 是字符串 s 的长度，而 L 是字典中所有单词的长度之和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2707.Extra%20Characters%20in%20a%20String/README.md
class SolutionV1:
    def minExtraChar(self, s: str, dictionary: list[str]) -> int:
        ss = set(dictionary)
        n = len(s)
        f = [0] * (n + 1)
        for i in range(1, n + 1):
            # 1. 样例 1 中的一步  i=1, f[0]=0 → f[1]=1。
            f[i] = f[i - 1] + 1
            for j in range(i):
                if s[j:i] in ss and f[j] < f[i]:
                    f[i] = f[j]
        # 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 2 · 字典树 + 动态规划
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一对每个 $i$ 枚举全部 $j$ 并切片查表，字符串构造把时间推到立方。将单词逆序插入字典树后，可从 $i-1$ 向左沿树走，一旦失配即停止，去掉切片并把判定摊到边上。
# 时间复杂度 O(n^2 + L)，空间复杂度 O(n + L／\Sigma／)。其中 n 是字符串 s 的长度，而 L 是字典中所有单词的长度之和，另外 ／\Sigma／ 是字符集的大小，本题中字符集为小写英文字母，因此 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2707.Extra%20Characters%20in%20a%20String/README.md
class NodeV2:
    __slots__ = ['children', 'is_end']

    def __init__(self):
        self.children: list[NodeV2 | None] = [None] * 26
        self.is_end = False


class SolutionV2:
    def minExtraChar(self, s: str, dictionary: list[str]) -> int:
        root = NodeV2()
        for w in dictionary:
            node = root
            for c in w[::-1]:
                i = ord(c) - ord('a')
                if node.children[i] is None:
                    node.children[i] = NodeV2()
                node = node.children[i]
            node.is_end = True

        n = len(s)
        f = [0] * (n + 1)
        for i in range(1, n + 1):
            f[i] = f[i - 1] + 1
            node = root
            for j in range(i - 1, -1, -1):
                node = node.children[ord(s[j]) - ord('a')]
                if node is None:
                    break
                if node.is_end and f[j] < f[i]:
                    f[i] = f[j]
        # 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 3 · 递归 (May Exceed Time Limit)
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# At each position in the string, we have two choices: either skip the current character (counting it as extra), or try to match a dictionary word starting at this position. If a word matches, we can jump past it without counting those characters as extra. This recursive approach explores all possibilities. For each index, we take the minimum of skipping one character versus matching any dictionary word that starts at that in…
# 时间: O(n * 2 ^ n + m * k) 空间: O(n + m * k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/extra-characters-in-a-string.md
class SolutionV3:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        words = set(dictionary)

        def dfs(i):
            if i == len(s):
                return 0

            res = 1 + dfs(i + 1)
            for j in range(i, len(s)):
                if s[i:j + 1] in words:
                    # res 是滚动维护的历史最小值。新候选 dfs(j + 1) 不能改进时保留原值。
                    res = min(res, dfs(j + 1))

            return res

        return dfs(0)

Solution = SolutionV1
