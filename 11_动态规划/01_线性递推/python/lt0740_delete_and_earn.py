# LeetCode 740 · 删除并获得点数 / Delete and Earn · Medium
# 配套笔记  ../LT_0740_动态规划_删除并获得点数.md
# 按值聚合收益，再做相邻数不可同时选的打家劫舍。
# 手算样例 1（参数列表 → 参考结果）  [[3,4,2]] → 6
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #388
# https://leetcode.cn/problems/delete-and-earn/
# 题解实现、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0740.Delete%20and%20Earn/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-and-earn.md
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

# 解法 1 · 按数值聚合后做相邻互斥递推
# 删除一个值 $x$ 会同时删掉所有 $x-1$ 与 $x+1$，并得到所有 $x$ 的总和。 $n≤ 2× 10^4$、值域 $≤ 10^4$，按每次选择枚举会重复子问题。 同一数值要么全拿要么全不拿，相邻数值互斥，这与打家劫舍相同：把每个值的得分预加到 $total[x]$，再在值域上做「偷或不偷」。 滚动两个变量表示处理到 $i-2$、 $i-1$ 的最优， $i$ 取 $first+total[i]$ 与 $second$ 的较大者。时间与值域成正比。
# M=max(nums)。预聚合 O(n)，沿值域递推 O(M)，存储 O(M)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0740.Delete%20and%20Earn/README.md
class SolutionV1:
    def deleteAndEarn(self, nums: list[int]) -> int:
        mx = -inf
        for num in nums:
            # 1. mx 是滚动维护的历史最大值。新候选 num 不能改进时保留原值。
            mx = max(mx, num)
        total = [0] * (mx + 1)
        for num in nums:
            # 2. 样例 1 中的一步  total[3]=0, num=3 → total[3]=3。
            total[num] += num
        first = total[0]
        second = max(total[0], total[1])
        for i in range(2, mx + 1):
            cur = max(first + total[i], second)
            first = second
            second = cur
        return second

# 解法 2 · 递归
# When you pick a number `x`, you earn all points from every occurrence of `x`, but you must delete all instances of `x - 1` and `x + 1`. This creates a choice at each distinct value: either take it (and skip the next consecutive value) or skip it. Sorting helps group identical values together, making it easy to sum all occurrences. We recursively explore both choices at each group of identical numbers.
# 时间: O(2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-and-earn.md
class SolutionV2:
    def deleteAndEarn(self, nums: List[int]) -> int:
        # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()

        def dfs(i):
            if i >= len(nums):
                return 0

            cur = nums[i]
            pick = 0
            while i < len(nums) and nums[i] == cur:
                pick += nums[i]
                i += 1

            res = dfs(i)
            while i < len(nums) and nums[i] == 1 + cur:
                i += 1

            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, pick + dfs(i))
            return res

        return dfs(0)

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution has overlapping subproblems since we may revisit the same index multiple times. By precomputing the total value for each unique number (sum of all occurrences) and using memoization, we avoid redundant calculations. The problem reduces to: for each unique number, decide whether to take it (earning its total value but skipping the next consecutive number) or skip it.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/delete-and-earn.md
class SolutionV3:
    def deleteAndEarn(self, nums: List[int]) -> int:
        val = defaultdict(int)
        for num in nums:
            val[num] += num
        nums = sorted(list(set(nums)))
        memo = [-1] * len(nums)

        def dfs(i):
            if i >= len(nums):
                return 0
            if memo[i] != -1:
                # 1. 需要交出的状态是 memo[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return memo[i]

            res = val[nums[i]]
            if i + 1 < len(nums) and nums[i] + 1 == nums[i + 1]:
                # 2. 本轮对 res 的贡献是 dfs(i + 2)。手推时保留累加前后的两个值，检查是否多算了一次。
                res += dfs(i + 2)
            else:
                # 3. 本轮对 res 的贡献是 dfs(i + 1)。手推时保留累加前后的两个值，检查是否多算了一次。
                res += dfs(i + 1)

            res = max(res, dfs(i + 1))
            memo[i] = res
            return res

        return dfs(0)

Solution = SolutionV1
