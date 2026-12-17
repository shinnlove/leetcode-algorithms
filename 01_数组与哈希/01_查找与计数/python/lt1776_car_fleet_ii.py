# LeetCode 1776 · 车队 II / Car Fleet II · Hard
# 配套笔记  ../LT_1776_数组与哈希_车队_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,1],[4,3],[7,2]]] → [1.0,-1.0,3.0,-1.0]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1334
# https://leetcode.cn/problems/car-fleet-ii/
# 栈、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1776.Car%20Fleet%20II/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/230/d/1776.md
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

# 解法 1 · 栈
# 车向右开，追上右车后并入更慢的车队。一辆车与谁相撞只取决于它右边的车。 $n$ 较大，需线性结构。 从右往左维护「右边尚未被更慢车消化」的候选栈。栈顶比当前车慢才可能被追上；若相撞时刻晚于栈顶自己再相撞的时刻，则栈顶会先消失，应弹出。 弹出后若栈空则永不追及，否则记录与栈顶的相撞时刻并把当前车入栈。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为车辆数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1776.Car%20Fleet%20II/README.md
class SolutionV1:
    def getCollisionTimes(self, cars: list[list[int]]) -> list[float]:
        stk = []
        n = len(cars)
        # 样例 1 中的一步  n=4 → ans=[-1,-1,-1,-1]。
        ans = [-1] * n
        for i in range(n - 1, -1, -1):
            while stk:
                j = stk[-1]
                if cars[i][1] > cars[j][1]:
                    t = (cars[j][0] - cars[i][0]) / (cars[i][1] - cars[j][1])
                    if ans[j] == -1 or t <= ans[j]:
                        ans[i] = t
                        break
                stk.pop()
            stk.append(i)
        return ans

# 解法 2 · 逐项维护状态
# 设从左到右有四辆车 $A,B,C,D$。如果 $B$ 与 $C$ 的相遇用时比 $C$ 与 $D$ 的相遇用时还长，那么可以得到如下结论： 1. $B$ 一定不会与 $C$ 相遇（$C$ 已经与 $D$ 合并成一个车队，可以视作删除了 $C$）。 2. 对于在 $B$ 左边的车 $A$，就算 $A$ 的车速很快，它也必须先与 $B$ 相遇。而一旦 $A$ 与 $B$ 合并，合并后的车速就是 $B$ 的车速。由结论 1 可知，$A$ 不会再与 $C$ 相遇。 3. 综上，$C$ 对于 $B$ 及其左边的所有车来说都不再是有效的相遇对象，可以直接从候选车辆中删除。 具体地，倒着遍历 $cars$，同时用栈维护遍历过的车的下标。 对于车 $i$ 与栈顶车 $j$： - 如果 $i$ 比 $j$ 的车速更慢（或者相等），那么车 $i$ 无法与车 $j$ 相遇，弹出栈顶，继续循环。
# 时间复杂度：O(n)，其中 n 是 cars 的长度。虽然我们写了个二重循环，但站在每个下标的视角看，一个下标在二重循环中最多入栈出栈各一次，因此总循环次数是 O(n)，所以时间复杂度是 O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/230/d/1776.md
class SolutionV2:
    def getCollisionTimes(self, cars: List[List[int]]) -> List[float]:
        ans = [-1.0] * len(cars)
        st = []  # 栈底用时长，栈顶用时短
        for i in range(len(cars) - 1, -1, -1):
            p, v = cars[i]
            while st:
                j = st[-1]
                q, w = cars[j]
                # 边界自测  令 v 恰好等于 w，不会进入这一分支。若改变比较符号，最小反例是什么？
                if v > w:
                    t = (q - p) / (v - w)
                    if ans[j] < 0 or t <= ans[j]:  # 车 i 与车 j 相遇
                        ans[i] = t
                        break
                # 车 j 已合并（删除）
                st.pop()
            st.append(i)
        return ans

Solution = SolutionV1
