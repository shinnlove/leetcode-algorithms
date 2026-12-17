# LeetCode 72 · 编辑距离 / Edit Distance · Medium
# 配套笔记  ../LT_0072_动态规划_编辑距离.md
# 手算样例 1（参数列表 → 参考结果）  ["horse","ros"] → 3
# 自测  插入、删除各消耗一侧的字符，替换会同时消耗两侧。一个串为空时只能逐个补齐或删除。
# 11_动态规划 / 03_子序列与字符串 · 全局 #42
# https://leetcode.cn/problems/edit-distance/
# 动态规划、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0072.Edit%20Distance/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/edit-distance.md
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
# 把 $word1$ 变成 $word2$，每次只能插入、删除或替换一个字符。若在每个位置尝试三种操作并递归处理剩余部分，同一对前缀会被不同路径反复求解， $m, n ≤ 500$ 时时间无法接受。 同一对前缀的最少操作数与到达路径无关，因此可以按前缀长度递推。定义 $f[i][j]$ 为将 $word1$ 前 $i$ 个字符变成 $word2$ 前 $j$ 个字符的最少操作数：末尾字符相同则无需改动；否则三种操作分别对应删除、插入与替换，取最小值即可。空串到另一串只能全部删除或全部插入。按 $i$、 $j$ 递增填表， $f[m][n]$ 即为答案。 我们定义 $f[i][j]$ 表示将 $word1$ 的前 $i$ 个字符转换成 $word2$ 的前 $j$ 个字符所使用的最少操作数。初始时 $f[i][0] = i$, $f[0][j] = j$。其中 $i \in [1, m], j \in [0, n]$。 考虑 $f[i][j]$：
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 word1 和 word2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0072.Edit%20Distance/README.md
class SolutionV1:
    def minDistance(self, word1: str, word2: str) -> int:
        m, n = len(word1), len(word2)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for j in range(1, n + 1):
            # 1. 样例 1 中的一步  j=2 → f[0][2]=2。
            f[0][j] = j
        for i, a in enumerate(word1, 1):
            f[i][0] = i
            for j, b in enumerate(word2, 1):
                if a == b:
                    f[i][j] = f[i - 1][j - 1]
                else:
                    # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i - 1][j], f[i][j - 1], f[i - 1][j - 1]) + 1
        return f[m][n]

# 解法 2 · 递归
# 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem asks for the minimum number of operations required to convert `word1` into `word2`. The allowed operations are: - insert a character - delete a character - replace a character At any position in both strings, we compare characters at indices `i` and `j`. The recursive function represents: "What is the minimum number of operations needed to convert `word1[i:]` into `word2[j:]`?"
# 时间: O(3 ^ {m + n}) 空间: O(m + n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/edit-distance.md
class SolutionV2:
    def minDistance(self, word1: str, word2: str) -> int:
        m, n = len(word1), len(word2)

        def dfs(i, j):
            if i == m:
                return n - j
            if j == n:
                return m - i
            if word1[i] == word2[j]:
                return dfs(i + 1, j + 1)
            res = min(dfs(i + 1, j), dfs(i, j + 1))
            # res 是滚动维护的历史最小值。新候选 dfs(i + 1, j + 1) 不能改进时保留原值。
            res = min(res, dfs(i + 1, j + 1))
            return res + 1

        return dfs(0, 0)

# 解法 3 · 动态规划 (自顶向下)
# This problem asks for the minimum number of edit operations required to convert `word1` into `word2`. The allowed operations are: - insert a character - delete a character - replace a character The recursive solution explores all possibilities, but many subproblems repeat. To optimize this, we use top-down dynamic programming (memoization). A state is uniquely defined by: - `i`: current index in `word1` - `j`: current index…
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/edit-distance.md
class SolutionV3:
    def minDistance(self, word1: str, word2: str) -> int:
        m, n = len(word1), len(word2)

        dp = {}
        def dfs(i, j):
            if i == m:
                return n - j
            if j == n:
                return m - i
            if (i, j) in dp:
                # 1. 需要交出的状态是 dp[(i, j)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(i, j)]

            if word1[i] == word2[j]:
                dp[(i, j)] = dfs(i + 1, j + 1)
            else:
                res = min(dfs(i + 1, j), dfs(i, j + 1))
                # 2. res 是滚动维护的历史最小值。新候选 dfs(i + 1, j + 1) 不能改进时保留原值。
                res = min(res, dfs(i + 1, j + 1))
                dp[(i, j)] = res + 1
            return dp[(i, j)]

        return dfs(0, 0)

Solution = SolutionV1
