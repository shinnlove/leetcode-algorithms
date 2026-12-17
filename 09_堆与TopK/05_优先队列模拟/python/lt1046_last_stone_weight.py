# LeetCode 1046 · 最后一块石头的重量 / Last Stone Weight · Easy
# 配套笔记  ../LT_1046_堆与TopK_最后一块石头的重量.md
# 每轮取最大两块石头再放回差值。
# 手算样例 1（参数列表 → 参考结果）  [[2,7,4,1,8,1]] → 1
# 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
# 09_堆与TopK / 05_优先队列模拟 · 全局 #438
# https://leetcode.cn/problems/last-stone-weight/
# 优先队列（大根堆）、排序、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1046.Last%20Stone%20Weight/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md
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

# 解法 1 · 优先队列（大根堆）
# 每次取最重的两块相撞， $n$ 不大但若每次扫描找最大则重复比较。优先队列能在对数时间内取出当前最大。 把所有重量取负后放入小根堆以模拟大根堆。弹出两个值 $y≥ x$，若不等则把 $y-x$ 压回，直到不足两块。 堆空返回 $0$，否则返回堆顶的相反数。 我们将数组 `stones` 所有元素放入大根堆，然后执行循环操作，每次弹出两个元素 $y$ 和 $x$，如果 $x \neq y$，将 $y - x$ 放入大根堆。当堆元素个数小于 $2$ 时，退出循环。 最后如果存在堆顶元素，则将其返回，否则返回 $0$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 stones 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1046.Last%20Stone%20Weight/README.md
class SolutionV1:
    def lastStoneWeight(self, stones: list[int]) -> int:
        # 样例 1 中的一步  stones=[2,7,4,1,8,1] → h=[-2,-7,-4,-1,-8,-1]。
        h = [-x for x in stones]
        heapify(h)
        while len(h) > 1:
            y, x = -heappop(h), -heappop(h)
            if x != y:
                heappush(h, x - y)
        return 0 if not h else -h[0]

# 解法 2 · 排序
# You always need to smash the two heaviest stones together. A simple way to ensure this is: 1. Sort the list of stones so the heaviest stones are at the end. 2. Remove the last two stones (the largest values). 3. Smash them: - If they are equal → both disappear. - If they are different → the difference becomes a new stone. 4. Insert the new stone (if any) back into the list. 5. Repeat until at most one stone remains. Sorting…
# 时间: O(n ^ 2 log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md
class SolutionV2:
    def lastStoneWeight(self, stones: List[int]) -> int:

        while len(stones) > 1:
            # 直接重排 stones 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            stones.sort()
            cur = stones.pop() - stones.pop()
            if cur:
                stones.append(cur)

        return stones[0] if stones else 0

# 解法 3 · 二分查找
# We always smash the two heaviest stones. If we keep the stones in sorted order, the two heaviest are at the end of the array, so we can pick them easily. After smashing: - We remove the two heaviest stones. - If they are different, their difference becomes a new stone. - To keep the array sorted, we need to insert this new stone at the correct position. Instead of scanning linearly to find the position, we use binary search…
# 时间: O(n ^ 2) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md
class SolutionV3:
    def lastStoneWeight(self, stones: List[int]) -> int:
        # 先使 stones 有序，后面的二分才能根据中点判断整侧元素。
        stones.sort()
        n = len(stones)

        while n > 1:
            cur = stones.pop() - stones.pop()
            n -= 2
            if cur > 0:
                l, r = 0, n
                while l < r:
                    mid = (l + r) // 2
                    if stones[mid] < cur:
                        l = mid + 1
                    else:
                        r = mid
                pos = l
                n += 1
                stones.append(0)
                for i in range(n - 1, pos, -1):
                    stones[i] = stones[i - 1]
                stones[pos] = cur

        return stones[0] if n > 0 else 0

Solution = SolutionV1
