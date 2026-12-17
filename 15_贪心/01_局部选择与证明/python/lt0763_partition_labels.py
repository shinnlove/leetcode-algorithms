# LeetCode 763 · 划分字母区间 / Partition Labels · Medium
# 配套笔记  ../LT_0763_贪心_划分字母区间.md
# 每个字符的最后位置决定当前分段最远边界。
# 手算样例 1（参数列表 → 参考结果）  ["ababcbacadefegdehijhklij"] → [9,7,8]
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #207
# https://leetcode.cn/problems/partition-labels/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0763.Partition%20Labels/README.md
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

# 解法 1 · 贪心
# 要把串切成尽量多的段，使每段字母不在其他段出现。长度 $500$，关键是每个字母的最后出现位置决定它必须被圈进哪一段。 从左扫描并维护当前段必须覆盖到的最右下标：每见到一个字母就用它的末次位置扩大右端。走到该右端才能安全切开。 先建 $last$，再一遍贪心切段，记下长度。时间 $O(n)$。 我们先用数组或哈希表 $last$ 记录字符串 $s$ 中每个字母最后一次出现的位置。 接下来我们使用贪心的方法，将字符串划分为尽可能多的片段。 从左到右遍历字符串 $s$，遍历的同时维护当前片段的开始下标 $j$ 和结束下标 $i$，初始均为 $0$。 对于每个访问到的字母 $c$，获取到最后一次出现的位置 $last[c]$。由于当前片段的结束下标一定不会小于 $last[c]$，因此令 $mx = max(mx, last[c])$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集的大小。本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0763.Partition%20Labels/README.md
class SolutionV1:
    def partitionLabels(self, s: str) -> list[int]:
        last = {c: i for i, c in enumerate(s)}
        mx = j = 0
        ans = []
        for i, c in enumerate(s):
            # 1. mx 是滚动维护的历史最大值。新候选 last[c] 不能改进时保留原值。
            mx = max(mx, last[c])
            if mx == i:
                # 2. 样例 1 中的一步  i=8, j=0, ans=[] → ans=[9]。
                ans.append(i - j + 1)
                j = i + 1
        return ans

Solution = SolutionV1
