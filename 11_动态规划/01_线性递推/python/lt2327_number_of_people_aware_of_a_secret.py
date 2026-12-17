# LeetCode 2327 · 知道秘密的人数 / Number of People Aware of a Secret · Medium
# 配套笔记  ../LT_2327_动态规划_知道秘密的人数.md
# 手算样例 1（参数列表 → 参考结果）  [6,2,4] → 5
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1323
# https://leetcode.cn/problems/number-of-people-aware-of-a-secret/
# 差分数组、动态规划、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2327.Number%20of%20People%20Aware%20of%20a%20Secret/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2327.%20Number%20of%20People%20Aware%20of%20a%20Secret
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/300/c/2327.md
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

# 解法 1 · 差分数组
# 每人在得知后的 $[delay, forget)$ 天内每天各传给一人，第 $forget$ 天遗忘。 $n ≤ 1000$，按天模拟可行。 用 $cnt[i]$ 记第 $i$ 天新知情的人数，他们会在后续区间内每天复制自身份数。差分数组 $d$ 记录「仍记得」的人数增减，前 $n$ 天的前缀和即答案。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2327.Number%20of%20People%20Aware%20of%20a%20Secret/README.md
class SolutionV1:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        m = (n << 1) + 10
        d = [0] * m
        cnt = [0] * m
        cnt[1] = 1
        for i in range(1, n + 1):
            if cnt[i]:
                # 样例 1 中的一步  d[1]=0, i=1, cnt[1]=1 → d[1]=1。
                d[i] += cnt[i]
                d[i + forget] -= cnt[i]
                nxt = i + delay
                while nxt < i + forget:
                    cnt[nxt] += cnt[i]
                    nxt += 1
        mod = 10**9 + 7
        return sum(d[: n + 1]) % mod

# 解法 2 · 动态规划
# 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2327.%20Number%20of%20People%20Aware%20of%20a%20Secret
class SolutionV2:
  def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
    MOD = 1_000_000_007
    share = 0
    # dp[i] := the number of people know the secret at day i
    dp = [0] * n  # Maps day i to i + 1.
    dp[0] = 1

    for i in range(1, n):
      if i - delay >= 0:
        share += dp[i - delay]
      if i - forget >= 0:
        share -= dp[i - forget]
      share += MOD
      share %= MOD
      dp[i] = share

    # People before day `n - forget - 1` already forget the secret.
    return sum(dp[-forget:]) % MOD

# 解法 3 · 前缀和
# - 时间复杂度：$O(n)$。 - 空间复杂度：$O(n)$。 横看成岭侧成峰，对于 $known[j]$ 来说，它会被哪些 $known[i]$ 更新？ 根据 $i$ 和 $j$ 的关系 $$ i+delay≤ j≤ i+forget-1 $$ 解得 $$ j-forget +1 ≤ i≤ j - delay $$ 那么计算 $[j-forget + 1,j - delay]$ 的子数组和，就能直接得到 $known[j]$。 子数组和可以用前缀和优化，请看 原理讲解。
# 时间复杂度：O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/300/c/2327.md
class SolutionV3:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        MOD = 1_000_000_007
        s = [0] * (n + 1)  # known 数组的前缀和
        s[1] = 1

        for j in range(2, n + 1):
            known = s[max(j - delay, 0)] - s[max(j - forget, 0)]
            s[j] = (s[j - 1] + known) % MOD

        return (s[n] - s[max(n - forget, 0)]) % MOD

Solution = SolutionV1
