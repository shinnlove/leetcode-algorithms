# LeetCode 1343 · 大小为 K 且平均值大于等于阈值的子数组数目 / Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold · Medium
# 配套笔记  ../LT_1343_滑动窗口_大小为_K_且平均值大于等于阈值的子数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,2,2,5,5,5,8],3,4] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #817
# https://leetcode.cn/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/
# 滑动窗口、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1343.Number%20of%20Sub-arrays%20of%20Size%20K%20and%20Average%20Greater%20than%20or%20Equal%20to%20Threshold/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold.md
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

# 解法 1 · 滑动窗口
# 定长 $k$ 的子数组平均数 $≥ threshold$。 $n ≤ 10^5$，不可每次重算窗口。平均数比较等价于窗口和与 $k × threshold$ 比较。维护长为 $k$ 的滑动和，右进左出，线性统计达标窗口。 不妨将 $threshold$ 乘以 $k$，这样我们就可以直接比较窗口内的和与 $threshold$ 的大小关系。 我们维护一个长度为 $k$ 的滑动窗口，每次计算窗口内的和 $s$，如果 $s$ 大于等于 $threshold$，则答案加一。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1343.Number%20of%20Sub-arrays%20of%20Size%20K%20and%20Average%20Greater%20than%20or%20Equal%20to%20Threshold/README.md
class SolutionV1:
    def numOfSubarrays(self, arr: list[int], k: int, threshold: int) -> int:
        # 1. 样例 1 中的一步  threshold=4, k=3 → threshold=12。
        threshold *= k
        s = sum(arr[:k])
        ans = int(s >= threshold)
        for i in range(k, len(arr)):
            # 2. 本轮对 s 的贡献是 arr[i] - arr[i - k]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += arr[i] - arr[i - k]
            ans += int(s >= threshold)
        return ans

# 解法 2 · 枚举所有候选
# For each valid starting position of a subarray of size `k`, we compute the sum of all elements in that window and check if the average meets the threshold. This approach recalculates the sum from scratch for every window.
# 时间: O(n * k) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold.md
class SolutionV2:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        res = 0
        l = 0

        for r in range(k - 1, len(arr)):
            sum_ = 0
            for i in range(l, r + 1):
                sum_ += arr[i]

            if sum_ / k >= threshold:
                # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1
            l += 1

        return res

Solution = SolutionV1



# 解法 3 · 前缀和
# Instead of recalculating sums from scratch, we precompute prefix sums. The sum of any subarray from index `l` to `r` becomes a simple subtraction: `prefix[r+1] - prefix[l]`. This trades memory for faster subarray sum queries.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold.md
class SolutionV3:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        prefix_sum = [0] * (len(arr) + 1)
        for i in range(len(arr)):
            prefix_sum[i + 1] += prefix_sum[i] + arr[i]

        res = l = 0
        for r in range(k - 1, len(arr)):
            sum_ = prefix_sum[r + 1] - prefix_sum[l]
            if sum_ / k >= threshold:
                # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1
            l += 1

        return res
