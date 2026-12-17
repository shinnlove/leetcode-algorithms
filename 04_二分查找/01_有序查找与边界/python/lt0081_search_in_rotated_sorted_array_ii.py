# LeetCode 81 · 搜索旋转排序数组 II / Search in Rotated Sorted Array II · Medium
# 配套笔记  ../LT_0081_二分查找_搜索旋转排序数组_II.md
# 重复值可能使有序半边无法判断，最坏退化为线性。
# 手算样例 1（参数列表 → 参考结果）  [[2,5,6,0,0,1,2],0] → true
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #331
# https://leetcode.cn/problems/search-in-rotated-sorted-array-ii/
# 二分查找、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0081.Search%20in%20Rotated%20Sorted%20Array%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-in-rotated-sorted-array-ii.md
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

# 解法 1 · 二分查找
# 线性扫描每个元素并与 $target$ 比较， $n ≤ 5000$ 可以接受，但题目希望尽量减少操作，且旋转后的数组两段各自有序。 普通二分依赖全程有序；本题用 $nums[mid]$ 与 $nums[r]$ 比较，即可判断哪一侧有序，再看 $target$ 是否落在有序段内。与「搜索旋转排序数组」的差别在于允许重复：当 $nums[mid] = nums[r]$ 时无法判断哪边有序，只能将 $r$ 减一。最坏情况下整段相等，时间退化为 $O(n)$，这是重复元素带来的代价。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n - 1$，其中 $n$ 为数组的长度。 每次在二分查找的过程中，我们会得到当前的中点 $mid = (l + r) / 2$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0081.Search%20in%20Rotated%20Sorted%20Array%20II/README.md
class SolutionV1:
    def search(self, nums: list[int], target: int) -> bool:
        n = len(nums)
        l, r = 0, n - 1
        while l < r:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r) >> 1
            if nums[mid] > nums[r]:
                if nums[l] <= target <= nums[mid]:
                    # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                    r = mid
                else:
                    # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    l = mid + 1
            elif nums[mid] < nums[r]:
                if nums[mid] < target <= nums[r]:
                    l = mid + 1
                else:
                    r = mid
            else:
                r -= 1
        return nums[l] == target

# 解法 2 · 枚举所有候选
# The simplest approach is to scan every element until we find the target. This ignores the sorted structure but guarantees correctness. Since we only need to know if the target exists, we return immediately upon finding it.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-in-rotated-sorted-array-ii.md
class SolutionV2:
    def search(self, nums: List[int], target: int) -> bool:
        return target in nums

Solution = SolutionV1
