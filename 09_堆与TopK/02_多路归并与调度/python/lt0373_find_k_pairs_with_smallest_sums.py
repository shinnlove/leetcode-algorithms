# LeetCode 373 · 查找和最小的 K 对数字 / Find K Pairs with Smallest Sums · Medium
# 配套笔记  ../LT_0373_堆与TopK_查找和最小的_K_对数字.md
# 两个有序数组的笛卡尔积，用堆懒扩展候选。
# 手算样例 1（参数列表 → 参考结果）  [[1,7,11],[2,4,6],3] → [[1,2],[1,4],[1,6]]
# 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
# 09_堆与TopK / 02_多路归并与调度 · 全局 #198
# https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md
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

# 解法 1 · 按数对和堆归并
# 两升序数组中和最小的 $k$ 对。枚举全部对再排序为 $O(mn log(mn))$。固定 $nums1[i]$ 后， $j$ 增大则和增大，可用堆弹出当前最小并只扩展 $j+1$。 先把 $(nums1[i]+nums2[0], i, 0)$ 对 $i<k$ 入堆。每次弹出一对，若 $j+1$ 合法则压入同 $i$ 的下一列。至多 $k$ 次弹出。
# 令 h=min(k,m)，m 为第一个数组长度。维护 h 个候选，输出至多 k 对，时间 O((h+k) log(h+1))，辅助 O(h)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md
class SolutionV1:
    def kSmallestPairs(
        self, nums1: list[int], nums2: list[int], k: int
    ) -> list[list[int]]:
        # 样例 1 中的一步  nums2[0]=2, nums1=[1,7,11], k=3 → q=[[3,0,0],[9,1,0],[13,2,0]]。
        q = [[u + nums2[0], i, 0] for i, u in enumerate(nums1[:k])]
        heapify(q)
        ans = []
        while q and k > 0:
            _, i, j = heappop(q)
            ans.append([nums1[i], nums2[j]])
            k -= 1
            if j + 1 < len(nums2):
                heappush(q, [nums1[i] + nums2[j + 1], i, j + 1])
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 看到全排列，于是我用了笛卡尔积，结果遇到特别长的两个数组时，内存超了。。代码还是很简单的。
# 令 h=min(k,m)，m 为第一个数组长度。维护 h 个候选，输出至多 k 对，时间 O((h+k) log(h+1))，辅助 O(h)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/373.%20Find%20K%20Pairs%20with%20Smallest%20Sums%20%E6%9F%A5%E6%89%BE%E5%92%8C%E6%9C%80%E5%B0%8F%E7%9A%84K%E5%AF%B9%E6%95%B0%E5%AD%97.md
class SolutionV2(object):
    def kSmallestPairs(self, nums1, nums2, k):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :type k: int
        :rtype: List[List[int]]
        """
        pairs = list(itertools.product(nums1, nums2))
        return sorted(pairs, key = lambda x: sum(x))[:k]



# 解法 3 · 堆
# 时间 O(k * log(min(n, m, k))), 其中 n is the size of num1, and m is the size of num2.，空间 O(min(n, m, k))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-k-pairs-with-smallest-sums.cpp
# Time:  O(k * log(min(n, m, k))), where n is the size of num1, and m is the size of num2.
# Space: O(min(n, m, k))

from heapq import heappush, heappop

class SolutionV3(object):
    def kSmallestPairs(self, nums1, nums2, k):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :type k: int
        :rtype: List[List[int]]
        """
        pairs = []
        if len(nums1) > len(nums2):
            tmp = self.kSmallestPairs(nums2, nums1, k)
            for pair in tmp:
                pairs.append([pair[1], pair[0]])
            return pairs

        min_heap = []
        def push(i, j):
            if i < len(nums1) and j < len(nums2):
                heappush(min_heap, [nums1[i] + nums2[j], i, j])

        push(0, 0)
        while min_heap and len(pairs) < k:
            _, i, j = heappop(min_heap)
            pairs.append([nums1[i], nums2[j]])
            push(i, j + 1)
            if j == 0:
                push(i + 1, 0)  # at most queue min(n, m) space
        return pairs


# time: O(mn * log k)
# space: O(k)
from heapq import nsmallest
from itertools import product


