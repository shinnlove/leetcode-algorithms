# LeetCode 3420 · 统计 K 次操作以内得到非递减子数组的数目 / Count Non-Decreasing Subarrays After K Operations · Hard
# 配套笔记  ../LT_3420_滑动窗口_统计_K_次操作以内得到非递减子数组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[6,3,1,2,4,4],7] → 17
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1837
# https://leetcode.cn/problems/count-non-decreasing-subarrays-after-k-operations/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3420.Count%20Non-Decreasing%20Subarrays%20After%20K%20Operations/README.md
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

# 解法 1 · BFS
# 一次操作把某个元素加一。要把子数组变成非递减，等价于把每个位置抬到它左侧的前缀最大值，代价为各处抬升量之和。 $n≤ 10^5$，不能对每个子数组重算。 子数组越长，所需代价单调不减。因此对每个右端，存在最远的左端使得代价 $≤ k$。 用单调栈维护「作为前缀最大」的一段段贡献，滑动左端弹出过期段并退回代价。对每个右端累加合法左端个数，即答案。
# 窗口两端单调，队列节点均摊进出各一次。时间 O(n)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3420.Count%20Non-Decreasing%20Subarrays%20After%20K%20Operations/README.md
class SolutionV1:
    def countNonDecreasingSubarrays(self, nums: list[int], k: int) -> int:
        n = len(nums)
        q = deque()
        ans = 0
        cost = 0
        r = n - 1
        for l in range(n - 1, -1, -1):
            # 1. 样例 1 中的一步  nums[5]=4, l=5 → x=4。
            x = nums[l]
            while q and nums[q[-1]] <= x:
                s = q.pop()
                end = q[-1] if q else r + 1
                cost += (end - s) * (x - nums[s])
            q.append(l)
            while cost > k:
                cost -= nums[q[0]] - nums[r]
                if q[0] == r:
                    q.popleft()
                r -= 1
            # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans += r - l + 1
        return ans

Solution = SolutionV1
