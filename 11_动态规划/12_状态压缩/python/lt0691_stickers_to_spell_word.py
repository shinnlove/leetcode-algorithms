# LeetCode 691 · 贴纸拼词 / Stickers to Spell Word · Hard
# 配套笔记  ../LT_0691_动态规划_贴纸拼词.md
# 手算样例 1（参数列表 → 参考结果）  [["with","example","science"],"thehat"] → 3
# 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
# 11_动态规划 / 12_状态压缩 · 全局 #1424
# https://leetcode.cn/problems/stickers-to-spell-word/
# BFS + 状态压缩、动态规划 (自顶向下) - I、动态规划 (自顶向下) - II
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0691.Stickers%20to%20Spell%20Word/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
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

# 解法 1 · BFS + 状态压缩
# $target$ 长度 $≤ 15$，每张贴纸可重复使用。对贴纸次数做搜索会重复同一「已拼出集合」。 用二进制表示 $target$ 各位是否已覆盖。从 $0$ 做 BFS，每层尝试每张贴纸把未覆盖字母尽量填上。到达全集的层数即最少贴纸数。
# 时间复杂度 O(2^n m(l + n))，空间复杂度 O(2^n)。其中 n 是字符串 target 的长度，而 m 和 l 分别是贴纸的数量和贴纸的平均长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0691.Stickers%20to%20Spell%20Word/README.md
class SolutionV1:
    def minStickers(self, stickers: list[str], target: str) -> int:
        n = len(target)
        q = deque([0])
        vis = [False] * (1 << n)
        vis[0] = True
        ans = 0
        while q:
            for _ in range(len(q)):
                cur = q.popleft()
                if cur == (1 << n) - 1:
                    return ans
                for s in stickers:
                    cnt = Counter(s)
                    nxt = cur
                    for i, c in enumerate(target):
                        if (cur >> i & 1) == 0 and cnt[c] > 0:
                            cnt[c] -= 1
                            # 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                            nxt |= 1 << i
                    if not vis[nxt]:
                        vis[nxt] = True
                        q.append(nxt)
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return -1

# 解法 2 · 动态规划 (自顶向下) - I
# We need to find the minimum number of stickers to spell the target string, where each sticker can be used multiple times. This is a classic memoization problem where we track which characters from the target still need to be covered. At each step, we pick a sticker that can help (contains the first remaining character) and recursively solve for the remaining characters.
# 时间: O(m * k *2 ^ n) 空间: O(m * k + 2 ^ n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
class SolutionV2:
    def minStickers(self, stickers: List[str], target: str) -> int:
        stickCount = []
        for s in stickers:
            stickCount.append({})
            for c in s:
                stickCount[-1][c] = 1 + stickCount[-1].get(c, 0)

        dp = {}

        def dfs(t, stick):
            if t in dp:
                # 1. 需要交出的状态是 dp[t]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[t]
            res = 1 if stick else 0
            remainT = ""
            for c in t:
                if c in stick and stick[c] > 0:
                    stick[c] -= 1
                else:
                    remainT += c
            if remainT:
                used = float("inf")
                for s in stickCount:
                    if remainT[0] not in s:
                        continue
                    # 2. used 是滚动维护的历史最小值。新候选 dfs(remainT, s.copy()) 不能改进时保留原值。
                    used = min(used, dfs(remainT, s.copy()))
                dp[remainT] = used
                # 3. 本轮对 res 的贡献是 used。手推时保留累加前后的两个值，检查是否多算了一次。
                res += used
            return res

        res = dfs(target, {})
        return res if res != float("inf") else -1

# 解法 3 · 动态规划 (自顶向下) - II
# This approach improves on the previous one by sorting the target string. When we sort the target, strings with the same character composition map to the same state, reducing the number of unique states. Instead of tracking the exact order of remaining characters, we only care about which characters and how many of each are needed.
# 时间: O(m * k *2 ^ n) 空间: O(m * k + 2 ^ n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
class SolutionV3:
    def minStickers(self, stickers: List[str], target: str) -> int:
        tmp = [c for c in target]
        target = ''.join(sorted(tmp))
        stickCount = []
        for s in stickers:
            stickCount.append(Counter(s))

        dp = {}
        dp[""] = 0

        def dfs(t):
            if t in dp:
                # 1. 需要交出的状态是 dp[t]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[t]

            tarMp = Counter(t)
            res = float("inf")
            for s in stickCount:
                if t[0] not in s:
                    continue
                remainT = []
                for c in tarMp:
                    if tarMp[c] > s[c]:
                        remainT.extend([c] * (tarMp[c] - s[c]))

                remainT = ''.join(sorted(remainT))
                # 2. res 是滚动维护的历史最小值。新候选 1 + dfs(remainT) 不能改进时保留原值。
                res = min(res, 1 + dfs(remainT))

            dp[t] = res
            return res

        ans = dfs(target)
        return -1 if ans == float("inf") else ans

Solution = SolutionV1
