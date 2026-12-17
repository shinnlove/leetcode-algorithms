# LeetCode 1600 · 王位继承顺序 / Throne Inheritance · Medium
# 配套笔记  ../LT_1600_数据结构设计_王位继承顺序.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1738
# https://leetcode.cn/problems/throne-inheritance/
# 多叉树的前序遍历、显式栈前序遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1600.Throne%20Inheritance/README.md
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

# 解法 1 · 多叉树的前序遍历
# 以 dfs(x: str) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 题目给出的 $Successor$ 按「当前人最年长且尚未列入顺序的孩子，否则回溯到父亲」递推，若每次查询都按定义从国王一路模拟，单次查询需要反复扫描子女列表，在出生次数达到 $10^5$、家族规模随之增大时，查询会落到平方级扫描。 注意到该递推恰好对应多叉树的前序遍历：先输出本人，再按出生先后递归各子树。死亡并不改变树形，只是从最终顺序中剔除，因此只需维护子女邻接表与死亡集合。 为此用哈希表 $g$ 按插入顺序记录子女，用集合 $dead$ 标记死亡；出生、死亡均为摊还常数，查询时从国王做一次 DFS，活着的结点按前序写入答案。
# 时间复杂度方面， birth 和 death 的时间复杂度均为 O(1)， getInheritanceOrder 的时间复杂度为 O(n)，空间复杂度为 O(n)。其中 n 是节点数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1600.Throne%20Inheritance/README.md
class ThroneInheritanceV1:

    def __init__(self, kingName: str):
        self.king = kingName
        self.dead = set()
        self.g = defaultdict(list)

    def birth(self, parentName: str, childName: str) -> None:
        self.g[parentName].append(childName)

    def death(self, name: str) -> None:
        self.dead.add(name)

    def getInheritanceOrder(self) -> list[str]:
        def dfs(x: str):
            x not in self.dead and ans.append(x)
            for y in self.g[x]:
                dfs(y)

        ans = []
        dfs(self.king)
        return ans


# Your ThroneInheritanceV1 object will be instantiated and called as such:
# obj = ThroneInheritanceV1(kingName)
# obj.birth(parentName,childName)
# obj.death(name)
# param_3 = obj.getInheritanceOrder()

# 解法 2 · 显式栈前序遍历
# 题目给出的 $Successor$ 按「当前人最年长且尚未列入顺序的孩子，否则回溯到父亲」递推。若每次查询都按定义从国王一路模拟，单次查询会反复扫描子女列表；出生次数达到 $10^5$ 时，这样会落到平方级。该递推恰好是多叉树的前序：先写下本人，再按出生先后走各子树。死亡不改变树形，只是从最终顺序里去掉这个名字。沿一条出生链递归时，调用深度等于家族人数，链长达到 $1000$ 就会超出 Python 的递归上限。因此查询用栈做前序：弹出一个人，若仍在世就写入答案，再把子女按出生顺序的逆序压栈，这样先出生的孩子先被弹出。
# 时间复杂度方面， birth 和 death 的时间复杂度均为 O(1)， getInheritanceOrder 的时间复杂度为 O(n)，空间复杂度为 O(n)。其中 n 是节点数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1600.Throne%20Inheritance/README.md
class ThroneInheritanceV2:

    def __init__(self, kingName: str):
        self.king = kingName
        self.dead = set()
        self.g = defaultdict(list)

    def birth(self, parentName: str, childName: str) -> None:
        self.g[parentName].append(childName)

    def death(self, name: str) -> None:
        self.dead.add(name)

    def getInheritanceOrder(self) -> list[str]:
        ans = []
        stk = [self.king]
        while stk:
            x = stk.pop()
            if x not in self.dead:
                ans.append(x)
            for y in reversed(self.g[x]):
                stk.append(y)
        return ans


# Your ThroneInheritanceV2 object will be instantiated and called as such:
# obj = ThroneInheritanceV2(kingName)
# obj.birth(parentName,childName)
# obj.death(name)
# param_3 = obj.getInheritanceOrder()

ThroneInheritance = ThroneInheritanceV1
