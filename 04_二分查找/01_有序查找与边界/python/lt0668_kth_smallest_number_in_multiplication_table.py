# LeetCode 668 · 乘法表中第k小的数 / Kth Smallest Number in Multiplication Table · Hard
# 配套笔记  ../LT_0668_二分查找_乘法表中第k小的数.md
# 手算样例 1（参数列表 → 参考结果）  [3,3,5] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1287
# https://leetcode.cn/problems/kth-smallest-number-in-multiplication-table/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0668.Kth%20Smallest%20Number%20in%20Multiplication%20Table/README.md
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

# 解法 1 · 二分查找
# $m× n$ 乘法表中第 $k$ 小。表最大 $3· 10^4$ 边，物化排序不可行。 对值 $x$ 二分：第 $i$ 行不超过 $x$ 的个数为 $min(⌊ x/i⌋, n)$。累加后与 $k$ 比较，找最小满足 $cnt≥ k$ 的 $x$。
# m×n 的乘法表。二分 1…mn，一轮按行计数 O(m)，总 O(m log(mn+1))，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0668.Kth%20Smallest%20Number%20in%20Multiplication%20Table/README.md
class SolutionV1:
    def findKthNumber(self, m: int, n: int, k: int) -> int:
        left, right = 1, m * n
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            cnt = 0
            for i in range(1, m + 1):
                # 2. 样例 1 中的一步  cnt=0, mid=5, i=1 → cnt=3。
                cnt += min(mid // i, n)
            if cnt >= k:
                # 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                # 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1
        return left

Solution = SolutionV1



# 解法 2 · 双指针
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/python/668_Kth_Smallest_Number_in_Multiplication_Table.py
class SolutionV2:
    def findKthNumber(self, m: int, n: int, k: int) -> int:
        # https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/solution/
        def enough(x):
            count = 0
            # ith row [i, 2*i, 3*i, ..., n*i]
            # for each column, k = x // i
            for i in range(1, m+1):
                count += min(x // i, n)
            return count >= k

        lo, hi = 1, m * n
        # 当 lo 和 hi 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while lo < hi:
            mi = (lo + hi) // 2
            if not enough(mi):
                lo = mi + 1
            else:
                hi = mi
        return lo
