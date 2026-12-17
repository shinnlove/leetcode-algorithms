# LeetCode 1634 · 求两个多项式链表的和 / Add Two Polynomials Represented as Linked Lists · Medium
# 配套笔记  ../LT_1634_链表_求两个多项式链表的和.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1]],[[1,0]]] → [[1,1],[1,0]]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #1715
# https://leetcode.cn/problems/add-two-polynomials-represented-as-linked-lists/
# 遍历链表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1634.Add%20Two%20Polynomials%20Represented%20as%20Linked%20Lists/README.md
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

# 解法 1 · 遍历链表
# 两表均按幂次严格递减，类似合并有序链表：比较当前指数，较大者直接接到结果，相等则合并系数。 系数和为零时该项消失，不能产生零结点。一侧耗尽后把另一侧剩余整段接上。 哑结点串起结果，保证头结点处理与中间结点一致。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为两个链表中节点数的较大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1634.Add%20Two%20Polynomials%20Represented%20as%20Linked%20Lists/README.md
# Definition for polynomial singly-linked list.
# class PolyNode:
#     def __init__(self, x=0, y=0, next=None):
#         self.coefficient = x
#         self.power = y
#         self.next = next


class SolutionV1:
    def addPoly(self, poly1: "PolyNode", poly2: "PolyNode") -> "PolyNode":
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = curr = PolyNode()
        while poly1 and poly2:
            if poly1.power > poly2.power:
                # 2. 把 curr 的后继改为 poly1。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                curr.next = poly1
                poly1 = poly1.next
                curr = curr.next
            elif poly1.power < poly2.power:
                # 3. 把 curr 的后继改为 poly2。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                curr.next = poly2
                poly2 = poly2.next
                curr = curr.next
            else:
                if c := poly1.coefficient + poly2.coefficient:
                    curr.next = PolyNode(c, poly1.power)
                    curr = curr.next
                poly1 = poly1.next
                poly2 = poly2.next
        # 4. 样例 1 中的一步  poly1=None, poly2=1·X^0 → curr.next=1·X^0。
        curr.next = poly1 or poly2
        return dummy.next

Solution = SolutionV1
