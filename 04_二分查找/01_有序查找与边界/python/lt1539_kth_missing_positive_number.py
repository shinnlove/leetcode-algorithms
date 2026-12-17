# LeetCode 1539 · 第 k 个缺失的正整数 / Kth Missing Positive Number · Easy
# 配套笔记  ../LT_1539_二分查找_第_k_个缺失的正整数.md
# 下标与值的差表示缺失数量。
# 手算样例 1（参数列表 → 参考结果）  [[2,3,4,7,11],5] → 9
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #225
# https://leetcode.cn/problems/kth-missing-positive-number/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1539.Kth%20Missing%20Positive%20Number/README.md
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
# 有序正数组中求第 $k$ 个缺失正整数。线性扫描在 $n$ 与 $k$ 同阶时可行，但缺失个数 $arr[i]-i-1$ 随 $i$ 单调，适合二分。 若 $arr[0]>k$，答案就是 $k$。否则二分第一个「缺失数 $≥ k$」的位置 $left$，其左侧 $arr[left-1]$ 处已缺失 $arr[left-1]-(left-1)-1$ 个，再向后补 $k$ 与该值的差即可。 arr[i]-(i+1) 是到当前位置为止缺少的正整数数量。找该数量第一次达到 k 的位置，再由前一位置与剩余缺失数计算答案；也可化简为 left+k。
# 时间 O(log n)，辅助空间 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1539.Kth%20Missing%20Positive%20Number/README.md
class SolutionV1:
    def findKthPositive(self, arr: list[int], k: int) -> int:
        if arr[0] > k:
            return k
        left, right = 0, len(arr)
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            if arr[mid] - mid - 1 >= k:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1
        return arr[left - 1] + k - (arr[left - 1] - (left - 1) - 1)

Solution = SolutionV1
