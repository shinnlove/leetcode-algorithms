# LeetCode 1769 · 移动所有球到每个盒子所需的最小操作数 / Minimum Number of Operations to Move All Balls to Each Box · Medium
# 配套笔记  ../LT_1769_前后缀与差分_移动所有球到每个盒子所需的最小操作数.md
# 手算样例 1（参数列表 → 参考结果）  ["110"] → [1,1,3]
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #650
# https://leetcode.cn/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/
# 前缀和、前缀和（空间优化）、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1769.Minimum%20Number%20of%20Operations%20to%20Move%20All%20Balls%20to%20Each%20Box/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-move-all-balls-to-each-box.md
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

# 解法 1 · 前缀和
# 把所有球移到盒子 $i$ 的代价是各球下标与 $i$ 的距离之和。 $n≤ 2000$，对每个 $i$ 扫全部球可行，但可线性完成。 左（右）侧代价可由相邻位置递推：多一个左侧球，整体代价增加该球数。预处理 $left[i]$ 与 $right[i]$ 后相加。 我们可以预处理出每个位置 $i$ 左边的小球移动到 $i$ 的操作数，记为 $left[i]$；每个位置 $i$ 右边的小球移动到 $i$ 的操作数，记为 $right[i]$。那么答案数组的第 $i$ 个元素就是 $left[i] + right[i]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 boxes 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1769.Minimum%20Number%20of%20Operations%20to%20Move%20All%20Balls%20to%20Each%20Box/README.md
class SolutionV1:
    def minOperations(self, boxes: str) -> list[int]:
        n = len(boxes)
        # 1. 样例 1 中的一步  n=3 → left=[0,0,0]。
        left = [0] * n
        right = [0] * n
        cnt = 0
        for i in range(1, n):
            if boxes[i - 1] == '1':
                # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            left[i] = left[i - 1] + cnt
        cnt = 0
        for i in range(n - 2, -1, -1):
            if boxes[i + 1] == '1':
                cnt += 1
            right[i] = right[i + 1] + cnt
        return [a + b for a, b in zip(left, right)]

# 解法 2 · 前缀和（空间优化）
# 方法一的左右数组只依赖前一格，可去掉额外数组：从左到右、再从右到左把递推值累加进 $ans$，额外空间降为常数。 方法一中 $left[i]$ 和 $right[i]$ 只依赖前一个位置，因此可以去掉这两个数组，从左到右、再从右到左各扫一遍，把结果累加到答案数组 $ans$ 上。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 boxes 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1769.Minimum%20Number%20of%20Operations%20to%20Move%20All%20Balls%20to%20Each%20Box/README.md
class SolutionV2:
    def minOperations(self, boxes: str) -> list[int]:
        n = len(boxes)
        ans = [0] * n
        cnt = 0
        for i in range(1, n):
            if boxes[i - 1] == '1':
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            ans[i] = ans[i - 1] + cnt
        cnt = s = 0
        for i in range(n - 2, -1, -1):
            if boxes[i + 1] == '1':
                cnt += 1
            # 2. 本轮对 s 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
            s += cnt
            ans[i] += s
        return ans

# 解法 3 · 枚举所有候选
# For each box position, we want to know the total number of moves needed to bring all balls to that position. A move shifts a ball one position left or right. The cost to move a ball from position `i` to position `pos` is simply the absolute difference `|pos - i|`. We can compute this directly by iterating through all boxes for each target position and summing up the distances from each `ball`.
# 时间: O(n ^ 2) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-move-all-balls-to-each-box.md
class SolutionV3:
    def minOperations(self, boxes: str) -> List[int]:
        n = len(boxes)
        res = [0] * n

        for pos in range(n):
            for i in range(n):
                if boxes[i] == '1':
                    res[pos] += abs(pos - i)

        return res

Solution = SolutionV1
