# LeetCode 1782 · 统计点对的数目 / Count Pairs Of Nodes · Hard
# 配套笔记  ../LT_1782_二分查找_统计点对的数目.md
# 手算样例 1（参数列表 → 参考结果）  [4,[[1,2],[2,4],[1,3],[2,3],[2,1]],[2,3]] → [6,5]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1959
# https://leetcode.cn/problems/count-pairs-of-nodes/
# 哈希表 + 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1782.Count%20Pairs%20Of%20Nodes/README.md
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

# 解法 1 · 哈希表 + 排序 + 二分查找
# 点对 $(a,b)$ 的「关联边数」为 $\deg(a)+\deg(b)$ 减去 $a,b$ 之间的重边。询问多， $n$ 中等，不能对每个询问枚举全部点对。 度数排序后，对每个 $a$ 二分有多少 $b$ 满足 $\deg(a)+\deg(b)>q$。再减去那些「度数和够大但去掉重边后不够」的点对。
# 时间复杂度 O(q(n log n + m))，空间复杂度 O(n + m)。其中 n 和 m 分别是点数和边数，而 q 是查询数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1782.Count%20Pairs%20Of%20Nodes/README.md
class SolutionV1:
    def countPairs(
        self, n: int, edges: list[list[int]], queries: list[int]
    ) -> list[int]:
        # 样例 1 中的一步  n=4 → cnt=[0,0,0,0]。
        cnt = [0] * n
        g = defaultdict(int)
        for a, b in edges:
            a, b = a - 1, b - 1
            a, b = min(a, b), max(a, b)
            cnt[a] += 1
            cnt[b] += 1
            g[(a, b)] += 1

        s = sorted(cnt)
        ans = [0] * len(queries)
        for i, t in enumerate(queries):
            for j, x in enumerate(s):
                # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                k = bisect_right(s, t - x, lo=j + 1)
                ans[i] += n - k
            for (a, b), v in g.items():
                if cnt[a] + cnt[b] > t and cnt[a] + cnt[b] - v <= t:
                    ans[i] -= 1
        return ans

Solution = SolutionV1



# 解法 2 · pure 计数 solution
# 时间 O(n + e + q)，空间 O(n + e)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-of-nodes.cpp
# Time:  O(n + e + q)
# Space: O(n + e)

import collections
import itertools


# pure counting solution
class SolutionV2(object):
    def countPairs(self, n, edges, queries):
        """
        :type n: int
        :type edges: List[List[int]]
        :type queries: List[int]
        :rtype: List[int]
        """
        degree = [0]*(n+1)
        shared = collections.Counter((min(n1, n2), max(n1, n2)) for n1, n2 in edges)
        for u, v in edges:
            degree[u] += 1
            degree[v] += 1
        cnt = [0]*(2*(max(degree[1:])+1))
        count = collections.Counter(degree[1:])
        for i, j in itertools.product(count, count):  # Time: O(d^2) = O(e)
            # 边界自测  令 i 恰好等于 j，不会进入这一分支。若改变比较符号，最小反例是什么？
            if i < j:
                cnt[i+j] += count[i]*count[j]
            elif i == j:
                cnt[i+j] += count[i]*(count[i]-1)//2
        for (i, j), shared_degree in shared.items():
            cnt[degree[i]+degree[j]] -= 1
            cnt[degree[i]+degree[j]-shared_degree] += 1
        for i in reversed(range(len(cnt)-1)):  # accumulate
            cnt[i] += cnt[i+1]
        return [cnt[q+1] if q+1 < len(cnt) else 0 for q in queries]


# Time:  O(nlogn + q * (n + e))
# Space: O(n + e)
import collections


# two pointers solution

# 解法 3 · 双指针 solution
# 时间 O(nlogn + q * (n + e))，空间 O(n + e)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-of-nodes.cpp
import collections
import itertools
class SolutionV3(object):
    def countPairs(self, n, edges, queries):
        """
        :type n: int
        :type edges: List[List[int]]
        :type queries: List[int]
        :rtype: List[int]
        """
        degree = [0]*(n+1)
        shared = collections.Counter((min(n1, n2), max(n1, n2)) for n1, n2 in edges)
        for n1, n2 in edges:
            degree[n1] += 1
            degree[n2] += 1
        sorted_degree = sorted(degree)
        result = []
        for k, q in enumerate(queries):
            left, right = 1, n
            cnt = 0
            while left < right:
                if q < sorted_degree[left]+sorted_degree[right]:
                    # 本轮对 cnt 的贡献是 right-left。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += right-left
                    right -= 1
                else:
                    left += 1
            for (i, j), shared_degree in shared.items():
                if degree[i]+degree[j]-shared_degree <= q < degree[i]+degree[j]:
                    cnt -= 1
            result.append(cnt)
        return result
