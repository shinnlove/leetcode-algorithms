# LeetCode 1086 · 前五科的均分 / High Five · Easy
# 配套笔记  ../LT_1086_数组与哈希_前五科的均分.md
# 自测  同一学生有 6 科成绩，其中两科同为 100 分。如果先把分数去重，会漏掉哪一科？
# 01_数组与哈希 / 01_查找与计数 · 全局 #1506
# https://leetcode.cn/problems/high-five/
# 分桶后用 nlargest 取最高五科、学号升序与成绩降序排序、按学号分组建大根堆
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

# 解法 1 · 分桶后用 nlargest 取最高五科
# d[i] 收集学号 i 的全部成绩，m 是遇到的最大学号。按学号从 1 扫到 m，跳过空列表，结果自然有序。
# nlargest(5, xs) 取出最高五科，重复分数照常计入。取出的数量固定为 5，因此选择这些分数总共只需线性时间。
# 平均时间 O(N + m)，辅助空间 O(N + m)。N 为成绩条数，m 为实际最大学号。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
class SolutionV1:
    def highFive(self, items: list[list[int]]) -> list[list[int]]:
        d = defaultdict(list)
        m = 0
        for i, x in items:
            d[i].append(x)
            # 1. m 记录最大编号。例如只有学号 1 和 7，也要扫描到 7。
            m = max(m, i)
        ans = []
        for i in range(1, m + 1):
            if xs := d[i]:
                # 使用整数除法，样例 1 中学号 1 的五科总分为 435。
                avg = sum(nlargest(5, xs)) // 5
                # 2. 样例 1 中的一步  i=1, avg=87, ans=[] → ans=[[1,87]]。
                ans.append([i, avg])
        return ans

# 解法 2 · 学号升序与成绩降序排序
# 先按学号升序排，学号相同时按成绩降序排。每组开头的五条恰好是该学生最高的五科。
# 算完均分后，指针要越过这名学生的整组记录。若只前进五格，剩余的低分会被误当作一名新学生的成绩。
# 时间 O(N log N)，辅助空间 O(N)。N 为成绩条数。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
class SolutionV2:
    def highFive(self, items: List[List[int]]) -> List[List[int]]:
        K = 5
        items.sort(key=lambda x: (x[0], -x[1]))

        solution = []
        n = len(items)
        i = 0
        # 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            id = items[i][0]
            sum_val = 0
            for k in range(i, i + K):
                sum_val += items[k][1]
            while i < n and items[i][0] == id:
                i += 1
            solution.append([id, sum_val // K])

        return solution

# 解法 3 · 按学号分组建大根堆
# 将每人的全部成绩放入大根堆。按学号升序逐个处理学生，对每个堆连续弹出五次，再求整数平均分。
# 用负数入小根堆，弹出时再取反。对字典的键排序后遍历。
# 时间 O(N log N)，辅助空间 O(N)。N 为成绩条数。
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
        for student_id in sorted(all_scores.keys()):
            total = 0
            for i in range(K):
                total += -heapq.heappop(all_scores[student_id])
            solution.append([student_id, total // K])

        return solution

Solution = SolutionV1
