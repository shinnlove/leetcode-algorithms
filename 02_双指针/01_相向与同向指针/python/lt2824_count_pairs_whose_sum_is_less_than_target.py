# LeetCode 2824 · 统计和小于目标的下标对数目 / Count Pairs Whose Sum is Less than Target · Easy
# 配套笔记  ../LT_2824_双指针_统计和小于目标的下标对数目.md
# 手算样例 1（参数列表 → 参考结果）  [[-1,1,2,3,1],2] → 3
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #588
# https://leetcode.cn/problems/count-pairs-whose-sum-is-less-than-target/
# 排序 + 二分查找、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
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

# 解法 1 · 排序 + 二分查找
# $n$ 不大时两重循环亦可，但排序后对每个右端点 $j$ 二分查找满足 $nums[i]+nums[j]<target$ 的 $i$ 的个数，可将比较化为有序前缀上的下界查询。 我们先对数组 $nums$ 进行排序，然后枚举 $j$，在 $[0, j)$ 的范围内使用二分查找第一个大于等于 $target - nums[j]$ 的下标 $i$，那么 $[0, i)$ 的范围内的所有下标 $k$ 都满足条件，因此答案增加 $i$。 遍历结束后，我们返回答案。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
class SolutionV1:
    def countPairs(self, nums: list[int], target: int) -> int:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        ans = 0
        for j, x in enumerate(nums):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            i = bisect_left(nums, target - x, hi=j)
            # 2. 本轮对 ans 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += i
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
class SolutionV2:
  def countPairs(self, nums: list[int], target: int) -> int:
    return sum(nums[i] + nums[j] < target
               for i in range(len(nums))
               # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
               for j in range(i + 1, len(nums)))

Solution = SolutionV1



# 解法 3 · 排序, 双指针
# 时间 O(nlogn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-whose-sum-is-less-than-target.cpp
# Time:  O(nlogn)
# Space: O(1)

# sort, two pointers
class SolutionV3(object):
    def countPairs(self, nums, target):
        """
        :type nums: List[int]
        :type target: int
        :rtype: int
        """
        # 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        result = 0
        left, right = 0, len(nums)-1
        while left < right:
            if nums[left]+nums[right] < target:
                result += right-left
                left += 1
            else:
                right -= 1
        return result
