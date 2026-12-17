# LeetCode 26 · 删除有序数组中的重复项 / Remove Duplicates from Sorted Array · Easy
# 配套笔记  ../LT_0026_双指针_删除有序数组中的重复项.md
# 有序数组每种值最多保留一次。
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2]] → 2
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #119
# https://leetcode.cn/problems/remove-duplicates-from-sorted-array/
# 一次遍历、Sorted Set、双指针 - I
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0026.Remove%20Duplicates%20from%20Sorted%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array.md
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
# 数组已经按非递减排列，重复元素必然相邻。若另开哈希表记录已经出现过的值再写回数组，时间 $O(n)$。在 $n ≤ 3× 10^4$ 的数据范围下可以接受，但题目要求原地修改，额外的线性空间并不必要。 因此判断当前值是否该保留，只需看它是否等于已经写下的最后一个数，而不必全局查表。为此用 $k$ 同时充当写指针与去重后的长度：仅当尚未写下任何元素，或当前值与 $nums[k-1]$ 不同时，才覆盖到位置 $k$。一遍扫描，额外空间 $O(1)$。 我们用一个变量 $k$ 记录当前已经处理好的数组的长度，初始时 $k=0$，表示空数组。 然后我们从左到右遍历数组，对于遍历到的每个元素 $x$，如果 $k=0$ 或者 $x \neq nums[k-1]$，我们就将 $x$ 放到 $nums[k]$ 的位置，然后 $k$ 自增 $1$。否则， $x$ 与 $nums[k-1]$ 相同，我们直接跳过这个元素。继续遍历，直到遍历完整个数组。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0026.Remove%20Duplicates%20from%20Sorted%20Array/README.md
class SolutionV1:
    def removeDuplicates(self, nums: list[int]) -> int:
        k = 0
        for x in nums:
            if k == 0 or x != nums[k - 1]:
                # 样例 1 中的一步  k=0, x=1 → nums[0]=1。
                nums[k] = x
                k += 1
        return k

# 解法 2 · Sorted Set
# A set automatically removes duplicates, and a sorted set maintains order. We insert all elements into a sorted set, then copy the unique elements back to the original array. This approach is simple but uses extra space and doesn't take advantage of the array already being sorted.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array.md
class SolutionV2:
    def removeDuplicates(self, nums: list[int]) -> int:
        unique = sorted(set(nums))
        nums[:len(unique)] = unique
        return len(unique)

# 解法 3 · 双指针 - I
# Since the array is sorted, duplicates are adjacent. We use two pointers: one (`l`) marks where to place the next unique element, and another (`r`) scans through the array. When `r` finds a new value (different from what's at `l`), we copy it to position `l` and advance both pointers. This modifies the array in-place.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array.md
class SolutionV3:
    def removeDuplicates(self, nums: list[int]) -> int:
        n = len(nums)
        l = r = 0
        # 边界自测  令 r 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while r < n:
            nums[l] = nums[r]
            while r < n and nums[r] == nums[l]:
                r += 1
            l += 1
        return l

Solution = SolutionV1
