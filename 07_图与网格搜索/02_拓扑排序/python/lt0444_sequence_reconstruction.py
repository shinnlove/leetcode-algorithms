# LeetCode 444 · 序列重建 / Sequence Reconstruction · Medium
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1479
# https://leetcode.cn/problems/sequence-reconstruction/
# 拓扑排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0444.Sequence%20Reconstruction/README.md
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

# 解法 1 · 拓扑排序
# 要判断 $nums$ 是否为所有序列的唯一最短超序列。多个拓扑序意味着超序列不唯一。 把每个 $seq$ 的相邻对建成有向边并统计入度。队列里始终只能有一个入度为 $0$ 的点，才能逐步确定唯一顺序；一旦同时出现两个，返回失败。 循环结束时队列为空则全部排出，顺序唯一。不必与 $nums$ 逐位比较：唯一拓扑序若存在，只能是 $nums$（题目保证 $nums$ 是 $[1,n]$ 的排列且覆盖）。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点的个数和边的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0444.Sequence%20Reconstruction/README.md
class SolutionV1:
    def sequenceReconstruction(
        self, nums: list[int], sequences: list[list[int]]
    ) -> bool:
        n = len(nums)
        g = [[] for _ in range(n)]
        indeg = [0] * n
        for seq in sequences:
            for a, b in pairwise(seq):
                a, b = a - 1, b - 1
                g[a].append(b)
                indeg[b] += 1
        q = deque(i for i, x in enumerate(indeg) if x == 0)
        while len(q) == 1:
            # 从队首取出待扩展状态；新发现的状态从队尾加入。
            i = q.popleft()
            for j in g[i]:
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
        return len(q) == 0

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return cnt_to_match == 0` 给出了这一版最终取值的位置。
# 时间 O(n * s), n is the size of org, s is the size of seqs，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sequence-reconstruction.cpp
# Time:  O(n * s), n is the size of org, s is the size of seqs
# Space: O(n)

import collections


class SolutionV2(object):
    def sequenceReconstruction(self, org, seqs):
        """
        :type org: List[int]
        :type seqs: List[List[int]]
        :rtype: bool
        """
        if not seqs:
            return False
        pos = [0] * (len(org) + 1)
        for i in range(len(org)):
            pos[org[i]] = i

        is_matched = [False] * (len(org) + 1)
        cnt_to_match = len(org) - 1
        for seq in seqs:
            for i in range(len(seq)):
                if not 0 < seq[i] <= len(org):
                    return False
                if i == 0:
                    continue
                if pos[seq[i-1]] >= pos[seq[i]]:
                    return False
                if is_matched[seq[i-1]] == False and pos[seq[i-1]] + 1 == pos[seq[i]]:
                    is_matched[seq[i-1]] = True
                    cnt_to_match -= 1

        return cnt_to_match == 0


