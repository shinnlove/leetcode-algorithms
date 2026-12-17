# LeetCode 139 · 单词拆分 / Word Break · Medium
# 配套笔记  ../LT_0139_动态规划_单词拆分.md
# 只判断前缀能否拆为词典单词。
# 手算样例 1（参数列表 → 参考结果）  ["leetcode",["leet","code"]] → true
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #53
# https://leetcode.cn/problems/word-break/
# 哈希表 + 动态规划、前缀树 + 动态规划、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0139.Word%20Break/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break.md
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
# 判断 $s$ 能否拆成词典中的词。 $|s|≤ 300$，回溯所有切分会重复计算同一后缀。 $f[i]$ 表示前缀 $s[0..i)$ 能否拆分：枚举切点 $j$，若 $f[j]$ 为真且 $s[j..i)$ 在词典中则成功。词典放进哈希集合，判断子串是否成词为期望 $O(1)$。 我们定义 $f[i]$ 表示字符串 $s$ 的前 $i$ 个字符能否拆分成 $wordDict$ 中的单词，初始时 $f[0]=true$，其余为 $false$。答案为 $f[n]$。 考虑 $f[i]$，如果存在 $j \in [0, i)$ 使得 $f[j] \land s[j:i] \in wordDict$，则 $f[i]=true$。为了优化效率，我们可以使用哈希表存储 $wordDict$ 中的单词，这样可以快速判断 $s[j:i]$ 是否在 $wordDict$ 中。
# 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0139.Word%20Break/README.md
class SolutionV1:
    def wordBreak(self, s: str, wordDict: list[str]) -> bool:
        # 1. 样例 1 中的一步  wordDict=["leet","code"] → words={"leet","code"}。
        words = set(wordDict)
        n = len(s)
        f = [True] + [False] * n
        for i in range(1, n + 1):
            f[i] = any(f[j] and s[j:i] in words for j in range(i))
        # 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 2 · 前缀树 + 动态规划
# 推演 f[n] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一每次切分都要切片并查表，子串哈希是 $O(n)$。词放进前缀树后，从位置 $i$ 沿树往前走，只有树上的边才继续，避免无用切片，时间降为 $O(n^2)$。 我们先将 $wordDict$ 中的单词存入前缀树中，然后使用动态规划求解。 我们定义 $f[i]$ 表示从字符串 $s$ 的第 $i$ 个字符开始往后拆分，能否拆分成 $wordDict$ 中的单词，初始时 $f[n]=true$，其余为 $false$。答案为 $f[0]$。 接下来，我们从大到小枚举 $i$，对于每个 $i$，我们从 $i$ 开始往后拆分，如果 $s[i:j]$ 在前缀树中，且 $f[j+1]=true$，则 $f[i]=true$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0139.Word%20Break/README.md
class TrieV2:
    def __init__(self):
        self.children: list[TrieV2 | None] = [None] * 26
        self.isEnd = False

    def insert(self, w: str):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if not node.children[idx]:
                node.children[idx] = TrieV2()
            node = node.children[idx]
        node.isEnd = True


class SolutionV2:
    def wordBreak(self, s: str, wordDict: list[str]) -> bool:
        trie = TrieV2()
        for w in wordDict:
            trie.insert(w)
        n = len(s)
        f = [False] * (n + 1)
        f[n] = True
        for i in range(n - 1, -1, -1):
            node = trie
            for j in range(i, n):
                idx = ord(s[j]) - ord('a')
                if not node.children[idx]:
                    break
                node = node.children[idx]
                if node.isEnd and f[j + 1]:
                    f[i] = True
                    break
        # 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0]

# 解法 3 · 递归
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# At every index `i` in the string, we want to decide: > Can the suffix starting at index `i` be segmented into valid dictionary words? The recursive idea is: - Try every word in `wordDict` - If a word matches the string starting at position `i` - Recursively check whether the remaining substring (starting at `i + len(word)`) can also be broken successfully If any path reaches the end of the string, the answer is `true`. This…
# 时间: O(t * m ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-break.md
class SolutionV3:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:

        def dfs(i):
            if i == len(s):
                return True

            for w in wordDict:
                if ((i + len(w)) <= len(s) and
                     s[i : i + len(w)] == w
                ):
                    if dfs(i + len(w)):
                        return True
            return False

        return dfs(0)

Solution = SolutionV1
