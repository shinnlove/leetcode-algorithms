# LeetCode 18 · 四数之和 / 4Sum · Medium
# 配套笔记  ../LT_0018_双指针_四数之和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,-1,0,-2,2],0] → [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #256
# https://leetcode.cn/problems/4sum/
# 排序 + 双指针、哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0018.4Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/4sum.md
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
# 四重循环枚举后再用集合去重，时间复杂度为 $O(n^4)$。 $n ≤ 200$，难以通过。固定前两个数之后，问题退化为两数之和，哈希表可以将内层降至线性，但去重较繁琐，也需要额外空间。 题目要求四元组不重复，并不限定原顺序。先将数组排序，重复元素会相邻，枚举 $i$、 $j$ 时跳过相同值即可；有序之后，剩下的两数之和可以用左右指针在线性时间内完成。因此排序后两层枚举前两个数，在右侧用双指针夹逼，时间降至 $O(n^3)$。 我们注意到，题目中要求找到不重复的四元组，那么我们可以先对数组进行排序，这样就可以方便地跳过重复的元素。 接下来，我们枚举四元组的前两个元素 $nums[i]$ 和 $nums[j]$，其中 $i \lt j$，在枚举的过程中，我们跳过重复的 $nums[i]$ 和 $nums[j]$。
# 时间复杂度 O(n^3)，空间复杂度 O(log n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0018.4Sum/README.md
class SolutionV1:
    def fourSum(self, nums: list[int], target: int) -> list[list[int]]:
        n = len(nums)
        ans = []
        if n < 4:
            return ans
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        for i in range(n - 3):
            if i and nums[i] == nums[i - 1]:
                continue
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n - 2):
                if j > i + 1 and nums[j] == nums[j - 1]:
                    continue
                k, l = j + 1, n - 1
                while k < l:
                    x = nums[i] + nums[j] + nums[k] + nums[l]
                    if x < target:
                        k += 1
                    elif x > target:
                        l -= 1
                    else:
                        # 3. 样例 1 中的一步  nums[0]=-2, i=0, nums[1]=-1 → ans=[[-2,-1,1,2]]。
                        ans.append([nums[i], nums[j], nums[k], nums[l]])
                        k, l = k + 1, l - 1
                        while k < l and nums[k] == nums[k - 1]:
                            k += 1
                        while k < l and nums[l] == nums[l + 1]:
                            l -= 1
        return ans

# 解法 2 · 哈希表
# We can reduce one loop by using a hash map. After sorting, we fix the first three elements with nested loops and use the hash map to check if the fourth element exists. The hash map stores the count of each number, and we decrement counts as we iterate to avoid using the same element twice. This reduces complexity from O(n^4) to O(n^3) while still handling duplicates by skipping consecutive equal elements.
# 时间: O(n ^ 3) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/4sum.md
class SolutionV2:
    def fourSum(self, nums: List[int], target: int) -> List[List[int]]:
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
            if i > 0 and nums[i] == nums[i - 1]:
                continue

            for j in range(i + 1, len(nums)):
                count[nums[j]] -= 1
                if j > i + 1 and nums[j] == nums[j - 1]:
                    continue

                for k in range(j + 1, len(nums)):
                    count[nums[k]] -= 1
                    if k > j + 1 and nums[k] == nums[k - 1]:
                        continue

                    fourth = target - (nums[i] + nums[j] + nums[k])
                    if count[fourth] > 0:
                        res.append([nums[i], nums[j], nums[k], fourth])

                for k in range(j + 1, len(nums)):
                    count[nums[k]] += 1

            for j in range(i + 1, len(nums)):
                count[nums[j]] += 1

        return res

# 解法 3 · 枚举所有候选
# The simplest approach is to try all possible combinations of four distinct elements and check if their sum equals the target. To avoid duplicate quadruplets, we first sort the array and use a set to store unique results. While this guarantees correctness, checking every combination of four elements is extremely slow for larger inputs.
# 时间: O(n ^ 4) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/4sum.md
class SolutionV3:
    def fourSum(self, nums: List[int], target: int) -> List[List[int]]:
        n = len(nums)
        # 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        res = set()

        for a in range(n):
            for b in range(a + 1, n):
                for c in range(b + 1, n):
                    for d in range(c + 1, n):
                        if nums[a] + nums[b] + nums[c] + nums[d] == target:
                            res.add((nums[a], nums[b], nums[c], nums[d]))
        return list(res)

Solution = SolutionV1
