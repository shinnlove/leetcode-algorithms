# LeetCode 1639 · 通过给定词典构造目标字符串的方案数 / Number of Ways to Form a Target String Given a Dictionary · Hard
# 配套笔记  ../LT_1639_动态规划_通过给定词典构造目标字符串的方案数.md
# 手算样例 1（参数列表 → 参考结果）  [["acca","bbbb","caca"],"aba"] → 6
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #949
# https://leetcode.cn/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/
# 预处理 + 记忆化搜索、预处理 + 动态规划、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-form-a-target-string-given-a-dictionary.md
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

# 解法 1 · 预处理 + 记忆化搜索
# 各单词等长，同一列的字母可以互换使用，列必须从左到右不降地选取。直接对单词做回溯会重复且超时。 先统计第 $j$ 列字母 $c$ 的出现次数 $cnt[j][c]$，问题化为：匹配 $target[i:]$ 且当前列号为 $j$。 记忆化 $dfs(i,j)$：可跳过第 $j$ 列，或用该列匹配 $target[i]$ 并乘上计数；边界为 $i$ 走完返回 $1$、 $j$ 走完返回 $0$。 我们注意到，字符串数组 $words$ 中的每一个字符串长度都相同，不妨记为 $n$，那么我们可以预处理出一个二维数组 $cnt$，其中 $cnt[j][c]$ 表示字符串数组 $words$ 中第 $j$ 个位置的字符 $c$ 的数量。 接下来，我们设计一个函数 $dfs(i, j)$，表示构造 $target[i,..]$ 且当前从 $words$ 中选取的字符位置为 $j$ 的方案数。那么答案就是 $dfs(0, 0)$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为字符串 target 的长度，而 n 为字符串数组 words 中每个字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
class SolutionV1:
    def numWays(self, words: list[str], target: str) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i >= m:
                return 1
            if j >= n:
                return 0
            ans = dfs(i + 1, j + 1) * cnt[j][ord(target[i]) - ord('a')]
            # 2. 样例 1 中的一步  ans=2, i=0, j=1 → ans=2。
            ans = (ans + dfs(i, j + 1)) % mod
            return ans

        m, n = len(target), len(words[0])
        cnt = [[0] * 26 for _ in range(n)]
        for w in words:
            for j, c in enumerate(w):
                cnt[j][ord(c) - ord('a')] += 1
        mod = 10**9 + 7
        return dfs(0, 0)

# 解法 2 · 预处理 + 动态规划
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一按后缀填表，每个状态都读取更大的列号。同一选择也可以记成前缀：配完 $target$ 前 $i$ 个字符、只用前 $j$ 列的方案数。 不选第 $j-1$ 列则等于 $f[i][j-1]$，选用则是 $f[i-1][j-1]$ 乘上该列计数。初值 $f[0][·]=1$，按 $i$、 $j$ 从小到大填写即可。 与方法一类似，我们可以先预处理出一个二维数组 $cnt$，其中 $cnt[j][c]$ 表示字符串数组 $words$ 中第 $j$ 个位置的字符 $c$ 的数量。 接下来，我们定义 $f[i][j]$ 表示构造 $target$ 的前 $i$ 个字符，且当前是从 $words$ 中每个单词的前 $j$ 个字符中选取字符的方案数。那么答案就是 $f[m][n]$。初始时 $f[0][j] = 1$，其中 $0 ≤ j ≤ n$。 考虑 $f[i][j]$，其中 $i \gt 0$, $j \gt 0$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 为字符串 target 的长度，而 n 为字符串数组 words 中每个字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1639.Number%20of%20Ways%20to%20Form%20a%20Target%20String%20Given%20a%20Dictionary/README.md
class SolutionV2:
    def numWays(self, words: list[str], target: str) -> int:
        m, n = len(target), len(words[0])
        cnt = [[0] * 26 for _ in range(n)]
        for w in words:
            for j, c in enumerate(w):
                cnt[j][ord(c) - ord('a')] += 1
        mod = 10**9 + 7
        f = [[0] * (n + 1) for _ in range(m + 1)]
        f[0] = [1] * (n + 1)
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                f[i][j] = (
                    f[i][j - 1]
                    + f[i - 1][j - 1] * cnt[j - 1][ord(target[i - 1]) - ord('a')]
                )
                f[i][j] %= mod
        # 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n]

# 解法 3 · 动态规划 (自顶向下)
# 以 dfs(i, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The naive recursion is slow because we check every word at each step. We can precompute how many times each character appears at each column position. Then instead of iterating through all words, we simply multiply by the count of matching characters.
# 时间: O(m * (n + N)) 空间: O(n * m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-form-a-target-string-given-a-dictionary.md
class SolutionV3:
    def numWays(self, words: List[str], target: str) -> int:
        mod = 10**9 + 7
        cnt = defaultdict(int)  # (index, char) --> count among all words
        for w in words:
            for i, c in enumerate(w):
                cnt[(i, c)] += 1

        dp = {}

        def dfs(i, k):
            if i == len(target):
                return 1
            if k == len(words[0]):
                return 0
            if (i, k) in dp:
                # 需要交出的状态是 dp[(i, k)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(i, k)]

            c = target[i]
            dp[(i, k)] = dfs(i, k + 1)  # skip k position
            dp[(i, k)] += cnt[(k, c)] * dfs(i + 1, k + 1)
            dp[(i, k)] %= mod
            return dp[(i, k)]

        return dfs(0, 0)

Solution = SolutionV1
