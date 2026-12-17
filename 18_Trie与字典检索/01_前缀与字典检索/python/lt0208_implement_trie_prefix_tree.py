# LeetCode 208 · 实现 Trie (前缀树) / Implement Trie (Prefix Tree) · Medium
# 配套笔记  ../LT_0208_Trie与字典检索_实现_Trie_(前缀树).md
# 插入查找前缀，终止标记区分完整词与前缀。
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #76
# https://leetcode.cn/problems/implement-trie-prefix-tree/
# 按字符建 Trie 节点、分别保存完整词与所有非空前缀、对有序词表查询前缀下界
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0208.Implement%20Trie%20%28Prefix%20Tree%29/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 按字符建 Trie 节点
# 多次查询公共前缀时，若对每个单词扫描全部已插入词，则会重复比较相同前缀。字符均为小写，可用 $26$ 叉树按字符分层。 插入时沿路径创建结点并在末尾置 $isEnd$；查询前缀走同一路径，search 再检查终点是否为词尾。 前缀树每个节点包括两部分： 1. 指向子节点的指针数组 $children$，对于本题而言，数组长度为 $26$，即小写英文字母的数量。 $children[0]$ 对应小写字母 $a$，...， $children[25]$ 对应小写字母 $z$。 1. 布尔字段 $isEnd$，表示该节点是否为字符串的结尾。 ### 1. 插入字符串 我们从字典树的根开始，插入字符串。对于当前字符对应的子节点，有两种情况： - 子节点存在。沿着指针移动到子节点，继续处理下一个字符。 - 子节点不存在。创建一个新的子节点，记录在 $children$ 数组的对应位置上，然后沿着指针移动到子节点，继续搜索下一个字符。
# 时间复杂度方面，插入字符串的时间复杂度为 O(m／\Sigma／)，查找前缀的时间复杂度为 O(m)，其中 m 为字符串的长度，而 ／\Sigma／ 为字符集的大小（本题中为 26）。空间复杂度为 O(qm／\Sigma／)，其中 q 为插入的字符串数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0208.Implement%20Trie%20%28Prefix%20Tree%29/README.md
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, word: str) -> None:
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, word: str) -> bool:
        node = self._search_prefix(word)
        return node is not None and node.is_end

    def startsWith(self, prefix: str) -> bool:
        node = self._search_prefix(prefix)
        return node is not None

    def _search_prefix(self, prefix: str):
        node = self
        for c in prefix:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return None
            node = node.children[idx]
        return node


# Your TrieV1 object will be instantiated and called as such:
# obj = TrieV1()
# obj.insert(word)
# param_2 = obj.search(word)
# param_3 = obj.startsWith(prefix)

# 解法 2 · 分别保存完整词与所有非空前缀
# 两个集合区分完整命中和只作为前缀的命中。查询只有一次哈希查找，插入时生成每个前缀的代价要算入。
# 长度 L 的词插入最坏 O(L²) 次字符复制，查询期望 O(L)，空间按全部已保存前缀的字符总数计。
# 本版依据题面独立实现
class TrieV2:
    def __init__(self): self.words=set();self.prefixes=set()
    def insert(self,word):
        self.words.add(word)
        for i in range(1,len(word)+1): self.prefixes.add(word[:i])
    def search(self,word): return word in self.words
    def startsWith(self,prefix): return prefix in self.prefixes

# 解法 3 · 对有序词表查询前缀下界
# 有共同前缀的词在字典序中连续。取第一个不小于 prefix 的词，只要它以 prefix 开头，前缀就存在。无需为每个前缀建立节点。
# n 个词，比较一次最多 L 个字符。Java/C++ 插入、查找 O(L log(n+1))；Python 有序数组插入另需 O(n) 次元素移动。存储所有完整词。
# 本版依据题面独立实现
class TrieV3:
    def __init__(self): self.words=[]
    def insert(self,word):
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        i=bisect_left(self.words,word)
        if i==len(self.words) or self.words[i]!=word: self.words.insert(i,word)
    def search(self,word):
        # 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
        i=bisect_left(self.words,word)
        return i<len(self.words) and self.words[i]==word
    def startsWith(self,prefix):
        i=bisect_left(self.words,prefix)
        return i<len(self.words) and self.words[i].startswith(prefix)

Trie = TrieV1
