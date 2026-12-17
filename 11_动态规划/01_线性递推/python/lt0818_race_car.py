# LeetCode 818 · 赛车 / Race Car · Hard
# 配套笔记  ../LT_0818_动态规划_赛车.md
# 手算样例 1（参数列表 → 参考结果）  [3] → 2
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1525
# https://leetcode.cn/problems/race-car/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0818.Race%20Car/README.md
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
# 指令序列对应在数轴上加速或掉头，目标位置可达 $10^4$，直接 BFS 状态（位置、速度）偏多。注意到连续 $k$ 次 A 到达 $2^k-1$，任何目标都可由「越过再回头」或「中途回头再加速」拼成。 令 $dp[i]$ 为到达位置 $i$ 的最少指令。若 $i=2^k-1$ 则恰好 $k$ 次 A；否则比较「冲到 $2^k-1$ 再回头」以及在第 $k-1$ 次加速后提前回头走 $j$ 步再折返的代价，取最小。
# 时间复杂度 O(n log n)。其中 n 为 target。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0818.Race%20Car/README.md
class SolutionV1:
    def racecar(self, target: int) -> int:
        # 1. 样例 1 中的一步  target=3 → dp=[0,0,0,0]。
        dp = [0] * (target + 1)
        for i in range(1, target + 1):
            k = i.bit_length()
            if i == 2**k - 1:
                dp[i] = k
                continue
            dp[i] = dp[2**k - 1 - i] + k + 1
            for j in range(k - 1):
                # 2. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i] = min(dp[i], dp[i - (2 ** (k - 1) - 2**j)] + k - 1 + j + 2)
        return dp[target]

Solution = SolutionV1
