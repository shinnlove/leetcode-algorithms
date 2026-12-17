# LeetCode 665 · 非递减数列 / Non-decreasing Array · Medium
# 配套笔记  ../LT_0665_数组与哈希_非递减数列.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,3]] → true
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #948
# https://leetcode.cn/problems/non-decreasing-array/
# 两次遍历、贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0665.Non-decreasing%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-decreasing-array.md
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

# 解法 1 · 两次遍历
# 最多改一个数使数组非递减。出现两处下降则无解；一处下降时改左边或改右边都可能。 找到第一处 $a>b$，分别尝试把 $a$ 改成 $b$、把 $b$ 改成 $a$，再检查整段是否有序。没有下降则本身已合法。 在最多改变一个元素的情况下，若要将数组变成非递减数列，那么数组最多只能有一个位置，其左右两侧的元素不满足非递减数列的要求。也即数组中只会存在一个位置 $i$，使得 $nums[i] \gt nums[i+1]$。 因此，我们可以从左到右遍历数组，找到第一个不满足非递减数列要求的位置 $i$，然后将 $nums[i]$ 修改为 $nums[i+1]$ 或者将 $nums[i+1]$ 修改为 $nums[i]$，再判断修改后的数组是否满足非递减数列的要求。如果满足，则返回 `true`，否则返回 `false`。 遍历结束后，如果没有找到不满足非递减数列要求的位置，说明数组本身就是非递减数列，返回 `true`。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0665.Non-decreasing%20Array/README.md
class SolutionV1:
    def checkPossibility(self, nums: list[int]) -> bool:
        def is_sorted(nums: list[int]) -> bool:
            return all(a <= b for a, b in pairwise(nums))

        # 1. 样例 1 中的一步  nums=[4,2,3] → n=3。
        n = len(nums)
        for i in range(n - 1):
            a, b = nums[i], nums[i + 1]
            # 2. 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
            if a > b:
                nums[i] = b
                if is_sorted(nums):
                    return True
                nums[i] = nums[i + 1] = a
                return is_sorted(nums)
        return True

# 解法 2 · 贪心
# When we find a "violation" where `nums[i] > nums[i + 1]`, we need to fix it by modifying one element. The key insight is deciding which element to change. We have two options: decrease `nums[i]` to match `nums[i + 1]`, or increase `nums[i + 1]` to match `nums[i]`. The greedy choice is to prefer decreasing `nums[i]` when possible, because a smaller value is less likely to cause future violations. However, we can only do this…
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-decreasing-array.md
class SolutionV2:
    def checkPossibility(self, nums: list[int]) -> bool:
        changed = False

        for i in range(len(nums) - 1):
            if nums[i] <= nums[i + 1]:
                continue
            if changed:
                return False
            if i == 0 or nums[i + 1] >= nums[i - 1]:
                nums[i] = nums[i + 1]
            else:
                nums[i + 1] = nums[i]
            changed = True
        return True

Solution = SolutionV1
