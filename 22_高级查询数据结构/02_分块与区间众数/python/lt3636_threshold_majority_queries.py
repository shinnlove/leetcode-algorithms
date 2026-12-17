# LeetCode 3636 · 查询超过阈值频率最高元素 / Threshold Majority Queries · Hard
# 配套笔记  ../LT_3636_高级查询数据结构_查询超过阈值频率最高元素.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,1,1],[[0,5,4],[0,3,3],[2,3,2]]] → [1,-1,2]
# 自测  分开处理完整块和两端的零散部分。若端点恰好落在同一个块里，避免重复累计。
# 22_高级查询数据结构 / 02_分块与区间众数 · 全局 #775
# https://leetcode.cn/problems/threshold-majority-queries/
# 静态区间众数：Java分块，Python/C++离线莫队、优化前
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/threshold-majority-queries.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/162/d/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 静态区间众数：Java分块，Python/C++离线莫队
# 查询的是频率最高、同频时数值最小的元素。阈值仅在求出区间众数后决定是否返回-1，不能把它误解为超过一半，也不能把同频规则写成取较大值。 把区间拆成中间完整块与两端碎片。预处理任意连续完整块的最小众数；查询候选只需检查该众数及两端出现的值。某值若完全不在碎片中，其全区间频率等于中间频率，不可能击败中间众数。每个值的出现位置排序保存，用两次二分取得它在整个查询区间的频率。 实现说明：独立Java实现；算法参考TsReaper公开题解的分块与二分方案，未复制其C++代码。 Python/C++ 将查询按块交错排序，移动左右端点更新频数，相同频数选最小数值。
# 时间 O(nlogn + qlogq + (n + q) * sqrt(n) + q * n)，空间 O(n + q)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/threshold-majority-queries.cpp
# Time:  O(nlogn + qlogq + (n + q) * sqrt(n) + q * n)
# Space: O(n + q)

# sort, coordinate compression, mo's algorithm
class SolutionV1(object):
    def subarrayMajority(self, nums, queries):
        """
        :type nums: List[int]
        :type queries: List[List[int]]
        :rtype: List[int]
        """
        # reference: https://cp-algorithms.com/data_structures/sqrt_decomposition.html
        def mo_s_algorithm():  # Time: O(QlogQ + (N + Q) * sqrt(N) + Q * N)
            def add(i):  # Time: O(F) = O(1)
                idx = num_to_idx[nums[i]]
                if cnt[idx]:
                    cnt2[cnt[idx]] -= 1
                cnt[idx] += 1
                cnt2[cnt[idx]] += 1
                max_freq[0] = max(max_freq[0], cnt[idx])

            def remove(i):  # Time: O(F) = O(1)
                idx = num_to_idx[nums[i]]
                cnt2[cnt[idx]] -= 1
                if not cnt2[max_freq[0]]:
                    max_freq[0] -= 1
                cnt[idx] -= 1
                if cnt[idx]:
                    cnt2[cnt[idx]] += 1

            def get_ans(t):  # Time: O(A) = O(N)
                # 1. 边界自测  令 max_freq[0] 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                if max_freq[0] < t:
                    return -1
                i = next(i for i in range(len(cnt)) if cnt[i] == max_freq[0])
                return sorted_nums[i]

            cnt = [0]*len(num_to_idx)
            cnt2 = [0]*(len(nums)+1)
            max_freq = [0]
            result = [-1]*len(queries)
            block_size = int(len(nums)**0.5)+1  # O(S) = O(sqrt(N))
            idxs = list(range(len(queries)))
            idxs.sort(key=lambda x: (queries[x][0]//block_size, queries[x][1] if (queries[x][0]//block_size)&1 else -queries[x][1]))  # Time: O(QlogQ)
            left, right = 0, -1
            for i in idxs:  # Time: O((N / S) * N * F + S * Q * F + Q * A) = O((N + Q) * sqrt(N) + Q * N), O(S) = O(sqrt(N)), O(F) = O(logN), O(A) = O(N)
                l, r, t = queries[i]
                while left > l:
                    left -= 1
                    add(left)
                while right < r:
                    right += 1
                    add(right)
                while left < l:
                    remove(left)
                    left += 1
                while right > r:
                    remove(right)
                    right -= 1
                result[i] = get_ans(t)
            return result

        # 2. 样例 1 中的一步  nums=[1,1,2,2,1,1] → sorted_nums=[1,2]。
        sorted_nums = sorted(set(nums))
        num_to_idx = {x:i for i, x in enumerate(sorted_nums)}
        return mo_s_algorithm()


# Time:  O(nlogn + qlogq + (n + q) * sqrt(n) * logn)
# Space: O(n + q)
from sortedcontainers import SortedList


# sort, coordinate compression, mo's algorithm, sorted list
class Solution_TLEV1(object):
    def subarrayMajority(self, nums, queries):
        """
        :type nums: List[int]
        :type queries: List[List[int]]
        :rtype: List[int]
        """
        # reference: https://cp-algorithms.com/data_structures/sqrt_decomposition.html
        def mo_s_algorithm():  # Time: O(QlogQ + (N + Q) * sqrt(N) * logN)
            def add(i):  # Time: O(F) = O(logN)
                idx = num_to_idx[nums[i]]
                if cnt[idx]:
                    lookup[cnt[idx]].remove(nums[i])
                cnt[idx] += 1
                lookup[cnt[idx]].add(nums[i])
                max_freq[0] = max(max_freq[0], cnt[idx])

            def remove(i):  # Time: O(F) = O(logN)
                idx = num_to_idx[nums[i]]
                lookup[cnt[idx]].remove(nums[i])
                if not lookup[max_freq[0]]:
                    max_freq[0] -= 1
                cnt[idx] -= 1
                if cnt[idx]:
                    lookup[cnt[idx]].add(nums[i])

            def get_ans(t):  # Time: O(A) = O(1)
                return lookup[max_freq[0]][0] if max_freq[0] >= t else -1

            cnt = [0]*len(num_to_idx)
            lookup = [SortedList() for _ in range(len(nums)+1)]
            max_freq = [0]
            result = [-1]*len(queries)
            block_size = int(len(nums)**0.5)+1  # O(S) = O(sqrt(N))
            idxs = list(range(len(queries)))
            idxs.sort(key=lambda x: (queries[x][0]//block_size, queries[x][1] if (queries[x][0]//block_size)&1 else -queries[x][1]))  # Time: O(QlogQ)
            left, right = 0, -1
            for i in idxs:  # Time: O((N / S) * N * F + S * Q * F + Q * A) = O((N + Q) * sqrt(N) * logN), O(S) = O(sqrt(N)), O(F) = O(logN), O(A) = O(1)
                l, r, t = queries[i]
                while left > l:
                    left -= 1
                    add(left)
                while right < r:
                    right += 1
                    add(right)
                while left < l:
                    remove(left)
                    left += 1
                while right > r:
                    remove(right)
                    right -= 1
                result[i] = get_ans(t)
            return result

        num_to_idx = {x:i for i, x in enumerate(sorted(set(nums)))}
        return mo_s_algorithm()

# 解法 2 · 优化前
# 暴力的想法是，对于每个询问，遍历下标在 $[l,r]$ 中的元素，统计元素的出现次数，维护元素出现次数的最大值，及其对应元素的最小值。 考虑这样两个下标区间：$[1,999]$ 和 $[2,1000]$。这两个区间有大量公共元素，难道都要完整地遍历一遍吗？ 借鉴 定长滑动窗口 或者 不定长滑动窗口 的思想，我们只需额外增删不在交集中的元素。 莫队算法，本质是通过巧妙地改变回答询问的顺序，让相邻询问的重叠部分尽量大，从而使访问的元素个数（区间左右端点的总移动次数）由 $O(nq)$ 降至 $O(n\sqrt q)$，其中 $q$ 是 $queries$ 的长度。 把数组分成若干块，每块大小为 $B$，分成 $k=\dfrac{n}{B}$ 块。最后一块的大小 $≤ B$。 莫队算法的核心思想是：把询问按照左端点所在块分组，左端点在同一个块的询问分到同一组。
# 时间复杂度：O(qlog q + n√ q)，其中 n 是 nums 的长度，q 是 queries 的长度。 空间复杂度：O(n+q)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/162/d/README.md
class SolutionV2:
    def subarrayMajority(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n, m = len(nums), len(queries)

        cnt = defaultdict(int)
        max_cnt = min_val = 0

        # 添加元素 x
        def add(x: int) -> None:
            nonlocal max_cnt, min_val
            cnt[x] += 1
            c = cnt[x]
            if c > max_cnt:
                max_cnt, min_val = c, x
            elif c == max_cnt:
                # min_val 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                min_val = min(min_val, x)

        ans = [-1] * m
        block_size = ceil(n / sqrt(m * 2))

        qs = []  # (bid, ql, qr, threshold, qid) 其中 bid 是块号，qid 是询问的编号
        for i, (l, r, threshold) in enumerate(queries):
            r += 1  # 左闭右开

            # 大区间离线（保证 l 和 r 不在同一个块中）
            if r - l > block_size:
                qs.append((l // block_size, l, r, threshold, i))
                continue

            # 小区间暴力
            for x in nums[l: r]:
                add(x)
            if max_cnt >= threshold:
                ans[i] = min_val

            # 重置数据
            cnt.clear()
            max_cnt = 0

        qs.sort(key=lambda q: (q[0], q[2]))

        for i, (bid, ql, qr, threshold, qid) in enumerate(qs):
            l0 = (bid + 1) * block_size
            if i == 0 or bid > qs[i - 1][0]:  # 遍历到一个新的块
                r = l0  # 右端点移动的起点
                # 重置数据
                cnt.clear()
                max_cnt = 0

            # 右端点从 r 移动到 qr（qr 不计入）
            while r < qr:
                add(nums[r])
                r += 1

            tmp_max_cnt, tmp_min_val = max_cnt, min_val

            # 左端点从 l0 移动到 ql（l0 不计入）
            for x in nums[ql: l0]:
                add(x)
            if max_cnt >= threshold:
                ans[qid] = min_val

            # 回滚
            max_cnt, min_val = tmp_max_cnt, tmp_min_val
            for x in nums[ql: l0]:
                cnt[x] -= 1

        return ans

Solution = SolutionV1
