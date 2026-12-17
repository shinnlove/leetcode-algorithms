# LeetCode 1086 · 前五科的均分 / High Five · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1506
# https://leetcode.cn/problems/high-five/
# 排序、Using 排序、Using Map and 大根堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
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
# 每名学生至少五门成绩，要最高五门的整数平均，并按编号升序输出。先按人收集分数再取最大的五门即可。 哈希表存各人的分数列表，扫到的最大编号为 $m$。从 $1$ 到 $m$ 依序对存在的列表用 `nlargest(5)` 求和整除 $5$。 空编号自然跳过，输出已按编号有序。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是学生的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
class SolutionV1:
    def highFive(self, items: list[list[int]]) -> list[list[int]]:
        d = defaultdict(list)
        m = 0
        for i, x in items:
            d[i].append(x)
            m = max(m, i)
        ans = []
        for i in range(1, m + 1):
            if xs := d[i]:
                avg = sum(nlargest(5, xs)) // 5
                ans.append([i, avg])
        return ans

# 解法 2 · Using 排序
# We need to find each student's average of their top `5` scores. If we sort all items by student ID (ascending) and by score (descending), then for each student, their first `5` entries will be their highest scores. We can then group by student, sum their top `5` scores, and compute the average.
# 时间: O(N log N) 空间: O(N)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
class SolutionV2:
    def highFive(self, items: List[List[int]]) -> List[List[int]]:
        K = 5
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        items.sort(key=lambda x: (x[0], -x[1]))

        solution = []
        n = len(items)
        i = 0
        while i < n:
            id = items[i][0]
            sum_val = 0
            for k in range(i, i + K):
                sum_val += items[k][1]
            while i < n and items[i][0] == id:
                i += 1
            solution.append([id, sum_val // K])

        return solution

# 解法 3 · Using Map and 大根堆
# Instead of sorting all items, we can use a map to group scores by student ID and a max heap for each student. The max heap naturally keeps the largest scores at the top, so extracting the top `5` is straightforward. Using a TreeMap (or sorted map) ensures students are processed in ID order.
# 时间: O(N log N) 空间: O(N)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
class SolutionV3:
    def highFive(self, items: List[List[int]]) -> List[List[int]]:
        K = 5
        all_scores = defaultdict(list)

        for item in items:
            student_id = item[0]
            score = item[1]
            heapq.heappush(all_scores[student_id], -score)

        solution = []
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        for student_id in sorted(all_scores.keys()):
            total = 0
            for i in range(K):
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                total += -heapq.heappop(all_scores[student_id])
            solution.append([student_id, total // K])

        return solution

Solution = SolutionV1
