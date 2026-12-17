# LeetCode 1268 · 搜索推荐系统 / Search Suggestions System · Medium
# 配套笔记  ../LT_1268_Trie与字典检索_搜索推荐系统.md
# 每个前缀输出字典序最小三个候选。
# 手算样例 2（参数列表 → 参考结果）  [["havana"],"havana"] → [["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #176
# https://leetcode.cn/problems/search-suggestions-system/
# 排序 + 前缀树、排序 + 二分查找、排序 + 二分查找 (Built-In Function)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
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

# 解法 1 · 排序 + 前缀树
# 每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 $1000$，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。 沿 $searchWord$ 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。 题目要求在输入 $searchWord$ 的每一个字母后，推荐 `products` 数组中前缀与 $searchWord$ 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，按字典序返回最小的三个。 找前缀相同的产品，可以使用前缀树；而要返回字典序最小的三个产品，我们可以先对 `products` 数组进行排序，然后将排序后的数组下标存入前缀树中。 前缀树的每个节点维护以下信息： - `children`：这是一个长度为 $26$ 的数组，用于存储当前节点的子节点，`children[i]` 表示当前节点的子节点中字符为 `i + 'a'` 的节点。
# 时间复杂度 O(L log n + m)，空间复杂度 O(L)。其中 L 是 products 数组所有字符串的长度之和，而 n 和 m 分别是 products 数组的长度和 searchWord 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md
class TrieV1:
    def __init__(self):
        self.children: list[Union[TrieV1, None]] = [None] * 26
        self.v: list[int] = []

    def insert(self, w, i):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            if len(node.v) < 3:
                # 1. 样例 1 中的一步  i=1, node.v=[0] → node.v=[0,1]。
                node.v.append(i)

    def search(self, w):
        node = self
        ans = [[] for _ in range(len(w))]
        for i, c in enumerate(w):
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                break
            node = node.children[idx]
            ans[i] = node.v
        return ans


class SolutionV1:
    def suggestedProducts(
        self, products: list[str], searchWord: str
    ) -> list[list[str]]:
        # 2. 直接重排 products 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        products.sort()
        trie = TrieV1()
        for i, w in enumerate(products):
            trie.insert(w, i)
        return [[products[i] for i in v] for v in trie.search(searchWord)]

# 解法 2 · 排序 + 二分查找
# Once products are sorted, all products sharing a prefix form a contiguous block. Instead of scanning all products for each prefix, we use binary search to find where this block starts. Since the prefix grows character by character, the start position can only move forward, so we keep track of it across iterations.
# 时间: O(n log n + m * w * log N) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
class SolutionV2:
    def suggestedProducts(self, products: List[str], searchWord: str) -> List[List[str]]:
        res = []
        m = len(searchWord)
        # 先使 products 有序，后面的二分才能根据中点判断整侧元素。
        products.sort()

        prefix = []
        start = 0

        def binary_search(target, start):
            l, r = start, len(products)
            while l < r:
                mid = l + (r - l) // 2
                if products[mid] >= target:
                    r = mid
                else:
                    l = mid + 1
            return l

        for i in range(m):
            prefix.append(searchWord[i])
            start = binary_search("".join(prefix), start)

            cur = []
            for j in range(start, min(start + 3, len(products))):
                if products[j].startswith("".join(prefix)):
                    cur.append(products[j])
                else:
                    break

            res.append(cur)

        return res

# 解法 3 · 排序 + 二分查找 (Built-In Function)
# This approach is identical to the previous one, but uses built-in binary search functions provided by the language. Functions like `bisect_left` in Python or `lower_bound` in C++ handle the binary search logic, making the code cleaner and less error-prone.
# 时间: O(n log n + m * w * log N) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
from bisect import bisect_left


class SolutionV3:
    def suggestedProducts(self, products: List[str], searchWord: str) -> List[List[str]]:
        res = []
        m = len(searchWord)
        # 1. 先使 products 有序，后面的二分才能根据中点判断整侧元素。
        products.sort()

        prefix = ""
        start = 0
        for i in range(m):
            prefix += searchWord[i]
            # 2. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            start = bisect_left(products, prefix, start)

            cur = []
            for j in range(start, min(start + 3, len(products))):
                if products[j].startswith(prefix):
                    cur.append(products[j])
                else:
                    break

            res.append(cur)

        return res

Solution = SolutionV1
