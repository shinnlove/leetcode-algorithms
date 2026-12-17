# LeetCode 456 · 132 模式 / 132 Pattern · Medium
# 配套笔记  ../LT_0456_栈与队列_132_模式.md
# 逆序扫描维护可能的中间值。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → false
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #407
# https://leetcode.cn/problems/132-pattern/
# 单调栈、离散化 + 树状数组、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0456.132%20Pattern/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/132-pattern.md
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
# 要找 $i<j<k$ 且 $nums[i]<nums[k]<nums[j]$。枚举三下标是 $O(n^3)$；枚举 $j$ 再左右扫描仍是 $O(n^2)$。 从右向左维护单调递减栈，并用 $vk$ 记录栈中弹出的、小于当前值的最大数，即目前最好的 $nums[k]$。当前值若小于 $vk$，它就可以当 $nums[i]$。 栈里是候选的 $nums[j]$（更大的峰）。先更新 $vk$ 再入栈，保证 $k$ 在 $j$ 右侧。 我们可以枚举从右往左枚举整数 $nums[i]$，并维护一个单调栈，栈中的元素从栈底到栈顶单调递减。维护一个变量 $vk$，表示 $nums[i]$ 右侧且小于 $nums[i]$ 的最大值。初始时， $vk$ 的值为 $-\infty$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0456.132%20Pattern/README.md
class SolutionV1:
    def find132pattern(self, nums: list[int]) -> bool:
        vk = -inf
        stk = []
        for x in nums[::-1]:
            if x < vk:
                return True
            # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and stk[-1] < x:
                vk = stk.pop()
            # 2. 样例 1 中的一步  x=4, stk=[] → stk=[4]。
            stk.append(x)
        return False

# 解法 2 · 离散化 + 树状数组
# 方法一线性，但依赖从右扫描的栈结构。也可以预处理左侧最小值，从右用树状数组查询「大于 $left[i]$ 且小于 $nums[i]$」是否出现过。 离散化后树状数组维护右侧已扫过的值。渐近多一个对数，实现成区间计数，不依赖单调栈。 我们可以用树状数组维护比某个数小的元素的个数，用一个数组 $left$ 记录 $nums[i]$ 左侧的最小值。 我们从右往左遍历数组，对于遍历到的每个元素 $nums[i]$，我们将 $nums[i]$ 离散化为一个整数 $x$，将 $left[i]$ 离散化为一个整数 $y$，如果此时 $x \gt y$，并且树状数组中存在比 $y$ 大但比 $x$ 小的元素，则说明存在满足 $nums[i] \lt nums[k] \lt nums[j]$ 的三元组，返回 `true`。否则，我们将 $nums[i]$ 的离散化结果 $x$ 更新到树状数组中。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0456.132%20Pattern/README.md
class BinaryIndexedTreeV2:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x):
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class SolutionV2:
    def find132pattern(self, nums: list[int]) -> bool:
        s = sorted(set(nums))
        n = len(nums)
        left = [inf] * (n + 1)
        for i, x in enumerate(nums):
            left[i + 1] = min(left[i], x)
        tree = BinaryIndexedTreeV2(len(s))
        for i in range(n - 1, -1, -1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            x = bisect_left(s, nums[i]) + 1
            # 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            y = bisect_left(s, left[i]) + 1
            if x > y and tree.query(x - 1) > tree.query(y):
                return True
            tree.update(x, 1)
        return False

# 解法 3 · 双指针
# We can achieve O(1) extra space by reusing the input array itself as a stack. The idea is the same as the optimal stack approach, but instead of using a separate stack, we use a pointer `stkTop` to track where our "stack" ends within the array. Elements from `stkTop` to `n-1` form our virtual stack. This works because as we iterate from right to left, we no longer need the original values at those positions.
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/132-pattern.md
class SolutionV3:
    def find132pattern(self, nums: List[int]) -> bool:
        n = len(nums)
        stkTop, k = n, float('-inf')

        for i in range(n - 1, -1, -1):
            # 边界自测  令 nums[i] 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
            if nums[i] < k:
                return True

            while stkTop < n and nums[i] > nums[stkTop]:
                k = nums[stkTop]
                stkTop += 1

            stkTop -= 1
            nums[stkTop] = nums[i]

        return False

Solution = SolutionV1
