# LeetCode 189 · 轮转数组 / Rotate Array · Medium
# 配套笔记  ../LT_0189_双指针_轮转数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7],3] → [5,6,7,1,2,3,4]
# 自测  向右移动 k 步等价于移动 k 对 n 取余后的步数。先用 k=n 验证原序列不变。
# 02_双指针 / 01_相向与同向指针 · 全局 #34
# https://leetcode.cn/problems/rotate-array/
# 三次翻转、按置换环搬移、辅助数组按目标下标放置
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0189.Rotate%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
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

# 解法 1 · 三次翻转
# 右旋 $k$ 步。开新数组再拷回是 $O(n)$ 空间； $n≤ 10^5$，进阶要原地。右旋 $k$ 位等于「后 $k$ 个移到前面」。整体反转后，前 $k$ 与后 $n-k$ 再各自反转，三段翻转完成轮换，只交换元素。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0189.Rotate%20Array/README.md
class SolutionV1:
    def rotate(self, nums: list[int], k: int) -> None:
        def reverse(i: int, j: int):
            # 1. 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while i < j:
                nums[i], nums[j] = nums[j], nums[i]
                i, j = i + 1, j - 1

        n = len(nums)
        # 2. 样例 1 中的一步  k=3, n=7 → k=3。
        k %= n
        reverse(0, n - 1)
        reverse(0, k - 1)
        reverse(k, n - 1)

# 解法 2 · 按置换环搬移
# We can rotate in-place by following cycles. Starting from any position, we move the element to its destination, then move the displaced element to its destination, and so on until we return to the starting position. If the cycle doesn't cover all elements (which happens when `n` and `k` share a common divisor), we start a new cycle from the next position. This ensures every element is moved exactly once.
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
class SolutionV2:
    def rotate(self, nums: List[int], k: int) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        n = len(nums)
        k %= n
        count = start = 0

        while count < n:
            current = start
            prev = nums[start]
            while True:
                next_idx = (current + k) % n
                nums[next_idx], prev = prev, nums[next_idx]
                current = next_idx
                # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                count += 1

                if start == current:
                    break
            start += 1

# 解法 3 · 辅助数组按目标下标放置
# Instead of repeatedly shifting elements, we can directly compute the final position of each element. If an element is at index `i`, after rotation it will be at index `(i + k) % n`. By using a temporary array to store the rotated result, we can place each element in its correct position in a single pass, then copy everything back.
# 时间: O(n) 空间: O(n) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
class SolutionV3:
    def rotate(self, nums: List[int], k: int) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        n = len(nums)
        tmp = [0] * n
        for i in range(n):
            tmp[(i + k) % n] = nums[i]

        nums[:] = tmp

Solution = SolutionV1
