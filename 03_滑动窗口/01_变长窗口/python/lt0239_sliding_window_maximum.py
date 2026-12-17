# LeetCode 239 · 滑动窗口最大值 / Sliding Window Maximum · Hard
# 配套笔记  ../LT_0239_滑动窗口_滑动窗口最大值.md
# 窗口向右移动时删除过期下标，队尾淘汰不可能再成为最大值的元素。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,-1,-3,5,3,6,7],3] → [3,3,5,5,6,7]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #79
# https://leetcode.cn/problems/sliding-window-maximum/
# 优先队列（大根堆）、单调队列、线段树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0239.Sliding%20Window%20Maximum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-maximum.md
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
# 每个窗口内再扫一遍求最大，总时间为 $O(nk)$。大根堆可在对数时间内给出当前最大，过期下标在堆顶时再弹出。 先放入前 $k-1$ 个，随后每纳入一个新元素并清理过期堆顶，堆顶即为该窗口最大值。 我们可以使用优先队列（大根堆）来维护滑动窗口中的最大值。 先将前 $k-1$ 个元素加入优先队列，接下来从第 $k$ 个元素开始，将新元素加入优先队列，同时判断堆顶元素是否滑出窗口，如果滑出窗口则将堆顶元素弹出。然后我们将堆顶元素加入结果数组。
# 最坏时间 O(n log n)，辅助空间 O(n)。仅删除过期堆顶，严格递增时较小的过期元素会留在堆中。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0239.Sliding%20Window%20Maximum/README.md
class SolutionV1:
    def maxSlidingWindow(self, nums: list[int], k: int) -> list[int]:
        q = [(-v, i) for i, v in enumerate(nums[: k - 1])]
        # 样例 1 中的一步  q=[(-1,0),(-3,1)] → q=[(-3,1),(-1,0)]。
        heapify(q)
        ans = []
        for i in range(k - 1, len(nums)):
            heappush(q, (-nums[i], i))
            while q[0][1] <= i - k:
                heappop(q)
            ans.append(-q[0][0])
        return ans

# 解法 2 · 单调队列
# 堆中会残留过期元素，最坏仍带对数。窗口最大值只关心队头到队尾递减的候选。 单调队列存下标：队头滑出则弹出，队尾不大于当前值则弹出，队头即为窗口最大，线性完成。 求滑动窗口的最大值，一种常见的方法是使用单调队列。 我们可以维护一个从队头到队尾单调递减的队列 $q$，队列中存储的是元素的下标。遍历数组 $nums$，对于当前元素 $nums[i]$，我们首先判断队头元素是否滑出窗口，如果滑出窗口则将队头元素弹出。然后我们将当前元素 $nums[i]$ 从队尾开始依次与队尾元素比较，如果队尾元素小于等于当前元素，则将队尾元素弹出，直到队尾元素大于当前元素或者队列为空。然后将当前元素的下标加入队列。此时队列的队头元素即为当前滑动窗口的最大值，注意，我们将队头元素加入结果数组的时机是当下标 $i$ 大于等于 $k-1$ 时。
# 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0239.Sliding%20Window%20Maximum/README.md
class SolutionV2:
    def maxSlidingWindow(self, nums: list[int], k: int) -> list[int]:
        q = deque()
        ans = []
        for i, x in enumerate(nums):
            if q and i - q[0] >= k:
                q.popleft()
            while q and nums[q[-1]] <= x:
                q.pop()
            q.append(i)
            if i >= k - 1:
                ans.append(nums[q[0]])
        return ans

# 解法 3 · 线段树
# The brute-force solution recomputes the maximum for every window by scanning all `k` elements each time, which is slow. A Segment Tree helps us answer “what is the maximum in this range?” much faster after some preprocessing. Think of the segment tree as a special structure built on top of the array where: - Each node stores the maximum of a segment (range) of the array. - The root stores the maximum of the whole array. - I…
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-maximum.md
class SegmentTreeV3:
    def __init__(self, N, A):
        self.n = N
        while (self.n & (self.n - 1)) != 0:
            self.n += 1
        self.build(N, A)

    def build(self, N, A):
        self.tree = [float('-inf')] * (2 * self.n)
        for i in range(N):
            self.tree[self.n + i] = A[i]
        for i in range(self.n - 1, 0, -1):
            self.tree[i] = max(self.tree[i << 1], self.tree[i << 1 | 1])

    def query(self, l, r):
        res = float('-inf')
        l += self.n
        r += self.n + 1
        while l < r:
            if l & 1:
                # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, self.tree[l])
                l += 1
            if r & 1:
                r -= 1
                res = max(res, self.tree[r])
            l >>= 1
            r >>= 1
        return res


class SolutionV3:
    def maxSlidingWindow(self, nums, k):
        n = len(nums)
        segTree = SegmentTreeV3(n, nums)
        output = []
        for i in range(n - k + 1):
            output.append(segTree.query(i, i + k - 1))
        return output

Solution = SolutionV1
