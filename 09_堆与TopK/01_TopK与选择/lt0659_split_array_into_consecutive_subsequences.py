# LeetCode 659 · 分割数组为连续子序列 / Split Array into Consecutive Subsequences · Medium
# 09_堆与TopK / 01_TopK与选择 · 全局 #1254
# https://leetcode.cn/problems/split-array-into-consecutive-subsequences/
# 哈希表 + 优先队列（小根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md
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

# 解法 1 · 哈希表 + 优先队列（小根堆）
# 要把数组拆成若干长度至少为 $3$ 的连续递增子序列。贪心「总是开新序列」可能让短序列无法延长。 哈希表把结尾为 $v$ 的各序列长度放进小根堆。当前值优先接到 $v-1$ 的最短序列上，否则新开长度为 $1$ 的序列。最后堆顶都不小于 $3$ 则可行。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md
class SolutionV1:
    def isPossible(self, nums: list[int]) -> bool:
        d = defaultdict(list)
        for v in nums:
            if h := d[v - 1]:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                heappush(d[v], heappop(h) + 1)
            else:
                heappush(d[v], 1)
        return all(not v or v and v[0] > 2 for v in d.values())

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return cnt1 == 0 and cnt2 == 0` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-array-into-consecutive-subsequences.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV2(object):
    def isPossible(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        pre, cur = float("-inf"), 0
        cnt1, cnt2, cnt3 = 0, 0, 0
        i = 0
        while i < len(nums):
            cnt = 0
            cur = nums[i]
            while i < len(nums) and cur == nums[i]:
                cnt += 1
                i += 1

            if cur != pre + 1:
                if cnt1 != 0 or cnt2 != 0:
                    return False
                cnt1, cnt2, cnt3 = cnt, 0, 0
            else:
                if cnt < cnt1 + cnt2:
                    return False
                cnt1, cnt2, cnt3 = max(0, cnt - (cnt1 + cnt2 + cnt3)), \
                                   cnt1, \
                                   cnt2 + min(cnt3, cnt - (cnt1 + cnt2))
            pre = cur
        return cnt1 == 0 and cnt2 == 0

