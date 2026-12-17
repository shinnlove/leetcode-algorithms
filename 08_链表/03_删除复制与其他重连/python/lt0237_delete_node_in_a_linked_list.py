# LeetCode 237 · 删除链表中的节点 / Delete Node in a Linked List · Medium
# 配套笔记  ../LT_0237_链表_删除链表中的节点.md
# 只给待删节点，复制后继值后绕过后继。
# 手算样例 1（参数列表 → 参考结果）  [[4,5,1,9],5] → [4,1,9]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #351
# https://leetcode.cn/problems/delete-node-in-a-linked-list/
# 节点赋值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0237.Delete%20Node%20in%20a%20Linked%20List/README.md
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

# 解法 1 · 节点赋值
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 只给定待删结点、没有前驱，无法改前驱的 $next$。可将后继的值抄到当前结点，再跳过后继，效果等同删除。 我们可以将当前节点的值替换为下一个节点的值，然后删除下一个节点。这样就可以达到删除当前节点的目的。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0237.Delete%20Node%20in%20a%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None


class SolutionV1:
    def deleteNode(self, node):
        """
        :type node: ListNode
        :rtype: void Do not return anything, modify node in-place instead.
        """
        node.val = node.next.val
        node.next = node.next.next

Solution = SolutionV1
