# LeetCode 246 · 中心对称数 / Strobogrammatic Number · Easy
# 配套笔记  ../LT_0246_双指针_中心对称数.md
# 双指针模拟：中心对称要求旋转 180^\circ 后仍是原数，只有 0,1,8 不变， 6 与 9 互换。从两端向中间检查映射是否匹配。
# 手算样例 1（参数列表 → 参考结果）  ["69"] → true
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #945
# https://leetcode.cn/problems/strobogrammatic-number/
# 双指针模拟、Reverse String、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0246.Strobogrammatic%20Number/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number.md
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

# 解法 1 · 双指针模拟
# 中心对称要求旋转 $180^\circ$ 后仍是原数，只有 $0,1,8$ 不变， $6$ 与 $9$ 互换。从两端向中间检查映射是否匹配。 我们定义一个数组 $d$，其中 $d[i]$ 表示数字 $i$ 旋转 180° 之后的数字。如果 $d[i]$ 为 $-1$，表示数字 $i$ 不能旋转 180° 得到一个数字。 定义两个指针 $i$ 和 $j$，分别指向字符串的左右两端，然后不断向中间移动指针，判断 $d[num[i]]$ 和 $num[j]$ 是否相等，如果不相等，说明该字符串不是中心对称数，直接返回 $false$ 即可。如果 $i \gt j$，说明遍历完了字符串，返回 $true$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0246.Strobogrammatic%20Number/README.md
class SolutionV1:
    def isStrobogrammatic(self, num: str) -> bool:
        d = [0, 1, -1, -1, -1, -1, 9, -1, 8, 6]
        i, j = 0, len(num) - 1
        # 当 i 和 j 指向同一位置，仍要处理这个位置。
        while i <= j:
            a, b = int(num[i]), int(num[j])
            if d[a] != b:
                return False
            i, j = i + 1, j - 1
        return True

# 解法 2 · Reverse String
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number.md
class SolutionV2:
    def isStrobogrammatic(self, num: str) -> bool:
        rotated = {'0': '0', '1': '1', '6': '9', '8': '8', '9': '6'}
        res = []
        for c in reversed(num):
            if c not in rotated:
                return False
            res.append(rotated[c])
        return "".join(res) == num

# 解法 3 · 递归
# 以 dfs(l, r) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间: O(n) 空间: O(n) for the recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number.md
class SolutionV3:
    def isStrobogrammatic(self, num: str) -> bool:
        rotated = {'0': '0', '1': '1', '6': '9', '8': '8', '9': '6'}

        def dfs(l, r):
            if l > r:
                return True
            if num[l] not in rotated or rotated[num[l]] != num[r]:
                return False
            return dfs(l + 1, r - 1)

        return dfs(0, len(num) - 1)

Solution = SolutionV1
