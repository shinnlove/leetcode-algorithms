# LeetCode 788 · 旋转数字 / Rotated Digits · Medium
# 配套笔记  ../LT_0788_动态规划_旋转数字.md
# 手算样例 1（参数列表 → 参考结果）  [10] → 4
# 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
# 11_动态规划 / 11_数位约束 · 全局 #724
# https://leetcode.cn/problems/rotated-digits/
# 直接枚举、数位 DP
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0788.Rotated%20Digits/README.md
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

# 解法 1 · 直接枚举
# 好数旋转后仍合法且与原数不同。 $n≤ 10^4$，枚举每个数拆位即可。 非法数字直接否；合法数字按映射拼出旋转结果，与原数比较。 一种直观且有效的思路是，直接枚举 $[1,2,..n]$ 中的每个数，判断其是否为好数，若为好数，则答案加一。 那么题目的重点转化为如何判断一个数字 $x$ 是否为好数。判断的逻辑如下： 我们先用一个长度为 $10$ 的数组 $d$ 记录每个有效数字对应的旋转数字，在这道题中，有效数字有 $[0, 1, 8, 2, 5, 6, 9]$，分别对应旋转数字 $[0, 1, 8, 5, 2, 9, 6]$。如果不是有效数字，我们将对应的旋转数字设为 $-1$。 然后遍历数字 $x$ 的每一位数字 $v$，如果 $v$ 不是有效数字，说明 $x$ 不是好数，直接返回 $false$。否则，我们将数字 $v$ 对应的旋转数字 $d[v]$ 加入到 $y$ 中。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为题目给定的数字。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0788.Rotated%20Digits/README.md
class SolutionV1:
    def rotatedDigits(self, n: int) -> int:
        def check(x):
            y, t = 0, x
            k = 1
            while t:
                v = t % 10
                if d[v] == -1:
                    return False
                # 样例 1 中的一步  d[1]=1, v=1, k=1 → y=1。
                y = d[v] * k + y
                k *= 10
                t //= 10
            return x != y

        d = [0, 1, 5, -1, -1, 2, 9, -1, 8, 6]
        return sum(check(i) for i in range(1, n + 1))

# 解法 2 · 数位 DP
# 以 dfs(0, 0, True) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 方法一对更大的 $n$ 会偏慢。合法性只取决于数位，可用数位 DP 统计 $[1,n]$。 $dfs(i,ok,limit)$： $ok$ 表示是否已出现 $2/5/6/9$， $limit$ 为上界约束。非法位不递推，末位返回 $ok$。 对于区间 $[l,..r]$ 问题，我们一般会将其转化为 $[1,..r]$ 然后再减去 $[1,..l - 1]$ 的问题，即： $$ ans = \sum_{i=1}^{r} ans_i - \sum_{i=1}^{l-1} ans_i $$ 不过对于本题而言，我们只需要求出区间 $[1,..r]$ 的值即可。 这里我们用记忆化搜索来实现数位 DP。从起点向下搜索，到最底层得到方案数，一层层向上返回答案并累加，最后从搜索起点得到最终的答案。 基本步骤如下： 我们将数字 $n$ 转为字符串 $s$。
# 时间复杂度 O(D log n)，空间复杂度 O(log n)。其中 D = 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0788.Rotated%20Digits/README.md
class SolutionV2:
    def rotatedDigits(self, n: int) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, ok: int, limit: bool) -> int:
            if i >= len(s):
                return ok
            up = int(s[i]) if limit else 9
            ans = 0
            for j in range(up + 1):
                if j in (0, 1, 8):
                    ans += dfs(i + 1, ok, limit and j == up)
                elif j in (2, 5, 6, 9):
                    ans += dfs(i + 1, 1, limit and j == up)
            return ans

        s = str(n)
        return dfs(0, 0, True)

Solution = SolutionV1



# 解法 3 · 动态规划、哈希集合
# 时间 O(logn)，空间 O(logn)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rotated-digits.cpp
# Time:  O(logn)
# Space: O(logn)

class SolutionV3(object):
    def rotatedDigits(self, N):
        """
        :type N: int
        :rtype: int
        """
        A = list(map(int, str(N)))
        invalid, diff = set([3, 4, 7]), set([2, 5, 6, 9])
        def dp(A, i, is_prefix_equal, is_good, lookup):
            if i == len(A): return int(is_good)
            if (i, is_prefix_equal, is_good) not in lookup:
                result = 0
                for d in range(A[i]+1 if is_prefix_equal else 10):
                    if d in invalid: continue
                    result += dp(A, i+1,
                                 is_prefix_equal and d == A[i],
                                 is_good or d in diff,
                                 lookup)
                lookup[i, is_prefix_equal, is_good] = result
            return lookup[i, is_prefix_equal, is_good]

        lookup = {}
        return dp(A, 0, True, False, lookup)


