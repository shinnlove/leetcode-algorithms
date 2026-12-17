# LeetCode 2843 · 统计对称整数的数目 /   Count Symmetric Integers · Easy
# 配套笔记  ../LT_2843_数学与数论_统计对称整数的数目.md
# 手算样例 1（参数列表 → 参考结果）  [1,100] → 9
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1107
# https://leetcode.cn/problems/count-symmetric-integers/
# 枚举、上下界数位 DP
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2843.Count%20Symmetric%20Integers/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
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

# 解法 1 · 枚举
# $high≤ 10^4$，枚举区间内每个整数并判断位数为偶数且左右半段数字和相等即可。无需数位 DP。
# 时间复杂度 O(n log m)，空间复杂度 O(log m)。其中 n 是 [low, high] 中整数的个数，而 m 是题目中给出的最大整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2843.Count%20Symmetric%20Integers/README.md
class SolutionV1:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        def f(x: int) -> bool:
            # 样例 1 中的一步  x=38 → s="38"。
            s = str(x)
            if len(s) & 1:
                return False
            n = len(s) // 2
            return sum(map(int, s[:n])) == sum(map(int, s[n:]))

        return sum(f(x) for x in range(low, high + 1))

# 解法 2 · 上下界数位 DP
# 以 dfs(0, -1, 0, True, True) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# - 时间复杂度：$O((high - low)log high)$。 - 空间复杂度：$O(log high)$。 如果 $high = 10^{18}$，方法一就超时了，怎么办？ 前置知识： 状态定义：$dfs(i, start, diff,limitLow,limitHigh)$ 表示构造第 $i$ 位及其之后数位的合法方案数，其余参数的含义为： - $start$ 表示从左往右第一个非零数字的下标。用于判断现在处于对称整数的左半还是右半。 - $diff$ 表示左半数字与右半数字之差。如果最终 $diff=0$，则说明我们成功构造出一个对称整数。 - $limitHigh$ 表示当前是否受到了 $high$ 的约束（我们要构造的数字不能超过 $high$）。若为真，则第 $i$ 位填入的数字至多为 $high[i]$，否则至多为 $9$，这个数记作 $hi$。
# 时间复杂度：O(D^2n^3)，其中 D=10，n=O(log high)。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题 i 有 O(n) 个，start 有 O(n) 个，diff 有 O(Dn) 个，所以状态个数为 O(Dn^3)，单个状态的计算时间为 O(D)，所以总的时间复杂度为 O(D^2n^3)。 空间复杂度：O(Dn^3)。保存多少状态，就需要多少空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/a/README.md
class SolutionV2:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        high = list(map(int, str(high)))  # 避免在 dfs 中频繁调用 int()
        n = len(high)
        low = list(map(int, str(low).zfill(n)))  # 补前导零，和 high 对齐

        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, start: int, diff: int, limit_low: bool, limit_high: bool) -> int:
            if diff < 0:
                return 0
            if i == n:
                return 1 if diff == 0 else 0

            lo = low[i] if limit_low else 0
            hi = high[i] if limit_high else 9

            # 如果前面没有填数字，且剩余数位个数是奇数，那么当前数位不能填数字
            if start < 0 and (n - i) % 2:
                # 如果必须填数字（lo > 0），不合法，返回 0
                return 0 if lo else dfs(i + 1, start, diff, True, False)

            res = 0
            is_left = start < 0 or i < (start + n) // 2
            for d in range(lo, hi + 1):
                res += dfs(i + 1,
                           i if start < 0 and d else start,  # 记录第一个填数字的位置
                           diff + (d if is_left else -d),  # 左半 + 右半 -
                           limit_low and d == lo,
                           limit_high and d == hi)
            return res

        return dfs(0, -1, 0, True, True)

Solution = SolutionV1
