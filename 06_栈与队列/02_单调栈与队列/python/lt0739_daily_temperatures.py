# LeetCode 739 · 每日温度 / Daily Temperatures · Medium
# 06_栈与队列 / 02_单调栈与队列 · 全局 #45
# https://leetcode.cn/problems/daily-temperatures/
# 单调栈、动态规划、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0739.Daily%20Temperatures/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/daily-temperatures.md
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

# 解法 1 · 单调栈
# 对每个位置求右侧下一个更高温度的距离。 $n≤ 10^5$，对每个下标向右扫描是 $O(n^2)$。 这是「右侧下一个更大元」：用单调栈保存尚未找到答案、温度递减的下标。从右往左扫时，弹出所有不大于当前温度的栈顶，新的栈顶即是下一个更暖的一天。 栈中下标对应温度从顶到底递增。每个下标进出一次，时间 $O(n)$。 本题需要我们找出每个元素右边第一个比它大的元素的位置，这是一个典型的单调栈应用场景。 我们从右往左遍历数组 $temperatures$，维护一个从栈顶到栈底温度单调递增的栈 $stk$，栈中存储的是数组元素的下标。对于每个元素 $temperatures[i]$，我们不断将其与栈顶元素进行比较，如果栈顶元素对应的温度小于等于 $temperatures[i]$，那么循环将栈顶元素弹出，直到栈为空或者栈顶元素对应的温度大于 $temperatures[i]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 temperatures 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0739.Daily%20Temperatures/README.md
class SolutionV1:
    def dailyTemperatures(self, temperatures: list[int]) -> list[int]:
        stk = []
        n = len(temperatures)
        ans = [0] * n
        for i in range(n - 1, -1, -1):
            while stk and temperatures[stk[-1]] <= temperatures[i]:
                stk.pop()
            if stk:
                ans[i] = stk[-1] - i
            stk.append(i)
        return ans

# 解法 2 · 动态规划
# Instead of checking every future day one by one, we can reuse previously computed answers. If day `j` is not warmer than day `i`, we don’t need to move forward step-by-step — we can simply jump ahead by using the result already stored for day `j`. This lets us skip many unnecessary comparisons. By working backward and using these jumps, we efficiently find the next warmer day for each position.
# 时间: O(n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/daily-temperatures.md
class SolutionV2:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        n = len(temperatures)
        res = [0] * n

        for i in range(n - 2, -1, -1):
            j = i + 1
            while j < n and temperatures[j] <= temperatures[i]:
                if res[j] == 0:
                    j = n
                    break
                j += res[j]

            if j < n:
                res[i] = j - i
        return res

# 解法 3 · 枚举所有候选
# For each day, we simply look forward to find the next day with a higher temperature. We compare the current day with every future day until we either find a warmer one or reach the end. If we find a warmer day, we record how many days it took. If not, the answer is `0`. This method is easy to understand but slow because every day may scan many days ahead.
# 时间: O(n ^ 2) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/daily-temperatures.md
class SolutionV3:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        n = len(temperatures)
        res = []

        for i in range(n):
            count = 1
            j = i + 1
            while j < n:
                if temperatures[j] > temperatures[i]:
                    break
                j += 1
                count += 1
            count = 0 if j == n else count
            res.append(count)
        return res

Solution = SolutionV1
