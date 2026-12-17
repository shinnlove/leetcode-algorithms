# LeetCode 167 · 两数之和 II - 输入有序数组 / Two Sum II - Input Array Is Sorted · Medium
# 配套笔记  ../LT_0167_双指针_两数之和_II_-_输入有序数组.md
# 输入有序后用相向双指针省去哈希空间。
# 手算样例 1（参数列表 → 参考结果）  [[2,7,11,15],9] → [1,2]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #105
# https://leetcode.cn/problems/two-sum-ii-input-array-is-sorted/
# 二分查找、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0167.Two%20Sum%20II%20-%20Input%20Array%20Is%20Sorted/README.md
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
# 有序数组上的两数之和，下标从 $1$ 计，恰好一对答案。哈希表是 $O(n)$ 空间。对每个 $numbers[i]$ 在右侧二分 $target-numbers[i]$， $n≤ 3× 10^4$，时间 $O(n log n)$，空间 $O(1)$。 我们注意到数组按照非递减顺序排列，因此对于每个 $numbers[i]$，可以通过二分查找的方式找到 $target - numbers[i]$ 的位置，如果存在，那么返回 $[i + 1, j + 1]$ 即可。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组 numbers 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0167.Two%20Sum%20II%20-%20Input%20Array%20Is%20Sorted/README.md
class SolutionV1:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:
        n = len(numbers)
        for i in range(n - 1):
            # 样例 1 中的一步  target=9, numbers[0]=2, i=0 → x=7。
            x = target - numbers[i]
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(numbers, x, lo=i + 1)
            if j < n and numbers[j] == x:
                return [i + 1, j + 1]

# 解法 2 · 双指针
# 方法一每个左端点都要二分。两端指针相向：和偏小则左指针右移，偏大则右指针左移。有序性保证不会漏掉唯一解，时间降为 $O(n)$。 我们定义两个指针 $i$ 和 $j$，分别指向数组的第一个元素和最后一个元素。每次计算 $numbers[i] + numbers[j]$，如果和等于目标值，那么返回 $[i + 1, j + 1]$ 即可。如果和小于目标值，那么将 $i$ 右移一位，如果和大于目标值，那么将 $j$ 左移一位。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 numbers 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0167.Two%20Sum%20II%20-%20Input%20Array%20Is%20Sorted/README.md
class SolutionV2:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:
        i, j = 0, len(numbers) - 1
        # 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while i < j:
            x = numbers[i] + numbers[j]
            if x == target:
                return [i + 1, j + 1]
            if x < target:
                i += 1
            else:
                j -= 1

Solution = SolutionV1
