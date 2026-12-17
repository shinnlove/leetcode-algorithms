# LeetCode 448 · 找到所有数组中消失的数字 / Find All Numbers Disappeared in an Array · Easy
# 配套笔记  ../LT_0448_数组与哈希_找到所有数组中消失的数字.md
# 值域为 1..n，可标记对应下标。
# 手算样例 1（参数列表 → 参考结果）  [[4,3,2,7,8,2,3,1]] → [5,6]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #384
# https://leetcode.cn/problems/find-all-numbers-disappeared-in-an-array/
# 数组或哈希表、原地修改、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0448.Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-numbers-disappeared-in-an-array.md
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

# 解法 1 · 数组或哈希表
# 值域为 $[1,n]$，缺的是集合差。哈希集合记录出现过的数，再扫一遍 $1..n$。线性时间，额外 $O(n)$ 空间。 进阶要求常数空间，这一解先保证正确。 我们可以使用数组或哈希表记录数组中的数字，然后遍历 `[1, n]` 区间内的数字，若数字不存在于数组或哈希表中，则说明数组中缺失该数字，将其添加到结果列表中。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0448.Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md
class SolutionV1:
    def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
        # 样例 1 中的一步  nums=[4,3,2,7,8,2,3,1] → s={1,2,3,4,7,8}。
        s = set(nums)
        return [x for x in range(1, len(nums) + 1) if x not in s]

# 解法 2 · 原地修改
# 方法一多用一个集合。值 $x$ 可以把下标 $|x|-1$ 标成负数表示「出现过」，最后仍为正的位置 $i$ 对应缺失的 $i+1$。取绝对值再标记，避免把已标记的值再当正下标。 我们可以遍历数组 $nums$，将 $|nums[i]|-1$ 位置的数字标记为负数，表示数组 $nums[i]$ 出现过。最后遍历数组 $nums$，若 $nums[i]$ 为正数，则说明数组中缺失 $i+1$，将其添加到结果列表中。 遍历结束后，返回结果列表即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0448.Find%20All%20Numbers%20Disappeared%20in%20an%20Array/README.md
class SolutionV2:
    def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
        for x in nums:
            i = abs(x) - 1
            if nums[i] > 0:
                nums[i] *= -1
        return [i + 1 for i in range(len(nums)) if nums[i] > 0]

# 解法 3 · 排序
# After sorting, we can use a two-pointer technique to find missing numbers. We iterate through numbers `1` to `n` and use a pointer to track our position in the sorted array. If the current number is not found at the pointer position, it must be missing.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-numbers-disappeared-in-an-array.md
class SolutionV3:
    def findDisappearedNumbers(self, nums: List[int]) -> List[int]:
        n = len(nums)
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()

        res = []
        idx = 0
        for num in range(1, n + 1):
            while idx < n and nums[idx] < num:
                idx += 1
            if idx == n or nums[idx] > num:
                res.append(num)
        return res

Solution = SolutionV1
