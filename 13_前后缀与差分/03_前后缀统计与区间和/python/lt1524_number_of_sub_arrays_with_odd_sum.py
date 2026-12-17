# LeetCode 1524 · 和为奇数的子数组数目 / Number of Sub-arrays With Odd Sum · Medium
# 配套笔记  ../LT_1524_前后缀与差分_和为奇数的子数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,5]] → 4
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #792
# https://leetcode.cn/problems/number-of-sub-arrays-with-odd-sum/
# 前缀和 + 计数器、动态规划 (自顶向下)、动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1524.Number%20of%20Sub-arrays%20With%20Odd%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-with-odd-sum.md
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

# 解法 1 · 前缀和 + 计数器
# 统计子数组和为奇数的个数。子数组有 $O(n^2)$ 个， $n≤ 10^5$，直接求和不可行。子数组和的奇偶等于两端前缀和之差的奇偶。 前缀和为奇当且仅当此前偶数前缀的个数可与之配对（奇减偶为奇），偶前缀则与已有奇前缀配对。扫描时维护奇、偶前缀计数，每走一步按当前前缀奇偶累加配对并更新计数，最后对 $10^9+7$ 取模。 我们定义一个长度为 $2$ 的数组 $cnt$ 作为计数器，其中 $cnt[0]$ 和 $cnt[1]$ 分别表示前缀和为偶数和奇数的子数组的个数。初始时 $cnt[0] = 1$，而 $cnt[1] = 0$。 接下来，我们维护当前前缀和的奇偶性 $s$，初始时 $s = 0$。 遍历数组 $arr$，对于遍历到的每个元素 $x$，将 $s$ 更新为 $(s + x) \mod 2$，然后将 $cnt[s \oplus 1]$ 的值累加到答案中，再将 $cnt[s]$ 的值加 $1$。 遍历结束后，我们即可得到答案。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1524.Number%20of%20Sub-arrays%20With%20Odd%20Sum/README.md
class SolutionV1:
    def numOfSubarrays(self, arr: list[int]) -> int:
        cnt = [1, 0]
        ans = s = 0
        mod = 10**9 + 7
        for x in arr:
            # 1. 样例 1 中的一步  s=0, x=1 → s=1。
            s = (s + x) % 2
            ans = (ans + cnt[s ^ 1]) % mod
            # 2. cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s] += 1
        return ans

# 解法 2 · 动态规划 (自顶向下)
# We use memoization to count subarrays ending at each position. For a subarray starting at index `i`, the parity of its sum depends on the running parity as we extend rightward. By caching results for each `(index, parity)` state, we avoid redundant calculations.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-with-odd-sum.md
class SolutionV2:
    def numOfSubarrays(self, arr: List[int]) -> int:
        mod = 10**9 + 7
        n = len(arr)
        memo = {}

        def dp(i: int, parity: int) -> int:
            if i == n:
                return 0

            if (i, parity) in memo:
                return memo[(i, parity)]

            new_parity = (parity + arr[i]) % 2
            res = new_parity + dp(i + 1, new_parity)
            memo[(i, parity)] = res % mod
            return memo[(i, parity)]

        ans = 0
        for i in range(n):
            ans = (ans + dp(i, 0)) % mod

        return ans

# 解法 3 · 动态规划 (自底向上)
# We can convert the top-down approach to bottom-up by processing indices from right to left. For each position, we compute how many odd-sum subarrays can be formed starting there, given either even or odd running parity.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-with-odd-sum.md
class SolutionV3:
    def numOfSubarrays(self, arr: List[int]) -> int:
        n = len(arr)
        mod = 10**9 + 7
        dp = [[0] * 2 for _ in range(n + 1)]

        for i in range(n - 1, -1, -1):
            for parity in range(2):
                new_parity = (parity + arr[i]) % 2
                dp[i][parity] = (new_parity + dp[i + 1][new_parity]) % mod

        res = 0
        for i in range(n):
            res = (res + dp[i][0]) % mod
        return res

Solution = SolutionV1
