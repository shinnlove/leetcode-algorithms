# LeetCode 837 · 新 21 点 / New 21 Game · Medium
# 配套笔记  ../LT_0837_动态规划_新_21_点.md
# 手算样例 1（参数列表 → 参考结果）  [10,1,10] → 1.0
# 自测  先列出下一步所有可能分支及各自概率，再检查终止状态是否还会产生后续贡献。
# 11_动态规划 / 10_概率与期望 · 全局 #509
# https://leetcode.cn/problems/new-21-game/
# 记忆化搜索、动态规划、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0837.New%2021%20Game/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/new-21-game.md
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
# 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 从 $0$ 开始每次均匀加 $[1,maxPts]$，达到 $k$ 停止，求点数不超过 $n$ 的概率。 $k,n≤ 10^4$，按每次抽牌展开博弈树不可行，应对「当前点数」做记忆化。 $dfs(i)$ 为已有 $i$ 点时的成功概率。 $i≥ k$ 时停止并按是否 $≤ n$ 返回； $i=k-1$ 可闭式算出。其余用相邻状态的差分把转移从 $O(maxPts)$ 降到 $O(1)$。 我们设计一个函数 $dfs(i)$，表示当前分数为 $i$ 时，到最终停止抽取数字时，分数不超过 $n$ 的概率。那么答案就是 $dfs(0)$。
# 以上方法的时间复杂度为 O(k maxPts)，会超出时间限制，我们需要优化一下。 时间复杂度 O(k + maxPts)，空间复杂度 O(k + maxPts)。其中 k 为最大分数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0837.New%2021%20Game/README.md
class SolutionV1:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> float:
            if i >= k:
                return int(i <= n)
            if i == k - 1:
                return min(n - k + 1, maxPts) / maxPts
            return dfs(i + 1) + (dfs(i + 1) - dfs(i + maxPts + 1)) / maxPts

        return dfs(0)

# 解法 2 · 动态规划
# 方法一已经从高分往低分填好这张表。同一转移是： $f[i]$ 由 $f[i+1]$ 与窗口右端 $f[i+maxPts+1]$ 推出。 $[k,min(n,k+maxPts))$ 的终止态为 $1$，其余为 $0$。答案为 $f[0]$，时间仍是线性的。 方法一已经按上述转移填表。下面直接写出同一组递推。 定义 $f[i]$ 表示当前分数为 $i$ 时，到最终停止抽取数字时，分数不超过 $n$ 的概率。那么答案就是 $f[0]$。 当 $k ≤ i ≤ min(n, k + maxPts - 1)$ 时，有 $f[i] = 1$。 当 $i = k - 1$ 时，有 $f[i] = min(n-k+1, maxPts) / maxPts$。 当 $i \lt k - 1$ 时，有 $f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts$。
# 时间复杂度 O(k + maxPts)，空间复杂度 O(k + maxPts)。其中 k 为最大分数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0837.New%2021%20Game/README.md
class SolutionV2:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        f = [0] * (k + maxPts)
        for i in range(k, min(n + 1, k + maxPts)):
            f[i] = 1
        # 1. 写入 f[k - 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        f[k - 1] = min(n - k + 1, maxPts) / maxPts
        for i in range(k - 2, -1, -1):
            f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts
        # 2. 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0]

# 解法 3 · 动态规划 (自顶向下)
# 以 dfs(score) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem asks for the probability of ending with a score between `k` and `n` (inclusive). Alice draws cards with values 1 to `maxPts` with equal probability until her score reaches `k` or more. We can think recursively: from a given score, what is the probability of eventually ending at or below `n`? If our score is already >= `k`, we stop drawing. The outcome is successful (probability `1`) if `score <= n`, and failed …
# 时间: O(k * m) 空间: O(k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/new-21-game.md
class SolutionV3:
    def new21Game(self, n: int, k: int, maxPts: int) -> float:
        cache = {}

        def dfs(score):
            if score >= k:
                return 1 if score <= n else 0
            if score in cache:
                # 需要交出的状态是 cache[score]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return cache[score]

            prob = 0
            for i in range(1, maxPts + 1):
                prob += dfs(score + i)

            cache[score] = prob / maxPts
            return cache[score]

        return dfs(0)

Solution = SolutionV1
