# LeetCode 1570 · 两个稀疏向量的点积 / Dot Product of Two Sparse Vectors · Medium
# 配套笔记  ../LT_1570_数据结构设计_两个稀疏向量的点积.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,0,2,3],[0,3,0,4,0]] → 8
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #616
# https://leetcode.cn/problems/dot-product-of-two-sparse-vectors/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1570.Dot%20Product%20of%20Two%20Sparse%20Vectors/README.md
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

# 解法 1 · 哈希表
# 稀疏向量点积只需对两向量同时非零的下标累加。存下全部 $n$ 个分量再相乘，会在大量零上浪费时间，而 $n≤ 10^5$。 构造时只把非零项写入「下标 $\to$ 值」的哈希表。点积时遍历更短的那张表，用 $get$ 探测另一侧。非零项远少于 $n$ 时明显更快。 我们用哈希表 $d$ 来存储非零元素，其中键为下标，值为对应的值。我们遍历 $nums$，如果 $nums[i]$ 不为 $0$，我们就将 $(i, nums[i])$ 加入到哈希表 $d$ 中。 在计算点积时，我们遍历非零元素较少的哈希表，并判断另一个哈希表中是否存在对应的键，如果存在就将对应的值相乘并累加到答案中。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1570.Dot%20Product%20of%20Two%20Sparse%20Vectors/README.md
class SparseVectorV1:
    def __init__(self, nums: list[int]):
        # 样例 1 中的一步  nums=[1,0,0,2,3] → self.d={0:1,3:2,4:3}。
        self.d = {i: v for i, v in enumerate(nums) if v}

    # Return the dotProduct of two sparse vectors
    def dotProduct(self, vec: "SparseVectorV1") -> int:
        a, b = self.d, vec.d
        if len(b) < len(a):
            a, b = b, a
        return sum(v * b.get(i, 0) for i, v in a.items())


# Your SparseVectorV1 object will be instantiated and called as such:
# v1 = SparseVectorV1(nums1)
# v2 = SparseVectorV1(nums2)
# ans = v1.dotProduct(v2)

SparseVector = SparseVectorV1
