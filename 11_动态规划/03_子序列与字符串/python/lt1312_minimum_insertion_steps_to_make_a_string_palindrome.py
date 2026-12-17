# LeetCode 1312 · 让字符串成为回文串的最少插入次数 / Minimum Insertion Steps to Make a String Palindrome · Hard
# 配套笔记  ../LT_1312_动态规划_让字符串成为回文串的最少插入次数.md
# 手算样例 1（参数列表 → 参考结果）  ["zzazz"] → 0
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1508
# https://leetcode.cn/problems/minimum-insertion-steps-to-make-a-string-palindrome/
# 记忆化搜索、动态规划（区间 DP）、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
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

# 解法 1 · 记忆化搜索
# 以 dfs(i + 1, j - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 把 $s$ 变成回文的最少插入次数。枚举所有插入方案， $n ≤ 500$，状态空间过大。子问题由左右端点决定：若 $s[i]=s[j]$，只需处理开区间；否则在左侧或右侧插入一个与对端相同的字符，取两者较小者再加一。 区间互相重叠，同一 $(i,j)$ 会被反复问到。记忆化 $dfs(i,j)$ 后每个区间只算一次，复杂度 $O(n^2)$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
class SolutionV1:
    def minInsertions(self, s: str) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i >= j:
                return 0
            if s[i] == s[j]:
                return dfs(i + 1, j - 1)
            return 1 + min(dfs(i + 1, j), dfs(i, j - 1))

        return dfs(0, len(s) - 1)

# 解法 2 · 动态规划（区间 DP）
# 记忆化依赖递归栈与缓存。同一转移写成区间 DP 表 $f[i][j]$ 后，按 $i$ 从大到小、 $j$ 从小到大填表，即可保证 $f[i+1][j-1]$、 $f[i+1][j]$、 $f[i][j-1]$ 均已就绪，去掉递归。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
class SolutionV2:
    def minInsertions(self, s: str) -> int:
        n = len(s)
        f = [[0] * n for _ in range(n)]
        for i in range(n - 2, -1, -1):
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if s[i] == s[j]:
                    f[i][j] = f[i + 1][j - 1]
                else:
                    # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i + 1][j], f[i][j - 1]) + 1
        return f[0][-1]

# 解法 3 · 状态递推
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 按端点下标填表只是一种合法顺序。改为枚举区间长度 $k$，再枚举左端 $i$（右端 $j=i+k-1$），较短区间先于较长区间计算，转移完全相同，实现上只需一层长度循环。
# 二维状态表各格只处理常数个转移。状态空间 n×m 时，时间与辅助空间 O(nm)，正方形状态表取 m=n。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1312.Minimum%20Insertion%20Steps%20to%20Make%20a%20String%20Palindrome/README.md
class SolutionV3:
    def minInsertions(self, s: str) -> int:
        n = len(s)
        f = [[0] * n for _ in range(n)]
        for k in range(2, n + 1):
            for i in range(n - k + 1):
                j = i + k - 1
                if s[i] == s[j]:
                    f[i][j] = f[i + 1][j - 1]
                else:
                    # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i + 1][j], f[i][j - 1]) + 1
        return f[0][n - 1]

Solution = SolutionV1
