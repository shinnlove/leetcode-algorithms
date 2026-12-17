# LeetCode 3351 · 好子序列的元素之和 / Sum of Good Subsequences · Hard
# 配套笔记  ../LT_3351_动态规划_好子序列的元素之和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 14
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1775
# https://leetcode.cn/problems/sum-of-good-subsequences/
# 题解实现、动态规划、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3351.Sum%20of%20Good%20Subsequences/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3351.%20Sum%20of%20Good%20Subsequences
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/423/c/README.md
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

# 解法 1 · 哈希计数
# 好子序列要求相邻元素差的绝对值为 $1$。 $n ≤ 10^5$，不能枚举子序列，应按值做递推。 令 $g[x]$ 为以 $x$ 结尾的好子序列条数， $f[x]$ 为其元素和。新的 $x$ 可单独成段，也可接在已有的 $x-1$ 或 $x+1$ 之后。 接上时，新和为「旧和 + 旧条数 $× x$」。按输入顺序更新，才能把「当前 $x$」与「此前同值」一并计入。最后对所有 $f$ 求和取模。
# 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3351.Sum%20of%20Good%20Subsequences/README.md
class SolutionV1:
    def sumOfGoodSubsequences(self, nums: list[int]) -> int:
        mod = 10**9 + 7
        f = defaultdict(int)
        g = defaultdict(int)
        for x in nums:
            # 样例 1 中的一步  x=1 → f[1]=1。
            f[x] += x
            g[x] += 1
            f[x] += f[x - 1] + g[x - 1] * x
            g[x] += g[x - 1]
            f[x] += f[x + 1] + g[x + 1] * x
            g[x] += g[x + 1]
        return sum(f.values()) % mod

# 解法 2 · 动态规划
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3351.%20Sum%20of%20Good%20Subsequences
class SolutionV2:
  def sumOfGoodSubsequences(self, nums: list[int]) -> int:
    MOD = 10**9 + 7
    maxNum = max(nums)
    # endsIn[i] := the number of good subsequences ending in i
    endsIn = [0] * (maxNum + 2)
    # dp[i] := the sum of good subsequences ending in i
    dp = [0] * (maxNum + 2)

    for num in nums:
      seqsToAppend = 1 + endsIn[num - 1] + endsIn[num + 1]
      dp[num] = (seqsToAppend * num +
                 (dp[num] + dp[num - 1] + dp[num + 1])) % MOD
      endsIn[num] += seqsToAppend % MOD

    return sum(dp) % MOD

# 解法 3 · 状态递推
# 推演 f[x] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(n)$。 也可以用数组代替哈希表，效率更高。
# 时间复杂度：O(n+U)，其中 n 是 nums 的长度，U=max(nums)。 空间复杂度：O(n+U)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/423/c/README.md
class SolutionV3:
    def sumOfGoodSubsequences(self, nums: List[int]) -> int:
        MOD = 1_000_000_007
        mx = max(nums) + 2
        f = [0] * mx
        cnt = [0] * mx
        for x in nums:
            c = cnt[x - 1] + cnt[x + 1] + 1
            f[x] = (f[x] + f[x - 1] + f[x + 1] + x * c) % MOD
            cnt[x] = (cnt[x] + c) % MOD
        return sum(f) % MOD

Solution = SolutionV1
