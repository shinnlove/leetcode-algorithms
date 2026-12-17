# LeetCode 496 · 下一个更大元素 I / Next Greater Element I · Easy
# 配套笔记  ../LT_0496_栈与队列_下一个更大元素_I.md
# 预处理每个元素右侧第一个更大值。
# 手算样例 1（参数列表 → 参考结果）  [[4,1,2],[1,3,4,2]] → [-1,3,-1]
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #199
# https://leetcode.cn/problems/next-greater-element-i/
# 单调栈、哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0496.Next%20Greater%20Element%20I/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-greater-element-i.md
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

# 解法 1 · 单调栈
# $nums1$ 是 $nums2$ 的子集，求各自在 $nums2$ 中下一个更大元。对每个 $nums1$ 的值在 $nums2$ 里向右扫是 $O(nm)$。 从右向左扫 $nums2$，维护单调递减栈：弹出所有更小的栈顶后，栈顶就是当前值的下一个更大元，记入哈希表。再按 $nums1$ 查表。 栈里从顶到底递增（右到左扫时保持递减栈），每个元素入出栈一次。先处理 $nums2$ 再回答 $nums1$，避免重复扫描。 我们可以从右往左遍历数组 $nums2$，维护一个从栈顶到栈底单调递增的栈 $stk$，并且用哈希表 $d$ 记录每个元素的下一个更大元素。 遍历到元素 $x$ 时，如果栈不为空且栈顶元素小于 $x$，我们就不断弹出栈顶元素，直到栈为空或者栈顶元素大于等于 $x$。此时，如果栈不为空，栈顶元素就是 $x$ 的下一个更大元素，否则 $x$ 没有下一个更大元素。 最后我们遍历数组 $nums1$，根据哈希表 $d$ 得到答案。
# 时间复杂度 O(m + n)，空间复杂度 O(n)。其中 m 和 n 分别为数组 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0496.Next%20Greater%20Element%20I/README.md
class SolutionV1:
    def nextGreaterElement(self, nums1: list[int], nums2: list[int]) -> list[int]:
        stk = []
        d = {}
        for x in nums2[::-1]:
            # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and stk[-1] < x:
                stk.pop()
            if stk:
                d[x] = stk[-1]
            # 2. 样例 1 中的一步  x=2, stk=[] → stk=[2]。
            stk.append(x)
        return [d.get(x, -1) for x in nums1]

# 解法 2 · 哈希表
# Instead of scanning from the end each time, we can iterate through `nums2` from left to right. For each element that appears in `nums1`, we look ahead to find the next greater element. A hash map stores the index of each `nums1` element, so we can quickly check if a number from `nums2` is one we care about. This is still O(m \* n) in the worst case, but we skip elements not in `nums1`.
# 时间: O(m * n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-greater-element-i.md
class SolutionV2:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        nums1Idx = {num : i for i, num in enumerate(nums1)}
        res = [-1] * len(nums1)

        for i in range(len(nums2)):
            if nums2[i] not in nums1Idx:
                continue
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, len(nums2)):
                if nums2[j] > nums2[i]:
                    idx = nums1Idx[nums2[i]]
                    res[idx] = nums2[j]
                    break
        return res

# 解法 3 · 枚举所有候选
# For each element in `nums1`, we need to find it in `nums2` and then look for the first larger element to its right. The simplest approach scans `nums2` from right to left: track the largest element seen so far that is greater than our target. When we hit the target element, we have our answer. This works but is inefficient since we repeat the scan for every element in `nums1`.
# 时间: O(m * n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-greater-element-i.md
class SolutionV3:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        n = len(nums2)
        res = []
        for num in nums1:
            nextGreater = -1
            for i in range(n - 1, -1, -1):
                # 边界自测  令 nums2[i] 恰好等于 num，不会进入这一分支。若改变比较符号，最小反例是什么？
                if nums2[i] > num:
                    nextGreater = nums2[i]
                elif nums2[i] == num:
                    break
            res.append(nextGreater)
        return res

Solution = SolutionV1
