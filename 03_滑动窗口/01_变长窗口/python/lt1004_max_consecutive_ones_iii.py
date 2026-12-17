# LeetCode 1004 · 最大连续1的个数 III / Max Consecutive Ones III · Medium
# 配套笔记  ../LT_1004_滑动窗口_最大连续1的个数_III.md
# 窗口内最多 K 个零。
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1,0,0,0,1,1,1,1,0],2] → 6
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #97
# https://leetcode.cn/problems/max-consecutive-ones-iii/
# 滑动窗口、二分查找 + 前缀和、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1004.Max%20Consecutive%20Ones%20III/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-iii.md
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
# 枚举所有子数组并统计其中 $0$ 的个数需要 $O(n^2)$，而 $n≤ 10^5$，不可行。所求是「至多翻转 $k$ 个 $0$」后最长的连续 $1$，等价于最长且含 $0$ 不超过 $k$ 个的窗口。 窗口右端每前进一步，若零的个数超过 $k$，则左端也必须前进以恢复可行性。题目只要最长长度，窗口只需单调变长，左端每次至多移动一格，不必缩到合法后再继续。 用 $l$ 与 $cnt$ 维护当前窗口：右端扫过每个位置，超限则丢掉左端的一个位置。结束时 $n-l$ 即为最大可行窗口长度。 我们可以遍历数组，用一个变量 $cnt$ 记录当前窗口中 0 的个数，当 $cnt > k$ 时，我们将窗口的左边界右移一位。 遍历结束后，窗口的长度即为最大连续 1 的个数。 注意，在上述过程中，我们不需要循环将窗口的左边界右移，而是直接将左边界右移一位，这是因为，题目求的是最大连续 1 的个数，因此，窗口的长度只会增加，不会减少，所以我们不需要循环右移左边界。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1004.Max%20Consecutive%20Ones%20III/README.md
class SolutionV1:
    def longestOnes(self, nums: list[int], k: int) -> int:
        l = cnt = 0
        for x in nums:
            cnt += x ^ 1
            # 1. 边界自测  令 cnt 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
            if cnt > k:
                cnt -= nums[l] ^ 1
                # 2. 样例 1 中的一步  l=1 → l=2。
                l += 1
        return len(nums) - l

# 解法 2 · 二分查找 + 前缀和
# We can precompute a prefix sum array that counts zeros up to each index. For any subarray from `l` to `r`, the number of zeros is simply `prefix[r + 1] - prefix[l]`. This allows us to quickly check if a window is valid (contains at most `k` zeros). For each starting position, we binary search for the farthest ending position where the zero count stays within the limit. This avoids the linear scan of the brute force approach.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-iii.md
class SolutionV2:
    def longestOnes(self, nums: List[int], k: int) -> int:
        prefix = [0]
        for num in nums:
            prefix.append(prefix[-1] + (1 if num == 0 else 0))

        res = 0
        for l in range(len(nums)):
            low, high = l, len(nums)
            while low < high:
                mid = (low + high) // 2
                if prefix[mid + 1] - prefix[l] <= k:
                    low = mid + 1
                else:
                    high = mid
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, low - l)
        return res

# 解法 3 · 枚举所有候选
# The most straightforward approach is to check every possible starting position and see how far we can extend while flipping at most `k` zeros. For each starting index, we move forward and count zeros. Once the count exceeds `k`, we stop and record the window length. This method explores all contiguous subarrays but performs redundant work by rescanning overlapping regions.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-consecutive-ones-iii.md
class SolutionV3:
    def longestOnes(self, nums: List[int], k: int) -> int:
        res = 0
        for l in range(len(nums)):
            cnt, r = 0, l
            while r < len(nums):
                if nums[r] == 0:
                    if cnt == k:
                        break
                    # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                r += 1
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, r - l)
        return res

Solution = SolutionV1
