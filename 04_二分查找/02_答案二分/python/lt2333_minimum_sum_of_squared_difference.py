# LeetCode 2333 · 最小差值平方和 / Minimum Sum of Squared Difference · Medium
# 配套笔记  ../LT_2333_二分查找_最小差值平方和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,10,20,19],0,0] → 579
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #602
# https://leetcode.cn/problems/minimum-sum-of-squared-difference/
# 贪心 + 计数、贪心 + Max-堆 (Amortized)、贪心 + Max-堆 (Grouped by Count)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2333.Minimum%20Sum%20of%20Squared%20Difference/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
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

# 解法 1 · 贪心 + 计数
# 对任一位置做一次 $\pm 1$，无论改的是 $nums1$ 还是 $nums2$，都只是把该位置的绝对差值减一，因此 $k_1$ 与 $k_2$ 可以合成总预算 $k$。 $n ≤ 10^5$，预算最高到 $2 × 10^9$，按次模拟或用堆维护当前最大值都会超时。 平方严格凸，同一次操作减在更大的差值上，平方和下降更多，所以应当总是削当前最大的差值。差值本身不超过 $10^5$，相等的差值可以整层下移。 统计每个差值的出现次数后从大到小扫描：预算够覆盖整层，就把这一层全部并入下一层；否则用完剩余预算并停止。所有差值之和不超过 $k$ 时，答案为 $0$。 我们令 $k = k_1 + k_2$，并计算每个位置的差值 $d_i = |nums1_i - nums2_i|$。若这些差值之和不超过 $k$，则可以把它们全部降为 $0$，答案为 $0$。 否则用数组 $cnt$ 记录每个差值出现的次数，记最大差值为 $m$。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组长度， M 是差值的最大值，本题中 M ≤ 10^5。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2333.Minimum%20Sum%20of%20Squared%20Difference/README.md
class SolutionV1:
    def minSumSquareDiff(
        self, nums1: list[int], nums2: list[int], k1: int, k2: int
    ) -> int:
        k = k1 + k2
        s = mx = 0
        cnt = [0] * 100001
        for a, b in zip(nums1, nums2):
            v = abs(a - b)
            cnt[v] += 1
            # 1. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            mx = max(mx, v)
        if s <= k:
            return 0
        for v in range(mx, 0, -1):
            if cnt[v] == 0:
                continue
            take = min(cnt[v], k)
            k -= take
            # 2. 样例 1 中的一步  cnt[17]=1, v=17, take=0 → cnt[17]=1。
            cnt[v] -= take
            cnt[v - 1] += take
            if k == 0:
                break
        return sum(v * v * cnt[v] for v in range(mx + 1))

# 解法 2 · 贪心 + Max-堆 (Amortized)
# 时间: O(n log V log n) (amortized) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
class SolutionV2:
    def minSumSquareDiff(self, nums1: List[int], nums2: List[int], k1: int, k2: int) -> int:
        K = k1 + k2
        n = len(nums1)
        maxheap = [-abs(nums1[i] - nums2[i]) for i in range(n)]
        if K > -sum(maxheap):
            return 0

        heapq.heapify(maxheap)

        # 边界自测  令 K 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while K > 0:
            curr = -heapq.heappop(maxheap)
            diff = max(K // n, 1)
            heapq.heappush(maxheap, -(curr - diff))
            K -= diff

        return sum(diff * diff for diff in maxheap)

# 解法 3 · 贪心 + Max-堆 (Grouped by Count)
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-sum-of-squared-difference.md
class SolutionV3:
    def minSumSquareDiff(self, nums1: List[int], nums2: List[int], k1: int, k2: int) -> int:
        diffs = [abs(nums1[i] - nums2[i]) for i in range(len(nums1))]

        res = 0
        for num in diffs:
            res += num * num

        k = k1 + k2
        # 边界自测  令 res 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if res <= k:
            return 0

        count = Counter(diffs)
        maxHeap = [(-val, c) for val, c in count.items()]
        heapq.heapify(maxHeap)

        while k > 0 and maxHeap:
            negTop, cnt = heapq.heappop(maxHeap)
            top = -negTop
            nxt = -maxHeap[0][0] if maxHeap else 0

            reducible = cnt * (top - nxt)
            if k >= reducible:
                k -= reducible
                if maxHeap and -maxHeap[0][0] == nxt:
                    _, nxtCnt = heapq.heappop(maxHeap)
                    heapq.heappush(maxHeap, (-nxt, nxtCnt + cnt))
                elif nxt > 0:
                    heapq.heappush(maxHeap, (-nxt, cnt))
            else:
                q, r = divmod(k, cnt)
                newVal = top - q
                if r > 0:
                    heapq.heappush(maxHeap, (-(newVal - 1), r))
                if cnt - r > 0:
                    heapq.heappush(maxHeap, (-newVal, cnt - r))
                k = 0

        total = 0
        for negVal, cnt in maxHeap:
            total += (-negVal) * (-negVal) * cnt
        return total

Solution = SolutionV1
