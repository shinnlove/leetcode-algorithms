# LeetCode 430 · 扁平化多级双向链表 / Flatten a Multilevel Doubly Linked List · Medium
# 08_链表 / 01_反转与重连 · 全局 #483
# https://leetcode.cn/problems/flatten-a-multilevel-doubly-linked-list/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0430.Flatten%20a%20Multilevel%20Doubly%20Linked%20List/README.md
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

# 解法 1 · 深度优先展开子链
# 多层双向链表先沿 $child$ 再沿 $next$ 展开，相当于先序。若先走完 $next$ 再接孩子，孩子会落到整条链的末尾。 递归 $preorder(pre,cur)$：先把当前结点接到前驱后面，保存原来的 $next$，再先展开 $child$，把孩子链的尾结点作为新前驱，最后展开保存的 $next$，并清空 $child$。 哑结点承接头结点，展开后把头结点的 $prev$ 置空。必须先保存 $next$，否则孩子展开时会覆盖后继指针。
# n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0430.Flatten%20a%20Multilevel%20Doubly%20Linked%20List/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val, prev, next, child):
        self.val = val
        self.prev = prev
        self.next = next
        self.child = child
"""


class SolutionV1:
    def flatten(self, head: 'Node') -> 'Node':
        def preorder(pre, cur):
            if cur is None:
                return pre
            cur.prev = pre
            pre.next = cur

            t = cur.next
            tail = preorder(cur, cur.child)
            cur.child = None
            return preorder(tail, t)

        if head is None:
            return None
        dummy = Node(0, None, head, None)
        preorder(dummy, head)
        dummy.next.prev = None
        return dummy.next

Solution = SolutionV1
