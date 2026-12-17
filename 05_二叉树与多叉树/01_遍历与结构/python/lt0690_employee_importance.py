# LeetCode 690 · 员工的重要性 / Employee Importance · Medium
# 配套笔记  ../LT_0690_二叉树与多叉树_员工的重要性.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,5,[2,3]],[2,3,[]],[3,3,[]]],1] → 11
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1201
# https://leetcode.cn/problems/employee-importance/
# 哈希表 + DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0690.Employee%20Importance/README.md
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

# 解法 1 · 哈希表 + DFS
# 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 重要度是自身加全部下属的递归和。员工以列表给出，按 id 查找下属是线性。 先把 id 映到对象，再从给定 id DFS：返回 `importance` 加上各下属递归结果之和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是员工的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0690.Employee%20Importance/README.md
"""
# Definition for Employee.
class Employee:
    def __init__(self, id: int, importance: int, subordinates: list[int]):
        self.id = id
        self.importance = importance
        self.subordinates = subordinates
"""


class SolutionV1:
    def getImportance(self, employees: list["Employee"], id: int) -> int:
        def dfs(i: int) -> int:
            return d[i].importance + sum(dfs(j) for j in d[i].subordinates)

        # 样例 1 中的一步  employees=[员工(1),员工(2),员工(3)] → d={1:员工(1),2:员工(2),3:员工(3)}。
        d = {e.id: e for e in employees}
        return dfs(id)


Solution = SolutionV1
