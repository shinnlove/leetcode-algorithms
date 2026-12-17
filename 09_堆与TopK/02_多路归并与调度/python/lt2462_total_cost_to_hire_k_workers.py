# LeetCode 2462 · 雇佣 K 位工人的总代价 / Total Cost to Hire K Workers · Medium
# 配套笔记  ../LT_2462_堆与TopK_雇佣_K_位工人的总代价.md
# 手算样例 1（参数列表 → 参考结果）  [[17,12,10,2,7,2,11,20,8],3,4] → 11
# 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
# 09_堆与TopK / 02_多路归并与调度 · 全局 #1016
# https://leetcode.cn/problems/total-cost-to-hire-k-workers/
# 优先队列（小根堆）、堆, 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-cost-to-hire-k-workers.cpp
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

# 解法 1 · 优先队列（小根堆）
# 每次从两端各 $candidates$ 人中选最便宜者，共 $k$ 次， $n ≤ 10^5$。若两端覆盖整段，直接取全局最小的 $k$ 个。 否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充。 我们首先判断 $candidates × 2$ 是否大于等于 $n$，如果是，我们直接返回前 $k$ 个最小的工人的代价之和。 否则，我们使用一个小根堆 $pq$ 来维护前 $candidates$ 个工人和后 $candidates$ 个工人的代价。 我们首先将前 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中，然后将后 $candidates$ 个工人的代价以及对应的下标加入小根堆 $pq$ 中。用两个指针 $l$ 和 $r$ 分别指向前后待选工人的下标，初始时 $l = candidates$, $r = n - candidates - 1$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 costs 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2462.Total%20Cost%20to%20Hire%20K%20Workers/README.md
class SolutionV1:
    def totalCost(self, costs: list[int], k: int, candidates: int) -> int:
        n = len(costs)
        if candidates * 2 >= n:
            return sum(sorted(costs)[:k])
        pq = []
        for i, c in enumerate(costs[:candidates]):
            # 1. 样例 1 中的一步  pq=[], c=17, i=0 → pq=[(17,0)]。
            heappush(pq, (c, i))
        for i in range(n - candidates, n):
            heappush(pq, (costs[i], i))
        heapify(pq)
        l, r = candidates, n - candidates - 1
        ans = 0
        for _ in range(k):
            c, i = heappop(pq)
            # 2. 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += c
            if l > r:
                continue
            if i < l:
                heappush(pq, (costs[l], l))
                l += 1
            else:
                heappush(pq, (costs[r], r))
                r -= 1
        return ans

# 解法 2 · 堆, 双指针
# 时间 O(c + klogc)，空间 O(c)；时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-cost-to-hire-k-workers.cpp
# Time:  O(c + klogc)
# Space: O(c)

import heapq


# heap, two pointers
class SolutionV2(object):
    def totalCost(self, costs, k, candidates):
        """
        :type costs: List[int]
        :type k: int
        :type candidates: int
        :rtype: int
        """
        left, right = candidates, max(len(costs)-candidates, candidates)-1
        min_heap1, min_heap2 = costs[:left], costs[right+1:]
        heapq.heapify(min_heap1), heapq.heapify(min_heap2)
        result = 0
        for _ in range(k):
            if not min_heap2 or (min_heap1 and min_heap1[0] <= min_heap2[0]):
                result += heapq.heappop(min_heap1)
                # 边界自测  令 left 恰好等于 right，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if left <= right:
                    heapq.heappush(min_heap1, costs[left])
                    left += 1
            else:
                result += heapq.heappop(min_heap2)
                if left <= right:
                    heapq.heappush(min_heap2, costs[right])
                    right -= 1
        return result

Solution = SolutionV1
