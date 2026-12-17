# LeetCode 875 · 爱吃香蕉的珂珂 / Koko Eating Bananas · Medium
# 配套笔记  ../LT_0875_二分查找_爱吃香蕉的珂珂.md
# 速度越大越容易按时吃完，求最小可行速度。
# 手算样例 1（参数列表 → 参考结果）  [[3,6,7,11],8] → 4
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #82
# https://leetcode.cn/problems/koko-eating-bananas/
# 二分查找、枚举所有候选、反向分配小时数，用堆降低当前最大速度
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0875.Koko%20Eating%20Bananas/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eating-bananas.md
# 本版依据题面独立实现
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

# 解法 1 · 二分查找
# 速度 $k$ 越大，耗时越少，要在 $h$ 小时内吃完的最小 $k$。 $h$ 与堆大小达 $10^9$，枚举 $k$ 不可行，但「能否在 $h$ 小时吃完」对 $k$ 单调。 在 $[1,max piles]$ 上二分，判定函数把每堆按 $k$ 向上取整后求和。第一个使判定为真的速度即答案。 我们注意到，如果珂珂能够以 $k$ 的速度在 $h$ 小时内吃完所有香蕉，那么她也可以以 $k' > k$ 的速度在 $h$ 小时内吃完所有香蕉。这存在着单调性，因此我们可以使用二分查找，找到最小的满足条件的 $k$。 我们定义二分查找的左边界 $l = 1$，右边界 $r = max(piles)$。每一次二分，我们取中间值 $mid = \frac{l + r}{2}$，然后计算以 $mid$ 的速度吃香蕉需要的时间 $s$。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 piles 的长度和最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0875.Koko%20Eating%20Bananas/README.md
class SolutionV1:
    def minEatingSpeed(self, piles: list[int], h: int) -> int:
        def check(k: int) -> bool:
            return sum((x + k - 1) // k for x in piles) <= h

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return 1 + bisect_left(range(1, max(piles) + 1), True, key=check)

# 解法 2 · 枚举所有候选
# We try every possible eating speed starting from `1`. For each speed, we simulate how many hours it would take to finish all piles. The first speed that finishes within `h` hours is the answer.
# 时间: O(m * n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eating-bananas.md
class SolutionV2:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        speed = 1
        while True:
            totalTime = 0
            for pile in piles:
                totalTime += math.ceil(pile / speed)

            # 边界自测  令 totalTime 恰好等于 h，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if totalTime <= h:
                return speed
            speed += 1
        return speed

# 解法 3 · 反向分配小时数，用堆降低当前最大速度
# 每堆先分 1 小时，其最低所需速度为 ceil(pile/hours)。只要当前最大值仍大于最优速度，就必须给某个超标堆追加小时。始终处理堆顶，直到预算用完或最大值已为 1。
# 初始建堆 O(n)，至多分配 h−n 个额外小时，O(n+(h−n)log(n+1)) 时间，O(n) 空间。h 很大时优先提交二分法。
# 本版依据题面独立实现
class SolutionV3:
    def minEatingSpeed(self,piles,h):
        heap=[(-p,p,1) for p in piles];heapify(heap)
        for _ in range(h-len(piles)):
            if heap[0][0]==-1: break
            _,p,t=heappop(heap);t+=1
            heappush(heap,(-((p+t-1)//t),p,t))
        return -heap[0][0]

Solution = SolutionV1
