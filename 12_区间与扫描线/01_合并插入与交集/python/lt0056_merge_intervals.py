# 学习笔记：../LT_0056_区间与扫描线_合并区间.md
# LeetCode 56 · 合并区间 / Merge Intervals · Medium
# 12_区间与扫描线 / 01_合并插入与交集 · 全局 #3
# https://leetcode.cn/problems/merge-intervals/
# 排序 + 一次遍历、起点与终点事件扫描、以左端点为下标记录最远右端
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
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

# 解法 1 · 排序 + 一次遍历
# 按起点升序处理，只让最后一段继续生长。看到空隙时，后续区间的起点只会更大，当前段可以安全写出。
# 时间 O(n log n)，辅助空间 O(n)，另计输出 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
class SolutionV1:
    def merge(self, intervals: list[list[int]]) -> list[list[int]]:
        # 1. 起点从小到大排列，输入顺序随之改变。
        intervals.sort()
        ans = []
        # 2. st 和 ed 是暂未写入答案的左右端点。题目保证至少一个区间。
        st, ed = intervals[0]
        # 3. 第一段已用于初始化，从第二段起判断能否接上。
        for s, e in intervals[1:]:
            # 4. 严格小于才有空隙，右端点恰等于下一个左端点也要合并。
            if ed < s:
                ans.append([st, ed])
                # 接下来要保留眼前这一段。若再向后跳一格，会漏掉它，还可能越界。
                st, ed = s, e
            else:
                # 5. [1,8] 包含 [2,6]，直接赋值会把终点从 8 错缩到 6。
                ed = max(ed, e)
        # 6. 最后一段等不到新的空隙，必须在循环结束后手动写出。
        ans.append([st, ed])
        return ans

# 解法 2 · 起点与终点事件扫描
# 把每个区间拆成起点 +1、终点 −1。同坐标的起止量一起处理，可让 [1,4] 与 [4,5] 接成一段。
# 时间 O(n log n)，空间 O(n)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
class SolutionV2:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        # 1. 收集端点变化量。即使两项相消为 0，也要保留该坐标以处理 [x,x]。
        mp = defaultdict(int)
        for start, end in intervals:
            mp[start] += 1
            mp[end] -= 1

        res = []
        interval = []
        have = 0
        # 2. 按端点升序走。进入某点前若没有尚未闭合的区间，该点就是新起点。
        for i in sorted(mp):
            if not interval:
                interval.append(i)
            have += mp[i]
            # 3. 累加后已经没有延伸到右侧的区间，这里可以结束当前段。
            if have == 0:
                interval.append(i)
                res.append(interval)
                interval = []
        return res

# 解法 3 · 以左端点为下标记录最远右端
# 坐标范围较小时可以省去比较排序。每个左端点只保留最长区间，边扫描边维护必须覆盖到的最右位置。
# 时间 O(n + m)，辅助空间 O(m)，m 为最大左端点加一，另计输出 O(n)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
class SolutionV3:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        # 1. 数组只按起点寻址，因此上限由最大左端点决定。
        max_val = max(interval[0] for interval in intervals)

        mp = [0] * (max_val + 1)
        for start, end in intervals:
            # 2. 右端点加一后再保存，桶值 0 专指没有区间从此处起步。
            mp[start] = max(end + 1, mp[start])

        res = []
        have = -1
        interval_start = -1
        for i in range(len(mp)):
            # 3. 先吸收当前位置开始的新区间，再决定是否结束，避免把相接的区间拆开。
            if mp[i] != 0:
                if interval_start == -1:
                    interval_start = i
                have = max(mp[i] - 1, have)
            # have 是已遇区间能到达的最远位置。扫到它时，后面已不可能再与本段相接。
            if have == i:
                res.append([interval_start, have])
                have = -1
                interval_start = -1

        # 4. 若真实终点大于最大左端点，数组会先扫完。补上仍然敞开的最后一段。
        if interval_start != -1:
            res.append([interval_start, have])

        return res

Solution = SolutionV1
