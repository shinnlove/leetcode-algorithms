# LeetCode 2657 · 找到两个数组的前缀公共数组 / Find the Prefix Common Array of Two Arrays · Medium
# 配套笔记  ../LT_2657_位运算_找到两个数组的前缀公共数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,4],[3,1,2,4]] → [0,2,3,4]
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #660
# https://leetcode.cn/problems/find-the-prefix-common-array-of-two-arrays/
# 计数、位运算（异或运算）、位运算（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2657.Find%20the%20Prefix%20Common%20Array%20of%20Two%20Arrays/README.md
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

# 解法 1 · 计数
# 两个排列的前缀公共元素个数。每次重建集合求交， $n ≤ 50$ 可行，但前缀只增长一个元素。 分别计数 $A$、 $B$ 的出现，对值域 $[1,n]$ 取 $min$ 再求和，即当前公共个数。 我们可以使用两个数组 $cnt1$ 和 $cnt2$ 分别记录数组 $A$ 和 $B$ 中每个元素出现的次数，用数组 $ans$ 记录答案。 遍历数组 $A$ 和 $B$，将 $A[i]$ 在 $cnt1$ 中出现次数加一，将 $B[i]$ 在 $cnt2$ 中出现次数加一。然后枚举 $j \in [1,n]$，计算 $cnt1$ 和 $cnt2$ 中每个元素 $j$ 出现次数的最小值，累加到 $ans[i]$ 中。 遍历结束后，返回答案数组 $ans$ 即可。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组 A 和 B 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2657.Find%20the%20Prefix%20Common%20Array%20of%20Two%20Arrays/README.md
class SolutionV1:
    def findThePrefixCommonArray(self, A: list[int], B: list[int]) -> list[int]:
        ans = []
        cnt1 = Counter()
        cnt2 = Counter()
        for a, b in zip(A, B):
            # 样例 1 中的一步  a=1 → cnt1[1]=1。
            cnt1[a] += 1
            cnt2[b] += 1
            t = sum(min(v, cnt2[x]) for x, v in cnt1.items())
            ans.append(t)
        return ans

# 解法 2 · 位运算（异或运算）
# 方法一每步 $O(n)$ 扫值域。排列中每个值恰出现两次（两个数组各一次），用 $vis$ 异或翻转：第二次见到时公共数加一，从而 $O(1)$ 更新。 我们可以使用一个长度为 $n+1$ 的数组 $vis$ 记录数组 $A$ 和 $B$ 中每个元素的出现情况，数组 $vis$ 的初始值为 $1$。另外，我们用一个变量 $s$ 记录当前公共元素的个数。 接下来，我们遍历数组 $A$ 和 $B$，更新 $vis[A[i]] = vis[A[i]] \oplus 1$，并且更新 $vis[B[i]] = vis[B[i]] \oplus 1$，其中 $\oplus$ 表示异或运算。 如果遍历到当前位置，元素 $A[i]$ 出现过两次（即在数组 $A$ 和 $B$ 中都出现过），那么 $vis[A[i]]$ 的值将为会 $1$，我们将 $s$ 加一。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 A 和 B 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2657.Find%20the%20Prefix%20Common%20Array%20of%20Two%20Arrays/README.md
class SolutionV2:
    def findThePrefixCommonArray(self, A: list[int], B: list[int]) -> list[int]:
        ans = []
        vis = [1] * (len(A) + 1)
        s = 0
        for a, b in zip(A, B):
            vis[a] ^= 1
            # 1. 本轮对 s 的贡献是 vis[a]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += vis[a]
            vis[b] ^= 1
            # 2. 本轮对 s 的贡献是 vis[b]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += vis[b]
            ans.append(s)
        return ans

# 解法 3 · 位运算（空间优化）
# 方法二仍用 $O(n)$ 数组。 $n ≤ 50$，可用两个整数作位集，前缀或运算后 `bit_count(x & y)` 即公共个数，额外空间降为常数。 由于题目中给定的数组 $A$ 和 $B$ 的元素范围是 $[1,n]$，且不超过 $50$，我们可以使用一个整数 $x$ 和一个整数 $y$ 来分别表示数组 $A$ 和 $B$ 中每个元素的出现情况。具体地，我们用整数 $x$ 的第 $i$ 位表示元素 $i$ 是否在数组 $A$ 中出现过，用整数 $y$ 的第 $i$ 位表示元素 $i$ 是否在数组 $B$ 中出现过。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 A 和 B 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2657.Find%20the%20Prefix%20Common%20Array%20of%20Two%20Arrays/README.md
class SolutionV3:
    def findThePrefixCommonArray(self, A: list[int], B: list[int]) -> list[int]:
        ans = []
        x = y = 0
        for a, b in zip(A, B):
            x |= 1 << a
            y |= 1 << b
            ans.append((x & y).bit_count())
        return ans

Solution = SolutionV1
