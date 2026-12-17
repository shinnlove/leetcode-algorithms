# LeetCode 247 · 中心对称数 II / Strobogrammatic Number II · Medium
# 配套笔记  ../LT_0247_字符串专项_中心对称数_II.md
# 手算样例 1（参数列表 → 参考结果）  [2] → ["11","69","88","96"]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1067
# https://leetcode.cn/problems/strobogrammatic-number-ii/
# 递归、Iteration (Level Order Traversal)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0247.Strobogrammatic%20Number%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number-ii.md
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

# 解法 1 · 递归
# 以 dfs(u) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 长度为 $n$ 的中心对称数由更短的合法串左右加配对数字得到。长度为 $1$ 只有 $0,1,8$，长度为 $0$ 为空串。 $dfs(u)$ 在 $dfs(u-2)$ 两侧加 $11,88,69,96$；仅当 $u\neq n$ 时才允许加 $00$，以免出现前导零。 若长度为 $1$，则中心对称数只有 $0, 1, 8$；若长度为 $2$，则中心对称数只有 $11, 69, 88, 96$。 我们设计递归函数 $dfs(u)$，其返回长度为 $u$ 的中心对称数。答案为 $dfs(n)$。 若 $u$ 为 $0$，返回包含一个空串的列表，即 `[""]`；若 $u$ 为 $1$，返回列表 `["0", "1", "8"]`。 若 $u$ 大于 $1$，我们对长度为 $u - 2$ 的所有中心对称数进行遍历，对于每个中心对称数 $v$，在其左右两侧分别添加 $1, 8, 6, 9$，即可得到长度为 `u` 的中心对称数。
# 时间复杂度 O(2^{n+2})。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0247.Strobogrammatic%20Number%20II/README.md
class SolutionV1:
    def findStrobogrammatic(self, n: int) -> list[str]:
        def dfs(u):
            if u == 0:
                return ['']
            if u == 1:
                return ['0', '1', '8']
            ans = []
            for v in dfs(u - 2):
                for l, r in ('11', '88', '69', '96'):
                    # 样例 1 中的一步  l="1", v="", r="1" → ans=["11"]。
                    ans.append(l + v + r)
                if u != n:
                    ans.append('0' + v + '0')
            return ans

        return dfs(n)

# 解法 2 · 迭代推进 (Level Order Traversal)
# Instead of recursion, we can build strobogrammatic numbers iteratively using a BFS-like approach. Start from the center and expand outward level by level. For odd-length numbers, begin with single digits (0, 1, 8). For even-length numbers, begin with an empty string. Each iteration adds two digits to the current strings, growing them symmetrically until we reach the target length.
# 时间: O(N · 5^{⌊ N/2 ⌋ + 1}) 空间: O(N · 5^{⌊ N/2 ⌋})
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number-ii.md
class SolutionV2:
    def findStrobogrammatic(self, n: int) -> List[str]:
        reversible_pairs = [
            ['0', '0'], ['1', '1'],
            ['6', '9'], ['8', '8'], ['9', '6']
        ]

        # When n is even (n % 2 == 0), we start with strings of length 0 and
        # when n is odd (n % 2 == 1), we start with strings of length 1.
        curr_strings_length = n % 2

        q = ["0", "1", "8"] if curr_strings_length == 1 else [""]

        # 边界自测  令 curr_strings_length 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while curr_strings_length < n:
            curr_strings_length += 2
            next_level = []

            for number in q:
                for pair in reversible_pairs:
                    if curr_strings_length != n or pair[0] != '0':
                        next_level.append(pair[0] + number + pair[1])
            q = next_level

        return q

Solution = SolutionV1
