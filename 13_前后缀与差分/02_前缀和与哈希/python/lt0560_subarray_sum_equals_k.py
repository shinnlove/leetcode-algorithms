# LeetCode 560 · 和为 K 的子数组 / Subarray Sum Equals K · Medium
# 配套笔记  ../LT_0560_前后缀与差分_和为_K_的子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1],2] → 2
# 自测  子数组非空且可含负数。前缀和若多次出现，每个出现位置都可能提供一个有效起点。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #46
# https://leetcode.cn/problems/subarray-sum-equals-k/
# 哈希表 + 前缀和、哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0560.Subarray%20Sum%20Equals%20K/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sum-equals-k.md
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

# 解法 1 · 哈希表 + 前缀和
# 统计和为 $k$ 的子数组个数。枚举两端是 $O(n^2)$，在 $n ≤ 2 × 10^4$ 时偏紧。 若前缀和为 $s$，则需要此前有多少个前缀等于 $s-k$。哈希表统计已出现的前缀和次数，初值 $cnt[0]=1$ 表示空前缀。边走边查再更新，避免用到当前下标自己。 我们定义一个哈希表 $cnt$，用于存储数组 $nums$ 的前缀和出现的次数。初始时，我们将 $cnt[0]$ 的值设为 $1$，表示前缀和 $0$ 出现了一次。 我们遍历数组 $nums$，计算前缀和 $s$，然后将 $cnt[s - k]$ 的值累加到答案中，并将 $cnt[s]$ 的值增加 $1$。 遍历结束后，我们返回答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0560.Subarray%20Sum%20Equals%20K/README.md
class SolutionV1:
    def subarraySum(self, nums: list[int], k: int) -> int:
        cnt = Counter({0: 1})
        ans = s = 0
        for x in nums:
            # 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            ans += cnt[s - k]
            # 2. cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s] += 1
        return ans

# 解法 2 · 哈希表
# The key insight is that if `prefixSum[j] - prefixSum[i] = k`, then the subarray from index `i+1` to `j` has sum `k`. This transforms the problem: for each position, we want to count how many earlier positions have a prefix sum equal to `currentPrefixSum - k`. A hash map lets us track prefix sum frequencies as we iterate, giving O(1) lookups.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sum-equals-k.md
class SolutionV2:
    def subarraySum(self, nums: List[int], k: int) -> int:
        res = curSum = 0
        prefixSums = { 0 : 1 }

        for num in nums:
            curSum += num
            diff = curSum - k

            res += prefixSums.get(diff, 0)
            prefixSums[curSum] = 1 + prefixSums.get(curSum, 0)

        return res

# 解法 3 · 枚举所有候选
# The simplest approach is to consider every possible subarray and check if its sum equals `k`. For each starting index, we extend the subarray element by element, maintaining a running sum. Whenever the sum equals `k`, we count it.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-sum-equals-k.md
class SolutionV3:
    def subarraySum(self, nums: List[int], k: int) -> int:
        res = 0
        for i in range(len(nums)):
            sum = 0
            for j in range(i, len(nums)):
                # 1. 本轮对 sum 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += nums[j]
                if sum == k:
                    # 2. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += 1
        return res

Solution = SolutionV1
