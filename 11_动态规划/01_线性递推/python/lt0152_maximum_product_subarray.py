# LeetCode 152 · 乘积最大子数组 / Maximum Product Subarray · Medium
# 配套笔记  ../LT_0152_动态规划_乘积最大子数组.md
# 负数会翻转大小关系，必须同时维护最大与最小乘积。
# 手算样例 1（参数列表 → 参考结果）  [[2,3,-2,4]] → 6
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #100
# https://leetcode.cn/problems/maximum-product-subarray/
# 动态规划、Prefix & 后缀、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0152.Maximum%20Product%20Subarray/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-product-subarray.md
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
# 最大子数组和可以用 Kadane，乘积则不同：负数会让最大变最小、最小变最大，零会切断。 $n≤ 2× 10^4$。同时维护以当前位置结尾的最大与最小乘积，新数乘上两者或单独成段，三者取最大/最小。答案是扫描过程中最大乘积的最大值。 我们定义两个变量 $f$ 和 $g$，其中 $f$ 表示以 $nums[i]$ 结尾的乘积最大子数组的乘积，而 $g$ 表示以 $nums[i]$ 结尾的乘积最小子数组的乘积。初始时 $f$ 和 $g$ 都等于 $nums[0]$。答案为所有 $f$ 中的最大值。 从 $i=1$ 开始，我们可以考虑将第 $i$ 个数 $nums[i]$ 添加到前面的乘积最大或者乘积最小的子数组乘积的后面，或者单独作为一个子数组乘积（即此时子数组长度只有 $1$）。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。我们只需要遍历数组一次即可求得答案。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0152.Maximum%20Product%20Subarray/README.md
class SolutionV1:
    def maxProduct(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums[0]=2 → ans=2, f=2, g=2。
        ans = f = g = nums[0]
        for x in nums[1:]:
            ff, gg = f, g
            f = max(x, ff * x, gg * x)
            g = min(x, ff * x, gg * x)
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f)
        return ans

# 解法 2 · Prefix & 后缀
# The key idea is that the maximum product subarray must appear as either: - a prefix product of some segment, or - a suffix product of some segment. Why this works: - Negative numbers flip signs. If a subarray has an even number of negatives, the full product is positive. - If it has an odd number of negatives, removing either: - the prefix up to the first negative, or - the suffix after the last negative will give the maxim…
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-product-subarray.md
class SolutionV2:
    def maxProduct(self, nums: List[int]) -> int:
        n, res = len(nums), nums[0]
        prefix = suffix = 0

        for i in range(n):
            prefix = nums[i] * (prefix or 1)
            suffix = nums[n - 1 - i] * (suffix or 1)
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, max(prefix, suffix))
        return res

# 解法 3 · 枚举所有候选
# A subarray product can change drastically because of: - Negative numbers → can flip max to min and vice-versa - Zero → resets the product In brute force, we: - Fix a starting index - Keep multiplying elements to the right - Track the maximum product seen This works because every possible contiguous subarray is explicitly evaluated.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-product-subarray.md
class SolutionV3:
    def maxProduct(self, nums: List[int]) -> int:
        res = nums[0]

        for i in range(len(nums)):
            cur = nums[i]
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, cur)
            for j in range(i + 1, len(nums)):
                cur *= nums[j]
                res = max(res, cur)

        return res

Solution = SolutionV1
