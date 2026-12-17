# LeetCode 2472 · 不重叠回文子字符串的最大数目 / Maximum Number of Non-overlapping Palindrome Substrings · Hard
# 配套笔记  ../LT_2472_动态规划_不重叠回文子字符串的最大数目.md
# 手算样例 1（参数列表 → 参考结果）  ["abaccdbbd",3] → 2
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1320
# https://leetcode.cn/problems/maximum-number-of-non-overlapping-palindrome-substrings/
# 预处理 + 动态规划、递归、动态规划 (自顶向下) - I
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2472.Maximum%20Number%20of%20Non-overlapping%20Palindrome%20Substrings/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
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

# 解法 1 · 预处理 + 动态规划
# 要选出尽量多条长度至少为 $k$ 且互不重叠的回文子串。 $n ≤ 2000$，按切分方案搜索状态过多。子串是否回文可以先用区间 DP 在 $O(n^2)$ 内全部算好，记在 $g[i][j]$。剩下只是在这些合法区间里做不重叠选取：从位置 $i$ 出发，要么丢掉 $s[i]$，要么选一条以 $i$ 开头、长度至少为 $k$ 的回文再跳到它的右端点之后。从右往左填 $f[i]$，每个位置的决策只依赖更大的下标。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2472.Maximum%20Number%20of%20Non-overlapping%20Palindrome%20Substrings/README.md
class SolutionV1:
    def maxPalindromes(self, s: str, k: int) -> int:
        n = len(s)
        g = [[True] * n for _ in range(n)]
        for i in range(n - 1, -1, -1):
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                g[i][j] = s[i] == s[j] and g[i + 1][j - 1]
        f = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            # 2. 样例 1 中的一步  i=1, f[2]=1 → f[1]=1。
            f[i] = f[i + 1]
            for j in range(i + k - 1, n):
                if g[i][j]:
                    # 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], 1 + f[j + 1])
        return f[0]

# 解法 2 · 递归
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间: O(n * 2 ^ n) 空间: O(n) for the recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
class SolutionV2:
    def maxPalindromes(self, s: str, k: int) -> int:
        n = len(s)

        def isPalindrome(l, r):
            while l < r:
                if s[l] != s[r]:
                    return False
                l += 1
                r -= 1
            return True

        def dfs(i):
            if i == n:
                return 0

            res = dfs(i + 1)
            for j in range(i + k - 1, n):
                if isPalindrome(i, j):
                    # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = max(res, 1 + dfs(j + 1))
            return res

        return dfs(0)

# 解法 3 · 动态规划 (自顶向下) - I
# 时间: O(n ^ 3) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-non-overlapping-palindrome-substrings.md
class SolutionV3:
    def maxPalindromes(self, s: str, k: int) -> int:
        n = len(s)
        dp = [-1] * n

        def isPalindrome(l, r):
            while l < r:
                if s[l] != s[r]:
                    return False
                l += 1
                r -= 1
            return True

        def dfs(i):
            if i == n:
                return 0
            if dp[i] != -1:
                # 1. 需要交出的状态是 dp[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i]

            res = dfs(i + 1)
            for j in range(i + k - 1, n):
                if isPalindrome(i, j):
                    # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = max(res, 1 + dfs(j + 1))
            dp[i] = res
            return res

        return dfs(0)

Solution = SolutionV1
