# LeetCode 805 · 数组的均值分割 / Split Array With Same Average · Hard
# 配套笔记  ../LT_0805_位运算_数组的均值分割.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8]] → true
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1553
# https://leetcode.cn/problems/split-array-with-same-average/
# 折半查找 + 二进制枚举、回溯、记忆化 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0805.Split%20Array%20With%20Same%20Average/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-with-same-average.md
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

# 解法 1 · 折半查找 + 二进制枚举
# 将数组分成两个非空子集且平均值相等，等价于存在大小为 $k$ 的子集其和为 $k· avg$。 $n≤ 30$ 时 $2^n$ 枚举偏慢，但折半后每半约 $15$ 个数，二进制枚举可接受。 先把每个数变为 $n· a_i-S$，则目标转化为「存在非空真子集其和为 $0$」。左半子集和放入集合，右半枚举时若自身为 $0$ 或相反数已在左半出现（且不是全集对全集），即可判定。
# 数组 nums 的长度范围为 [1, 30]，如果我们使用暴力枚举子数组的方法，时间复杂度为 O(2^n)，会超时。我们可以使用折半查找的方法，将时间复杂度降低到 O(2^{n/2})。 时间复杂度 O(n 2^{\frac{n}{2}})，空间复杂度 O(2^{\frac{n}{2}})。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0805.Split%20Array%20With%20Same%20Average/README.md
class SolutionV1:
    def splitArraySameAverage(self, nums: list[int]) -> bool:
        n = len(nums)
        if n == 1:
            return False
        # 1. 样例 1 中的一步  nums=[1,2,3,4,5,6,7,8] → s=36。
        s = sum(nums)
        for i, v in enumerate(nums):
            nums[i] = v * n - s
        m = n >> 1
        vis = set()
        for i in range(1, 1 << m):
            # 2. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
            t = sum(v for j, v in enumerate(nums[:m]) if i >> j & 1)
            if t == 0:
                return True
            vis.add(t)
        for i in range(1, 1 << (n - m)):
            t = sum(v for j, v in enumerate(nums[m:]) if i >> j & 1)
            if t == 0 or (i != (1 << (n - m)) - 1 and -t in vis):
                return True
        return False

# 解法 2 · 回溯
# We need to check if we can partition the array into two non-empty groups with equal averages. The naive approach is to try all possible ways to assign each element to group A or group B. For each complete assignment, we verify if both groups are non-empty and have the same average. Two groups have equal averages when `sum(A) * len(B) == sum(B) * len(A)`.
# 时间: O(n * 2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-with-same-average.md
class SolutionV2:
    def splitArraySameAverage(self, nums: List[int]) -> bool:
        def backtrack(i, A, B):
            if i == len(nums):
                if not A or not B:
                    return False
                return sum(A) * len(B) == sum(B) * len(A)

            A.append(nums[i])
            if backtrack(i + 1, A, B):
                return True
            B.append(nums[i])
            A.pop()
            res = backtrack(i + 1, A, B)
            B.pop()
            return res

        return backtrack(0, [], [])

# 解法 3 · 记忆化 (优化)
# 以 dfs(i, a, s) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# For two groups to have the same average as the whole array, we need: `sum(A) / len(A) = total / n`. This means `sum(A) = len(A) * total / n`. We only need to find a subset `A` of size `a` (where `1 <= a <= n/2`) with sum exactly `a * total / n`. This sum must be an integer, so we only check sizes where `a * total` is divisible by `n`.
# 时间: O(n ^ 2 * s) 空间: O(n ^ 2 * s)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-with-same-average.md
class SolutionV3:
    def splitArraySameAverage(self, nums: List[int]) -> bool:
        n, total = len(nums), sum(nums)
        # len(A) = a, len(B) = b, let a <= b
        # avg(A) = avg(B)
        # sum(A) / a = sum(B) / b = sum(nums) / n
        # sum(A) / a = avg => sum(A) = a * avg
        # sum(A) = a * sum(nums) / n
        # Find if any subset exists with a * sum(nums) / n
        # a is in the range [1, (n//2)]

        memo = {}
        def dfs(i, a, s):
            if (i, a, s) in memo:
                return memo[(i, a, s)]
            if a == 0:
                return s == 0
            if i == n or a < 0:
                return False
            memo[(i, a, s)] = dfs(i + 1, a, s) or dfs(i + 1, a - 1, s - nums[i])
            return memo[(i, a, s)]

        for a in range(1, n // 2 + 1):
            if total * a % n == 0:
                if dfs(0, a, total * a // n):
                    return True

        return False

Solution = SolutionV1
