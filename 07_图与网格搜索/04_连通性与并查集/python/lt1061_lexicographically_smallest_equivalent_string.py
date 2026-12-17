# LeetCode 1061 · 按字典序排列最小的等效字符串 / Lexicographically Smallest Equivalent String · Medium
# 配套笔记  ../LT_1061_图与网格搜索_按字典序排列最小的等效字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["parker","morris","parser"] → "makkek"
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #939
# https://leetcode.cn/problems/lexicographically-smallest-equivalent-string/
# 并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1061.Lexicographically%20Smallest%20Equivalent%20String/README.md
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

# 解法 1 · 并查集
# 等价关系可传递，要把 $baseStr$ 每个字符换成其所在等价类的最小字母。 $26$ 个字母用并查集维护连通分量即可。 合并 $s1[i]$ 与 $s2[i]$ 时，总是把较大的根挂到较小的根上，使代表元即字典序最小字符。 最后对 $baseStr$ 每个字符输出其根对应的字母。 我们可以使用并查集来处理等价字符的关系。每个字符可以看作一个节点，等价关系可以看作是连接这些节点的边。通过并查集，我们可以将所有等价的字符归为一类，并且在查询时能够快速找到每个字符的代表元素。我们在进行合并操作时，始终将代表元素设置为字典序最小的字符，这样可以确保最终得到的字符串是按字典序排列的最小等价字符串。
# 时间复杂度 O((n + m) log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s1 和 s2 的长度，而 m 是字符串 baseStr 的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1061.Lexicographically%20Smallest%20Equivalent%20String/README.md
class SolutionV1:
    def smallestEquivalentString(self, s1: str, s2: str, baseStr: str) -> str:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        p = list(range(26))
        for a, b in zip(s1, s2):
            x, y = ord(a) - ord("a"), ord(b) - ord("a")
            px, py = find(x), find(y)
            if px < py:
                p[py] = px
            else:
                # 2. 样例 1 中的一步  px=17, py=17 → p[17]=17。
                p[px] = py
        return "".join(chr(find(ord(c) - ord("a")) + ord("a")) for c in baseStr)

Solution = SolutionV1
