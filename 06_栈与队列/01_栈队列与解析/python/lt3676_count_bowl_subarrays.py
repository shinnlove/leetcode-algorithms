# LeetCode 3676 · 碗子数组的数目 / Count Bowl Subarrays · Medium
# 配套笔记  ../LT_3676_栈与队列_碗子数组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5,3,1,4]] → 2
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1148
# https://leetcode.cn/problems/count-bowl-subarrays/
# 单调栈计数、状态遍历
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-bowl-subarrays.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/466/c/README.md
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

# 解法 1 · 单调栈计数
# 栈记录尚未被更高右边界遮挡的位置。弹出谷底后栈仍非空，说明左右两个边界都存在，且长度至少为三。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-bowl-subarrays.cpp
# Time:  O(n)
# Space: O(n)

# mono stack
class SolutionV1(object):
    def bowlSubarrays(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        result = 0
        stk = []
        for i in range(len(nums)):
            # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and nums[stk[-1]] < nums[i]:
                stk.pop()
                if stk:
                    result += 1
            # 2. 样例 1 中的一步  i=0, stk=[] → stk=[0]。
            stk.append(i)
        return result

# 解法 2 · 逐项维护状态
# 从易到难，先思考原问题的一个简单版本： - 只统计满足 $nums[l] ≥ nums[r]$ 的合法子数组的数量。相当于这个碗是「左高右低」的。 由于中间的数都比 $nums[r]$ 小，从形状（$nums$ 的折线图）上看，$nums[l]$ 是 $nums[r]$ 左侧最近的大于等于 $nums[r]$ 的数。 为什么是最近？左端点还能再往左吗？ 不能。如果继续向左，让子数组包含更多元素，那么 $nums[l]$ 就会变成子数组的中间元素。题目要求中间元素必须小于两端元素，但 $nums[l] ≥ nums[r]$，不符合题目要求。 所以对于每个右端点 $r$，我们只需要找 $nums[r]$ 左侧最近的大于等于 $nums[r]$ 的数的下标 $l$。如果 $l$ 存在且 $r-l+1≥ 3$，那么找到了一个合法子数组，把答案加一。 这是单调栈的标准应用，请看 单调栈【基础算法精讲 26】。
# 时间复杂度：O(n)，其中 n 是 nums 的长度。虽然写了个二重循环，但站在每个元素的视角看，这个元素在二重循环中最多入栈出栈各一次，因此整个二重循环的总循环次数为 O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/466/c/README.md
class SolutionV2:
    def bowlSubarrays(self, nums: List[int]) -> int:
        ans = 0
        st = []
        for i, x in enumerate(nums):
            while st and nums[st[-1]] < x:
                # j=st[-1] 右侧严格大于 nums[j] 的数的下标是 i
                if i - st.pop() > 1:  # 子数组的长度至少为 3
                    ans += 1
            # i 左侧大于等于 nums[i] 的数的下标是 st[-1]
            if st and i - st[-1] > 1:  # 子数组的长度至少为 3
                ans += 1
            st.append(i)
        return ans

Solution = SolutionV1
