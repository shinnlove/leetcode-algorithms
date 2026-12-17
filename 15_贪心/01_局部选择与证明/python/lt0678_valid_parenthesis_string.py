# LeetCode 678 · 有效的括号字符串 / Valid Parenthesis String · Medium
# 配套笔记  ../LT_0678_贪心_有效的括号字符串.md
# 星号可变，维护未匹配左括号数量范围。
# 手算样例 1（参数列表 → 参考结果）  ["()"] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #183
# https://leetcode.cn/problems/valid-parenthesis-string/
# 动态规划、贪心 + 两遍扫描、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0678.Valid%20Parenthesis%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-parenthesis-string.md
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

# 解法 1 · 动态规划
# `*` 可当左、右或空，判断整串是否合法。回溯三种选择在长度 $100$ 时偏慢。 区间 DP： $dp[i][j]$ 表示 $s[i..j]$ 是否合法。长度为 $1$ 仅 `*` 为真；更长则「两端能配对且内部合法」或在某处拆成两段合法串。 定义 $dp[i][j]$ 表示字符串 $s$ 中下标范围 $[i..j]$ 内的子串是否为有效括号字符串。答案为 $dp[0][n - 1]$。 子串长度为 $1$ 时，如果字符 $s[i]$ 为 `*`，则 $dp[i][i]$ 为 `true`，否则为 `false`。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0678.Valid%20Parenthesis%20String/README.md
class SolutionV1:
    def checkValidString(self, s: str) -> bool:
        n = len(s)
        # 1. 样例 1 中的一步  n=2 → dp=[[False,False],[False,False]]。
        dp = [[False] * n for _ in range(n)]
        for i, c in enumerate(s):
            dp[i][i] = c == '*'
        for i in range(n - 2, -1, -1):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                dp[i][j] = (
                    s[i] in '(*' and s[j] in '*)' and (i + 1 == j or dp[i + 1][j - 1])
                )
                dp[i][j] = dp[i][j] or any(
                    dp[i][k] and dp[k + 1][j] for k in range(i, j)
                )
        return dp[0][-1]

# 解法 2 · 贪心 + 两遍扫描
# 区间 DP 是立方。从左把 `(` 与 `*` 都当可匹配存量，遇 `)` 必须能减；再从右对 `)` 与 `*` 同样扫一遍。两遍都过则左右都能配平。 两遍扫描，第一遍从左往右，确定每一个右括号都可以成功配对，第二遍从右往左，确定每一个左括号都可以成功配对。 相似题目： - 2116. 判断一个括号字符串是否有效
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0678.Valid%20Parenthesis%20String/README.md
class SolutionV2:
    def checkValidString(self, s: str) -> bool:
        x = 0
        for c in s:
            if c in '(*':
                x += 1
            elif x:
                x -= 1
            else:
                return False
        x = 0
        for c in s[::-1]:
            if c in '*)':
                x += 1
            elif x:
                x -= 1
            else:
                return False
        return True

# 解法 3 · 递归
# 以 dfs(i, open) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem asks whether a string containing `'('`, `')'`, and `'*'` can be interpreted as a valid parentheses string. The tricky part is `'*'`, because it can represent: - `'('` - `')'` - an empty string `''` Using recursion, we try all valid interpretations of the string while keeping track of how many opening parentheses are currently unmatched. The recursive function answers: "Is it possible to make the substring start…
# 时间: O(3 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-parenthesis-string.md
class SolutionV3:
    def checkValidString(self, s: str) -> bool:

        def dfs(i, open):
            if open < 0:
                return False
            if i == len(s):
                return open == 0

            if s[i] == '(':
                return dfs(i + 1, open + 1)
            elif s[i] == ')':
                return dfs(i + 1, open - 1)
            else:
                return (dfs(i + 1, open) or
                        dfs(i + 1, open + 1) or
                        dfs(i + 1, open - 1))
        return dfs(0, 0)

Solution = SolutionV1
