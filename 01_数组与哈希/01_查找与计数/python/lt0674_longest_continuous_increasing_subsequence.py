# LeetCode 674 · 最长连续递增序列 / Longest Continuous Increasing Subsequence · Easy
# 配套笔记  ../LT_0674_数组与哈希_最长连续递增序列.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,5,4,7]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #760
# https://leetcode.cn/problems/longest-continuous-increasing-subsequence/
# 一次遍历、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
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

# 解法 1 · 一次遍历
# 连续递增子数组必须相邻，不必做一般 LIS。一次扫描即可。 用 $cnt$ 记当前段长度，相邻递增则加一并更新答案，否则重置为 $1$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
class SolutionV1:
    def findLengthOfLCIS(self, nums: list[int]) -> int:
        ans = cnt = 1
        for i, x in enumerate(nums[1:]):
            if nums[i] < x:
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                ans = max(ans, cnt)
            else:
                cnt = 1
        return ans

# 解法 2 · 双指针
# 计数扫描与双指针等价：外指针停在段首，内指针滑到段尾，长度 $j-i$，再把外指针跳到 $j$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
class SolutionV2:
    def findLengthOfLCIS(self, nums: list[int]) -> int:
        ans, n = 1, len(nums)
        i = 0
        while i < n:
            j = i + 1
            while j < n and nums[j - 1] < nums[j]:
                j += 1
            # ans 是滚动维护的历史最大值。新候选 j - i 不能改进时保留原值。
            ans = max(ans, j - i)
            i = j
        return ans

Solution = SolutionV1



# 解法 3 · 动态规划
# 直接使用dp作为到某个位置的最长连续子序列。所以，如果当前的值比前一个值大，那么dp应该是前面的一个位置的数值+1，否则当前的值应该是1。另外需要注意的是当输入是空的时候，应该返回0.
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/674.%20Longest%20Continuous%20Increasing%20Subsequence%20%E6%9C%80%E9%95%BF%E8%BF%9E%E7%BB%AD%E9%80%92%E5%A2%9E%E5%BA%8F%E5%88%97.md
class SolutionV3(object):
    def findLengthOfLCIS(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        if not nums: return 0
        N = len(nums)
        dp = [1] * N
        for i in range(1, N):
            if nums[i] > nums[i - 1]:
                dp[i] = dp[i - 1] + 1
        return max(dp)
