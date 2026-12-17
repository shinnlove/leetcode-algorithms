# LeetCode 2100 · 适合野炊的日子 / Find Good Days to Rob the Bank · Medium
# 配套笔记  ../LT_2100_动态规划_适合野炊的日子.md
# 手算样例 1（参数列表 → 参考结果）  [[5,3,3,3,5,6,2],2] → [2,3]
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1217
# https://leetcode.cn/problems/find-good-days-to-rob-the-bank/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2100.Find%20Good%20Days%20to%20Rob%20the%20Bank/README.md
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

# 解法 1 · 状态递推
# 若对每个候选日 $i$ 再向左右各扫描 $time$ 天以验证单调性，则单次检查为 $O(time)$，总时间可达 $O(n time)$。 $n$ 与 $time$ 均可到 $10^5$，该做法无法通过。 注意到「连续非递增 / 非递减」可以沿数组递推：若 $security[i]≤ security[i-1]$，则自 $i$ 向左的非递增长度比 $i-1$ 多 $1$，否则清零。向右的非递减长度同理。因此每个位置的左右合法天数均可在一次线性扫描中求出。 为此我们分别维护数组 $left$、 $right$，再筛选 $min(left[i],right[i])≥ time$ 的下标；若 $n≤ 2·time$ 则不可能同时具备左右各 $time$ 天，直接返回空数组。
# 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2100.Find%20Good%20Days%20to%20Rob%20the%20Bank/README.md
class SolutionV1:
    def goodDaysToRobBank(self, security: list[int], time: int) -> list[int]:
        n = len(security)
        if n <= time * 2:
            return []
        left, right = [0] * n, [0] * n
        for i in range(1, n):
            if security[i] <= security[i - 1]:
                # 样例 1 中的一步  i=1, left[0]=0 → left[1]=1。
                left[i] = left[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if security[i] <= security[i + 1]:
                right[i] = right[i + 1] + 1
        return [i for i in range(n) if time <= min(left[i], right[i])]

Solution = SolutionV1
