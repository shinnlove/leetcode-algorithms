# LeetCode 3093 · 最长公共后缀查询 / Longest Common Suffix Queries · Hard
# 配套笔记  ../LT_3093_Trie与字典检索_最长公共后缀查询.md
# 手算样例 1（参数列表 → 参考结果）  [["abcd","bcd","xbcd"],["cd","bcd","xyz"]] → [1,1,1]
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1604
# https://leetcode.cn/problems/longest-common-suffix-queries/
# 字典树、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3093.Longest%20Common%20Suffix%20Queries/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/d/README.md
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

# 解法 1 · 字典树
# 对每个询问串，在容器中找最长公共后缀，并列时取更短串，再并列取更小下标。总长约 $10^4 × 5 × 10^3$，两两比较后缀不可行。 公共后缀是反转后的公共前缀，适合字典树。每个结点维护该后缀下最优的（最短长度、最小下标）。 倒序插入容器串并沿途更新最优，询问时倒序尽量走深，无法再走则返回当前结点的下标。
# 时间复杂度 O(L_1／\Sigma／ + L_2)，空间复杂度 O(L_1／\Sigma／)。其中 L_1 和 L_2 分别是 wordsContainer 和 wordsQuery 的字符串长度之和；而 \Sigma 是字符集大小，本题中 \Sigma = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3093.Longest%20Common%20Suffix%20Queries/README.md
class TrieV1:
    __slots__ = ("children", "length", "idx")

    def __init__(self):
        self.children = [None] * 26
        self.length = inf
        self.idx = inf

    def insert(self, w: str, i: int):
        node = self
        if node.length > len(w):
            node.length = len(w)
            node.idx = i
        for c in w[::-1]:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            if node.length > len(w):
                node.length = len(w)
                node.idx = i

    def query(self, w: str) -> int:
        node = self
        for c in w[::-1]:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                break
            node = node.children[idx]
        return node.idx


class SolutionV1:
    def stringIndices(
        self, wordsContainer: list[str], wordsQuery: list[str]
    ) -> list[int]:
        trie = TrieV1()
        for i, w in enumerate(wordsContainer):
            trie.insert(w, i)
        return [trie.query(w) for w in wordsQuery]

# 解法 2 · 逐项维护状态
# 前置题目：208. 实现 Trie (前缀树)，我的题解。 把每个字符串都反转（或者从右到左遍历），本题就变成前缀问题了： - 在 $wordsContainer$ 中，找到与 $q = wordsQuery[i]$ 有最长公共前缀的所有字符串。在这些字符串中，找到长度最短的。长度相同时，下标小的更优。 最长公共前缀用字典树解决。此外，有着相同前缀的字符串，都在同一棵子树中。为了 $O(1)$ 找到子树中的最短字符串，我们可以在子树的根节点处，保存子树中的最短字符串长度 $minLen$ 及其下标。在插入字符串 $s$ 的过程中，用 $s$ 的长度，更新路径上每个节点的 $minLen$ 的最小值。
# 时间复杂度：O(L_1／\Sigma／ + L_2)，其中 L_1 是 wordsContainer 中的所有字符串的长度之和，L_2 是 wordsQuery 中的所有字符串的长度之和，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(L_1／\Sigma／)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/d/README.md
class NodeV2:
    __slots__ = 'son', 'min_len', 'best_index'

    def __init__(self):
        self.son = [None] * 26
        self.min_len = inf  # 子树中的最短字符串的长度

class SolutionV2:
    def stringIndices(self, wordsContainer: List[str], wordsQuery: List[str]) -> List[int]:
        ord_a = ord('a')
        root = NodeV2()
        for i, s in enumerate(wordsContainer):
            len_s = len(s)
            if len_s < root.min_len:
                root.min_len = len_s
                root.best_index = i

            # 把 s[::-1] 插入字典树
            cur = root
            for ch in reversed(s):
                c = ord(ch) - ord_a
                if cur.son[c] is None:
                    cur.son[c] = NodeV2()
                cur = cur.son[c]
                # 维护 cur 子树中的最短字符串的长度及其下标
                # 由于我们是按照 i 从小到大的顺序遍历，字符串长度相同时不更新 best_index
                if len_s < cur.min_len:
                    cur.min_len = len_s  
                    cur.best_index = i

        ans = []
        for s in wordsQuery:
            cur = root
            for ch in reversed(s):
                c = ord(ch) - ord_a
                if cur.son[c] is None:
                    break
                cur = cur.son[c]
            # 退出循环时，cur 即最长公共前缀（的对应节点），cur.best_index 是前缀为 cur 的最短字符串的下标
            ans.append(cur.best_index)
        return ans

Solution = SolutionV1
