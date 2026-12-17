# LeetCode 506 · 相对名次 / Relative Ranks · Easy
# 配套笔记  ../LT_0506_排序与分治_相对名次.md
# 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1]] → ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1192
# https://leetcode.cn/problems/relative-ranks/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0506.Relative%20Ranks/README.md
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

# 解法 1 · 排序
# 名次由分数从高到低决定，前三名要换成奖牌字符串。直接对分数排序会丢失下标，无法写回原顺序。 为此对下标按分数降序排序，再按排名填入对应位置：前三名用固定奖牌，其余写成名次数字。一次排序即可同时得到名次与原下标。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 score 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0506.Relative%20Ranks/README.md
class SolutionV1:
    def findRelativeRanks(self, score: list[int]) -> list[str]:
        n = len(score)
        # 样例 1 中的一步  n=5 → idx=[0,1,2,3,4]。
        idx = list(range(n))
        idx.sort(key=lambda x: -score[x])
        top3 = ["Gold Medal", "Silver Medal", "Bronze Medal"]
        ans = [None] * n
        for i, j in enumerate(idx):
            ans[j] = top3[i] if i < 3 else str(i + 1)
        return ans

Solution = SolutionV1



# 解法 2 · argsort
# 这个题，因为我用python做kNN的时候也要找出前几个大值所在的序号，就用了numPy的argsort()函数。LeetCode也可以用Numpy的！！看我的解法！！
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/506.%20Relative%20Ranks%20%E7%9B%B8%E5%AF%B9%E5%90%8D%E6%AC%A1.md
import numpy as np
class SolutionV2:
    def findRelativeRanks(self, nums):
        """
        :type nums: List[int]
        :rtype: List[str]
        """
        ranks = np.argsort(np.array(nums))[::-1]
        N = len(nums)
        res = list(map(str, ranks))
        for r in range(N):
            if r == 0:
                res[ranks[0]] = "Gold Medal"
            elif r == 1:
                res[ranks[1]] = "Silver Medal"
            elif r == 2:
                res[ranks[2]] = "Bronze Medal"
            else:
                res[ranks[r]] = str(r + 1)
        return res

# 解法 3 · 堆
# 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/506.%20Relative%20Ranks%20%E7%9B%B8%E5%AF%B9%E5%90%8D%E6%AC%A1.md
import numpy as np
class SolutionV3:
    def findRelativeRanks(self, nums):
        """
        :type nums: List[int]
        :rtype: List[str]
        """
        heap = [(-num, i) for i, num in enumerate(nums)]
        heapq.heapify(heap)
        N = len(nums)
        res = [""] * N
        count = 1
        while heap:
            num, i = heapq.heappop(heap)
            if count == 1:
                res[i] = "Gold Medal"
            elif count == 2:
                res[i] = "Silver Medal"
            elif count == 3:
                res[i] = "Bronze Medal"
            else:
                res[i] = str(count)
            # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            count += 1
        return res
