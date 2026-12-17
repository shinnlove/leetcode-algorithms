# LeetCode 1642 · 可以到达的最远建筑 / Furthest Building You Can Reach · Medium
# 配套笔记  ../LT_1642_堆与TopK_可以到达的最远建筑.md
# 梯子留给最大的高度差，用堆重新分配。
# 手算样例 1（参数列表 → 参考结果）  [[4,2,7,6,9,14,12],5,1] → 4
# 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
# 09_堆与TopK / 04_堆辅助贪心 · 全局 #387
# https://leetcode.cn/problems/furthest-building-you-can-reach/
# 贪心 + 优先队列（小根堆）、二分查找 On Buildings、二分查找 On Buildings (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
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

# 解法 1 · 贪心 + 优先队列（小根堆）
# 只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 $n$ 与资源均可达较大规模，需要在线决定。 用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。 若全程砖都够，则到达最后一栋。 梯子最好用在高度差较大的地方，因此我们可以将所有的高度差存入优先队列中，每次取出最小的高度差，如果梯子不够用，则用砖块填补，如果砖块不够用，则返回当前位置。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 heights 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md
class SolutionV1:
    def furthestBuilding(self, heights: list[int], bricks: int, ladders: int) -> int:
        h = []
        for i, a in enumerate(heights[:-1]):
            # 1. 样例 1 中的一步  heights[1]=2, i=0 → b=2。
            b = heights[i + 1]
            d = b - a
            # 2. 边界自测  令 d 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if d > 0:
                heappush(h, d)
                if len(h) > ladders:
                    bricks -= heappop(h)
                    if bricks < 0:
                        return i
        return len(heights) - 1

# 解法 2 · 二分查找 On Buildings
# Instead of checking each building sequentially, we can use binary search to find the furthest reachable building. The key insight is that reachability is monotonic: if we can reach building `i`, we can also reach all buildings before it. This lets us binary search on the answer.
# 时间: O(n log ^ 2 n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
class SolutionV2:
    def furthestBuilding(self, heights: List[int], bricks: int, ladders: int) -> int:
        def canReach(mid):
            diffs = []
            for i in range(mid):
                if heights[i + 1] > heights[i]:
                    diffs.append(heights[i + 1] - heights[i])

            # 先使 diffs 有序，后面的二分才能根据中点判断整侧元素。
            diffs.sort()
            brickSum = 0
            for j in range(len(diffs) - ladders):
                brickSum += diffs[j]
                if brickSum > bricks:
                    return False

            return True

        l, r = ladders - 1, len(heights) - 1
        while l <= r:
            mid = (l + r) // 2
            if canReach(mid):
                l = mid + 1
            else:
                r = mid - 1

        return l - 1

# 解法 3 · 二分查找 On Buildings (优化)
# We can optimize the previous approach by pre-sorting all height differences once instead of sorting repeatedly for each binary search check. By storing differences with their indices and sorting them in descending order, we can efficiently determine for any target building which jumps to cover with ladders (the largest ones) and which to cover with bricks.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
class SolutionV3:
    def furthestBuilding(self, heights: List[int], bricks: int, ladders: int) -> int:
        diffs = []
        for i in range(1, len(heights)):
            if heights[i] > heights[i - 1]:
                diffs.append((heights[i] - heights[i - 1], i))

        diffs.sort(reverse=True)

        def canReach(index):
            useLadders = useBricks = 0
            for diff, i in diffs:
                # 边界自测  令 i 恰好等于 index，不会进入这一分支。若改变比较符号，最小反例是什么？
                if i > index:
                    continue

                if useLadders < ladders:
                    useLadders += 1
                else:
                    useBricks += diff
                    if useBricks > bricks:
                        return False
            return True

        l, r = 1, len(heights) - 1
        while l <= r:
            mid = (l + r) >> 1
            if canReach(mid):
                l = mid + 1
            else:
                r = mid - 1
        return l - 1

Solution = SolutionV1
