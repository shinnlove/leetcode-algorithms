# LeetCode 15 · 三数之和 / 3Sum · Medium
# 配套笔记  ../LT_0015_双指针_三数之和.md
# 手算样例 1（参数列表 → 参考结果）  [[-1,0,1,2,-1,-4]] → [[-1,-1,2],[-1,0,1]]
# 自测  用 [-1,-1,0,1,2] 自测。允许两个不同位置都取 −1，但同一个三元组只输出一次。
# 02_双指针 / 01_相向与同向指针 · 全局 #14
# https://leetcode.cn/problems/3sum/
# 排序 + 双指针、哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0015.3Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/three-integer-sum.md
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

# 解法 1 · 排序 + 双指针
# 三重循环枚举后再用集合去重，时间复杂度为 $O(n^3)$。 $n ≤ 3000$，无法通过。固定一个数后，问题退化为两数之和，哈希表可以将时间降至 $O(n^2)$，但去重较繁琐，也需要额外空间。 题目并不要求三元组按原顺序返回。先将数组排序，重复元素会相邻，便于跳过；有序之后，两数之和可以用左右指针在线性时间内完成。若 $nums[i] > 0$，其后均为正数，三数之和不可能为 $0$，可以直接结束。因此排序后枚举第一个数，在右侧用双指针夹逼即可。 我们注意到，题目不要求我们按照顺序返回三元组，因此我们不妨先对数组进行排序，这样就可以方便地跳过重复的元素。 接下来，我们枚举三元组的第一个元素 $nums[i]$，其中 $0 ≤ i \lt n - 2$。
# 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0015.3Sum/README.md
class SolutionV1:
    def threeSum(self, nums: list[int]) -> list[list[int]]:
        # 1. 排序后相等的数聚在一起，剩余两数之和也随左右指针单调变化。
        nums.sort()
        n = len(nums)
        ans = []
        for i in range(n - 2):
            if nums[i] > 0:
                break
            if i and nums[i] == nums[i - 1]:
                continue
            j, k = i + 1, n - 1
            while j < k:
                x = nums[i] + nums[j] + nums[k]
                if x < 0:
                    j += 1
                elif x > 0:
                    k -= 1
                else:
                    ans.append([nums[i], nums[j], nums[k]])
                    j, k = j + 1, k - 1
                    # 2. 这个三元组已经写入，越过相等的端点才能避免重复输出。
                    while j < k and nums[j] == nums[j - 1]:
                        j += 1
                    while j < k and nums[k] == nums[k + 1]:
                        k -= 1
        return ans

# 解法 2 · 哈希表
# After sorting the array, we can fix two numbers and look for the third number that completes the triplet. To do this efficiently, we use a hash map that stores how many times each number appears. As we pick the first and second numbers, we temporarily reduce their counts in the map so we don't reuse them. Then we check whether the needed third value still exists in the map. Sorting also helps us skip duplicates easily so we…
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/three-integer-sum.md
class SolutionV2:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        count = defaultdict(int)
        for num in nums:
            # 2. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num] += 1

        res = []
        for i in range(len(nums)):
            # 3. count 以 nums[i] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            count[nums[i]] -= 1
            if i and nums[i] == nums[i - 1]:
                continue

            for j in range(i + 1, len(nums)):
                count[nums[j]] -= 1
                if j - 1 > i and nums[j] == nums[j - 1]:
                    continue
                target = -(nums[i] + nums[j])
                if count[target] > 0:
                    res.append([nums[i], nums[j], target])

            for j in range(i + 1, len(nums)):
                count[nums[j]] += 1
        return res

# 解法 3 · 枚举所有候选
# The brute-force approach simply tries every possible triplet. Since we check all combinations `(i, j, k)` with `i < j < k`, we are guaranteed to find all sets of three numbers that sum to zero. Sorting helps keep the triplets in order and makes it easier to avoid duplicates by storing them in a set.
# 时间: O(n ^ 3) 空间: O(m), plus the space used by the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/three-integer-sum.md
class SolutionV3:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        res = set()
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        for i in range(len(nums)):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, len(nums)):
                for k in range(j + 1, len(nums)):
                    if nums[i] + nums[j] + nums[k] == 0:
                        tmp = [nums[i], nums[j], nums[k]]
                        res.add(tuple(tmp))
        return [list(i) for i in res]

Solution = SolutionV1
