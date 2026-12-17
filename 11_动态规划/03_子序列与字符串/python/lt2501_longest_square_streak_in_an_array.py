# LeetCode 2501 · 数组中最长的方波 / Longest Square Streak in an Array · Medium
# 配套笔记  ../LT_2501_动态规划_数组中最长的方波.md
# 手算样例 1（参数列表 → 参考结果）  [[4,3,6,16,8,2]] → 3
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1018
# https://leetcode.cn/problems/longest-square-streak-in-an-array/
# 哈希表 + 枚举、记忆化搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2501.Longest%20Square%20Streak%20in%20an%20Array/README.md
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

# 解法 1 · 哈希表 + 枚举
# 方波要求相邻项满足后者为前者的平方。枚举全部子序列在 $n≤ 10^5$ 下不可行；即便只检查有序链，若每次在数组中线性查找后继，仍会浪费有序性之外的结构。 注意到后继由 $x\mapsto x^2$ 唯一确定，只需判断平方是否仍在数组中。将 $nums$ 放入集合后，从每个起点反复平方即可得到该链长度。平方增长极快，链长仅为 $O(log log M)$，故总时间可接受。长度不超过 $1$ 时按题意记为 $-1$。 我们先用哈希表记录数组中的所有元素，然后枚举数组中的每个元素作为子序列的第一个元素，将该元素不断平方，并判断平方后的结果是否在哈希表中，如果在，则将平方后的结果作为下一个元素，继续判断，直到平方后的结果不在哈希表中，此时判断子序列的长度是否大于 $1$，如果是，则更新答案。
# 时间复杂度 O(n log log M)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2501.Longest%20Square%20Streak%20in%20an%20Array/README.md
class SolutionV1:
    def longestSquareStreak(self, nums: list[int]) -> int:
        s = set(nums)
        ans = -1
        for x in nums:
            t = 0
            while x in s:
                x *= x
                # 1. 样例 1 中的一步  t=0 → t=1。
                t += 1
            if t > 1:
                # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, t)
        return ans

# 解法 2 · 记忆化搜索
# 以 dfs(x * x) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 方法一从每个起点独立延伸，若两条链共享后缀（例如 $2,4,16$ 与 $4,16$），则会重复计算。 以 $dfs(x)$ 表示从 $x$ 出发的方波长度，转移为 $1+dfs(x^2)$，不在集合中则返回 $0$。记忆化后每个值只算一次，时间降为线性。答案取所有起点的最大值，不足 $2$ 则返回 $-1$。 与方法一类似，我们先用哈希表记录数组中的所有元素。然后设计一个函数 $dfs(x)$，表示以 $x$ 为第一个元素的方波的长度。那么答案就是 $max(dfs(x))$，其中 $x$ 为数组 $nums$ 中的元素。 函数 $dfs(x)$ 的计算过程如下： - 如果 $x$ 不在哈希表中，则返回 $0$。 - 否则，返回 $1 + dfs(x^2)$。 过程中我们可以使用记忆化搜索，即使用哈希表记录函数 $dfs(x)$ 的值，避免重复计算。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2501.Longest%20Square%20Streak%20in%20an%20Array/README.md
class SolutionV2:
    def longestSquareStreak(self, nums: list[int]) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(x: int) -> int:
            if x not in s:
                return 0
            return 1 + dfs(x * x)

        s = set(nums)
        ans = max(dfs(x) for x in s)
        return -1 if ans < 2 else ans

Solution = SolutionV1



# 解法 3 · 哈希表
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-square-streak-in-an-array.cpp
# Time:  O(nlogn)
# Space: O(n)

# hash table
class SolutionV3(object):
    def longestSquareStreak(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        sorted_nums = sorted(set(nums))
        squares = {x for x in sorted_nums if x%2 < 2}  # squared_num % 4 in [0, 1] 
        result = 0
        for x in sorted_nums:
            square, cnt = x**2, 1
            while square in squares:
                squares.remove(square)
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                square *= square
            # 2. result 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
            result = max(result, cnt)
        return result if result != 1 else -1


