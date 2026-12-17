# LeetCode 75 · 颜色分类 / Sort Colors · Medium
# 配套笔记  ../LT_0075_双指针_颜色分类.md
# 三路划分，一次扫描区分三种值。
# 手算样例 1（参数列表 → 参考结果）  [[2,0,2,1,1,0]] → [0,0,1,1,2,2]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #56
# https://leetcode.cn/problems/sort-colors/
# 荷兰国旗三路原地划分、统计三种颜色后回填、通用排序作为基线
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0075.Sort%20Colors/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-colors.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 荷兰国旗三路原地划分
# 统计 $0$、 $1$、 $2$ 的个数再覆写需要两趟扫描；直接排序也能得到结果， $n ≤ 300$ 时间足够。题目不允许使用库函数排序，进阶还要求一趟扫描且仅用常数额外空间。 数组中只有三个取值，需要划分成「全 $0$ / 全 $1$ / 全 $2$」三段。为此用 $i$、 $j$ 分别框住已经归位的 $0$ 与 $2$， $k$ 扫描未知区间。与 $2$ 交换时，换回来的元素尚未考察，因此 $k$ 不能前进；与 $0$ 交换时，换回来的元素来自已扫描区间，因此 $k$ 可以同步右移。一遍结束后三段自然有序。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。只需要遍历一遍数组即可。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0075.Sort%20Colors/README.md
class SolutionV1:
    def sortColors(self, nums: list[int]) -> None:
        i, j, k = -1, len(nums), 0
        # 1. 边界自测  令 k 恰好等于 j，不会进入循环体。若改变比较符号，最小反例是什么？
        while k < j:
            if nums[k] == 0:
                # 2. 样例 1 中的一步  i=0 → i=1。
                i += 1
                nums[i], nums[k] = nums[k], nums[i]
                k += 1
            elif nums[k] == 2:
                j -= 1
                nums[j], nums[k] = nums[k], nums[j]
            else:
                k += 1

# 解法 2 · 统计三种颜色后回填
# Since there are only three possible values (0, 1, 2), we can count how many times each appears in a single pass. Then we overwrite the array in a second pass, placing the correct number of 0s, followed by 1s, followed by 2s. This is a classic application of counting sort.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-colors.md
class SolutionV2:
    def sortColors(self, nums: List[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        count = [0] * 3
        for num in nums:
            # 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num] += 1

        index = 0
        for i in range(3):
            while count[i]:
                # 2. count 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[i] -= 1
                nums[index] = i
                index += 1

# 解法 3 · 通用排序作为基线
# The simplest approach is to use a standard sorting algorithm. Since the array only contains values 0, 1, and 2, sorting will naturally arrange them in the required order. While this works, it does not take advantage of the limited value range.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-colors.md
class SolutionV3:
    def sortColors(self, nums: List[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        # 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()

Solution = SolutionV1
