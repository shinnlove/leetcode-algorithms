# LeetCode 55 · 跳跃游戏 / Jump Game · Medium
# 配套笔记  ../LT_0055_贪心_跳跃游戏.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,1,1,4]] → true
# 自测  能跳至多指定步数。因此只要最远覆盖范围包含末尾，就不必恰好按最大步数落在末尾。
# 15_贪心 / 01_局部选择与证明 · 全局 #44
# https://leetcode.cn/problems/jump-game/
# 贪心、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0055.Jump%20Game/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game.md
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

# 解法 1 · 贪心
# 题目只关心最后一个下标是否可达。从每个位置展开全部跳跃，或用动态规划判断每个下标能否到达，最坏时间均为 $O(n^2)$。 $n ≤ 10^4$ 偏紧，且不必记下中间每一步如何跳。 能到达的下标构成一段前缀：维护当前最远可达位置 $mx$，若出现 $i > mx$，则之后均不可达。 因此从左扫描，用 $i + nums[i]$ 更新 $mx$；若能扫完全部下标，终点即可达。 我们用变量 $mx$ 维护当前能够到达的最远下标，初始时 $mx = 0$。 我们从左到右遍历数组，对于遍历到的每个位置 $i$，如果 $mx \lt i$，说明当前位置无法到达，直接返回 `false`。否则，我们可以通过跳跃从位置 $i$ 到达的最远位置为 $i+nums[i]$，我们用 $i+nums[i]$ 更新 $mx$ 的值，即 $mx = max(mx, i + nums[i])$。 遍历结束，直接返回 `true`。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0055.Jump%20Game/README.md
class SolutionV1:
    def canJump(self, nums: list[int]) -> bool:
        mx = 0
        for i, x in enumerate(nums):
            if mx < i:
                return False
            # mx 是滚动维护的历史最大值。新候选 i + x 不能改进时保留原值。
            mx = max(mx, i + x)
        return True

# 解法 2 · 递归
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem asks whether we can reach the last index of the array starting from the first index. At every position `i`, the value `nums[i]` tells us the maximum jump length from that index. So from index `i`, we can jump to any index between `i + 1` and `i + nums[i]`. Using recursion, we try all possible jumps from the current index and see if any path eventually reaches the last index. The recursive function represents: "…
# 时间: O(n!) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game.md
class SolutionV2:
    def canJump(self, nums: List[int]) -> bool:
        def dfs(i):
            if i == len(nums) - 1:
                return True
            end = min(len(nums) - 1, i + nums[i])
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, end + 1):
                if dfs(j):
                    return True
            return False

        return dfs(0)

# 解法 3 · 动态规划 (自顶向下)
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem asks whether we can reach the last index of the array starting from index `0`. At each index `i`, the value `nums[i]` tells us how far we can jump. From there, we can choose any next index within that jump range. The plain recursive approach explores all possible jumps, but it repeats the same work many times. To avoid this, we use top-down dynamic programming (memoization). The recursive function represents: "…
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game.md
class SolutionV3:
    def canJump(self, nums: List[int]) -> bool:
        memo = {}

        def dfs(i):
            if i in memo:
                return memo[i]
            if i == len(nums) - 1:
                return True
            if nums[i] == 0:
                return False

            end = min(len(nums), i + nums[i] + 1)
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, end):
                if dfs(j):
                    memo[i] = True
                    return True
            memo[i] = False
            return False

        return dfs(0)

Solution = SolutionV1
