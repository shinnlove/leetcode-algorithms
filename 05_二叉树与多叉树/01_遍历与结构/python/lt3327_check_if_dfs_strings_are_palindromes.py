# LeetCode 3327 · 判断 DFS 字符串是否是回文串 / Check if DFS Strings Are Palindromes · Hard
# 配套笔记  ../LT_3327_二叉树与多叉树_判断_DFS_字符串是否是回文串.md
# 手算样例 1（参数列表 → 参考结果）  [[-1,0,0,1,1,2],"aababa"] → [true,true,false,true,true,true]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1870
# https://leetcode.cn/problems/check-if-dfs-strings-are-palindromes/
# DFS + 字符串哈希、显式栈 + 字符串哈希、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes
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

# 解法 1 · DFS + 字符串哈希
# 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 每个子树的 $dfsStr$ 是一段连续区间，需判断其是否回文。 $n ≤ 10^5$，不能对每个节点再扫描一遍字符串。 一次 DFS 按遍历顺序写出整棵树的 $dfsStr$，并记下每个节点对应的 $[l, r]$。 对正串与反串分别建哈希后， $O(1)$ 比较区间前半与反串对应前半是否相等，即可判断回文。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
class HashingV1:
    __slots__ = ["mod", "h", "p"]

    def __init__(self, s: list[str], base: int, mod: int):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class SolutionV1:
    def findAnswer(self, parent: list[int], s: str) -> list[bool]:
        def dfs(i: int):
            l = len(dfsStr) + 1
            for j in g[i]:
                dfs(j)
            dfsStr.append(s[i])
            r = len(dfsStr)
            pos[i] = (l, r)

        n = len(s)
        g = [[] for _ in range(n)]
        for i in range(1, n):
            # 样例 1 中的一步  i=1, g[0]=[], parent[1]=0 → g[0]=[1]。
            g[parent[i]].append(i)
        dfsStr = []
        pos = {}
        dfs(0)

        base, mod = 13331, 998244353
        h1 = HashingV1(dfsStr, base, mod)
        h2 = HashingV1(dfsStr[::-1], base, mod)
        ans = []
        for i in range(n):
            l, r = pos[i]
            k = r - l + 1
            v1 = h1.query(l, l + k // 2 - 1)
            v2 = h2.query(n - r + 1, n - r + 1 + k // 2 - 1)
            ans.append(v1 == v2)
        return ans

# 解法 2 · 显式栈 + 字符串哈希
# 每个子树的 $dfsStr$ 是一段连续区间，要判断它是不是回文。 $n ≤ 10^5$，对每个节点再扫一遍字符串是 $O(n^2)$；从根递归写下遍历序，链上的调用深度就是 $n$，会超出递归栈。 后序离开节点时才把自己的字符接到串尾，所以一个节点的区间正好盖住它先写完的所有子孙。孩子必须按邻接表原来的顺序处理，区间的左右端点才和递归遍历一致。 显式栈按 $(\text{节点}, \text{状态})$ 做后序。进入时先压出栈标记，再逆序压孩子，这样孩子仍从左到右弹出。离开时记下 $[l, r]$。正串和反串各建一次哈希， $O(1)$ 比较区间前半与反串对应前半。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
class HashingV2:
    __slots__ = ["mod", "h", "p"]

    def __init__(self, s: list[str], base: int, mod: int):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class SolutionV2:
    def findAnswer(self, parent: list[int], s: str) -> list[bool]:
        n = len(s)
        g = [[] for _ in range(n)]
        for i in range(1, n):
            g[parent[i]].append(i)
        dfsStr = []
        pos = [(0, 0)] * n
        stk = [(0, 0)]
        while stk:
            i, state = stk.pop()
            if state == 0:
                pos[i] = (len(dfsStr) + 1, 0)
                stk.append((i, 1))
                for j in reversed(g[i]):
                    stk.append((j, 0))
            else:
                dfsStr.append(s[i])
                l, _ = pos[i]
                pos[i] = (l, len(dfsStr))

        base, mod = 13331, 998244353
        h1 = HashingV2(dfsStr, base, mod)
        h2 = HashingV2(dfsStr[::-1], base, mod)
        ans = []
        for i in range(n):
            l, r = pos[i]
            k = r - l + 1
            v1 = h1.query(l, l + k // 2 - 1)
            v2 = h2.query(n - r + 1, n - r + 1 + k // 2 - 1)
            ans.append(v1 == v2)
        return ans

# 解法 3 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes
class SolutionV3:
  def findAnswer(self, parent: list[int], s: str) -> list[bool]:
    n = len(parent)
    tree = [[] for _ in parent]
    start = [0] * n  # start[i] := the start index of `dfsStr` of node i
    end = [0] * n  # end[i] := the end index of `dfsStr` of node i
    dfsStr = []

    for i in range(1, n):
      tree[parent[i]].append(i)

    self._dfs(tree, 0, 0, s, start, end, dfsStr)
    t = '#'.join('@' + ''.join(dfsStr) + '$')
    p = self._manacher(t)
    return [self._isPalindrome(s, e, p)
            for s, e in zip(start, end)]

  def _dfs(
      self,
      tree: list[list[int]],
      u: int,
      index: int,
      s: str,
      start: list[int],
      end: list[int],
      dfsStr: list[str]
  ) -> int:
    """Returns the start index of the "DFS string" of u's next node."""
    start[u] = index
    for v in tree[u]:
      index = self._dfs(tree, v, index, s, start, end, dfsStr)
    end[u] = index
    dfsStr.append(s[u])
    return index + 1

  def _manacher(self, t: str) -> list[int]:
    """
    Returns an array `p` s.t. `p[i]` is the length of the longest palindrome
    centered at `t[i]`, where `t` is a string with delimiters and sentinels.
    """
    p = [0] * len(t)
    center = 0
    for i in range(1, len(t) - 1):
      rightBoundary = center + p[center]
      mirrorIndex = center - (i - center)
      # 边界自测  令 rightBoundary 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
      if rightBoundary > i:
        p[i] = min(rightBoundary - i, p[mirrorIndex])
      # Try to expand the palindrome centered at i.
      while t[i + 1 + p[i]] == t[i - 1 - p[i]]:
        p[i] += 1
      # If a palindrome centered at i expands past `rightBoundary`, adjust
      # the center based on the expanded palindrome.
      if i + p[i] > rightBoundary:
        center = i
    return p

  def _isPalindrome(self, s: int, e: int, p: list[int]) -> bool:
    """
    Returns true if `dfsStr[s..e]` is a palindrome by using the precomputed
    array `p` from the Manacher's algorithm.

    The precomputed array `p` is based on the string `t` with delimiters and
    sentinels. Let `t = '#'.join('@' + dfsStr + '$')`. Then, the center of
    `dfsStr` maps to `t[s + e + 2]` since `dfsStr[s]` maps to `t[2 * s + 2]`
    and `dfsStr[e]` maps to `t[2 * e + 2]`. So, the center of `dfsStr` is
    `t[(2 * s + 2 + 2 * e + 2) / 2] = t[s + e + 2]`.
    """
    length = e - s + 1
    center = s + e + 2
    return p[center] >= length

Solution = SolutionV1
