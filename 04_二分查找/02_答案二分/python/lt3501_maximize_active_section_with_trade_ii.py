# LeetCode 3501 · 操作后最大活跃区段数 II / Maximize Active Section with Trade II · Hard
# 配套笔记  ../LT_3501_二分查找_操作后最大活跃区段数_II.md
# 手算样例 1（参数列表 → 参考结果）  ["01",[[0,1]]] → [1]
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1822
# https://leetcode.cn/problems/maximize-active-section-with-trade-ii/
# ST 表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3501.Maximize%20Active%20Section%20with%20Trade%20II/README.md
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

# 解法 1 · ST 表
# 每次查询若扫描区间内全部 `'0'` 段再配对，总时间与 $q · n$ 同阶，而 $n$、 $q$ 均可达 $10^5$。一次合法操作的净收益恰为两段被 `'1'` 隔开的连续 `'0'` 长度之和，查询答案等于整串中 `'1'` 的个数加上该区间内的最大收益。 完全落入区间的相邻段对可用 ST 表在 $O(1)$ 内取最大和；落在端点的残段只需与相邻完整段或彼此配对。为此先记录每段 $(start,len)$，再对相邻段长之和建稀疏表，每个查询作常数次比较即可。
# 时间复杂度 O(n log n + q)，空间复杂度 O(n log n)。其中 n 是字符串长度， q 是查询个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3501.Maximize%20Active%20Section%20with%20Trade%20II/README.md
class SolutionV1:
    def maxActiveSectionsAfterTrade(
        self, s: str, queries: list[list[int]]
    ) -> list[int]:
        n = len(s)
        # 1. 样例 1 中的一步  s="01" → active=1。
        active = s.count('1')
        if '0' not in s:
            return [active] * len(queries)

        zeros = []
        idx = [0] * n
        for i in range(n):
            if s[i] == '0':
                if i and s[i - 1] == '0':
                    zeros[-1][1] += 1
                else:
                    zeros.append([i, 1])
            idx[i] = len(zeros) - 1

        m = len(zeros) - 1
        K = m.bit_length() if m else 0
        st = [[0] * max(m, 0) for _ in range(max(K, 1))]
        for i in range(m):
            st[0][i] = zeros[i][1] + zeros[i + 1][1]
        for k in range(1, K):
            for i in range(m - (1 << k) + 1):
                st[k][i] = max(st[k - 1][i], st[k - 1][i + (1 << (k - 1))])

        def query(l: int, r: int) -> int:
            if l > r or m <= 0:
                return 0
            k = (r - l + 1).bit_length() - 1
            return max(st[k][l], st[k][r - (1 << k) + 1])

        ans = []
        for L, R in queries:
            iL, iR = idx[L], idx[R]
            cntL = -1 if iL < 0 else zeros[iL][1] - (L - zeros[iL][0])
            cntR = -1 if iR < 0 else R - zeros[iR][0] + 1
            start = iL + 1
            end = iR - (s[R] == '0')
            best = active
            if start < end:
                # 2. best 是滚动维护的历史最大值。新候选 active + query(start, end - 1) 不能改进时保留原值。
                best = max(best, active + query(start, end - 1))
            if s[L] == '0' and s[R] == '0' and iL + 1 == iR:
                # 3. best 是滚动维护的历史最大值。新候选 active + cntL + cntR 不能改进时保留原值。
                best = max(best, active + cntL + cntR)
            if s[L] == '0' and iL + 1 < iR + (s[R] == '1'):
                # 4. best 是滚动维护的历史最大值。新候选 active + cntL + zeros[iL + 1][1] 不能改进时保留原值。
                best = max(best, active + cntL + zeros[iL + 1][1])
            if s[R] == '0' and iL < iR - 1:
                best = max(best, active + cntR + zeros[iR - 1][1])
            ans.append(best)
        return ans

Solution = SolutionV1
