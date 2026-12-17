# LeetCode 973 · 最接近原点的 K 个点 / K Closest Points to Origin · Medium
# 配套笔记  ../LT_0973_堆与TopK_最接近原点的_K_个点.md
# 按平方距离选 K 个点，不必开根号。
# 手算样例 1（参数列表 → 参考结果）  [[[1,3],[-2,2]],1] → [[-2,2]]
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #363
# https://leetcode.cn/problems/k-closest-points-to-origin/
# 自定义排序、优先队列（大根堆）、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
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

# 解法 1 · 自定义排序
# 求距原点最近的 $k$ 个点。按欧氏距离排序后取前 $k$ 个即可， $n≤ 10^4$ 时 $O(n log n)$ 可接受。 我们将所有点按照与原点的距离从小到大排序，然后取前 $k$ 个点即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
class SolutionV1:
    def kClosest(self, points: list[list[int]], k: int) -> list[list[int]]:
        # 样例 1 中的一步  points=[[1,3],[-2,2]] → points=[[-2,2],[1,3]]。
        points.sort(key=lambda p: hypot(p[0], p[1]))
        return points[:k]

# 解法 2 · 优先队列（大根堆）
# 全排序多做了后面 $n-k$ 个点的顺序。用大小为 $k$ 的大根堆只保留当前最近的 $k$ 个，时间 $O(n log k)$。 我们可以使用一个优先队列（大根堆）来维护距离原点最近的 $k$ 个点。
# 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
class SolutionV2:
    def kClosest(self, points: list[list[int]], k: int) -> list[list[int]]:
        max_q = []
        for i, (x, y) in enumerate(points):
            dist = math.hypot(x, y)
            heappush(max_q, (-dist, i))
            if len(max_q) > k:
                heappop(max_q)
        return [points[i] for _, i in max_q]

# 解法 3 · 二分查找
# 堆仍有对数因子。距离越大则点数单调不减，可二分距离阈值，统计不超过该距离的点数是否达到 $k$，再收集所有距离 $≤$ 临界值的点。 我们注意到，随着距离的增大，点的数量是递增的。这存在一个临界值，使得在这个值之前的点的数量小于等于 $k$，而在这个值之后的点的数量大于 $k$。 因此，我们可以使用二分查找，枚举距离。每一次二分查找，我们统计出距离小于等于当前距离的点的数量，如果数量大于等于 $k$，则说明临界值在左侧，我们令右边界等于当前距离；否则，临界值在右侧，我们令左边界等于当前距禽加一。 二分查找结束后，我们只需要返回距离小于等于左边界的点即可。
# 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 为数组 points 的长度，而 M 为距离的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
class SolutionV3:
    def kClosest(self, points: list[list[int]], k: int) -> list[list[int]]:
        dist = [x * x + y * y for x, y in points]
        l, r = 0, max(dist)
        # 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while l < r:
            mid = (l + r) >> 1
            cnt = sum(d <= mid for d in dist)
            if cnt >= k:
                r = mid
            else:
                l = mid + 1
        return [points[i] for i, d in enumerate(dist) if d <= l]

Solution = SolutionV1
