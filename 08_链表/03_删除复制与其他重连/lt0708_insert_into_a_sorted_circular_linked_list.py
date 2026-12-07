# LeetCode 708 · 循环有序列表的插入 / Insert into a Sorted Circular Linked List · Medium
# 08_链表 / 03_删除复制与其他重连 · 全局 #669
# https://leetcode.cn/problems/insert-into-a-sorted-circular-linked-list/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0708.Insert%20into%20a%20Sorted%20Circular%20Linked%20List/README.md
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

# 解法 1 · 识别有序段和环绕点
# 在非降序的循环链表中插入一个值。节点数可达 $5 × 10^4$，需要在一圈内找到插入缝隙。空表时新节点自环即可。 有序环上存在唯一的「下降沿」：从最大值连回最小值。插入点要么落在某一段升序中间，要么恰好越过这条下降沿（新值不小于最大值或不大于最小值）。 为此用相邻指针 $prev$、 $curr$ 绕环一周，满足上述两种条件之一便停下；若全程单调则插在起点前，循环自然落到最后一对。接上新节点后返回原头。
# 沿环最多走 n 步，时间 O(n)，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0708.Insert%20into%20a%20Sorted%20Circular%20Linked%20List/README.md
"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, next=None):
        self.val = val
        self.next = next
"""


class SolutionV1:
    def insert(self, head: 'Optional[Node]', insertVal: int) -> 'Node':
        node = Node(insertVal)
        if head is None:
            node.next = node
            return node
        prev, curr = head, head.next
        while curr != head:
            if prev.val <= insertVal <= curr.val or (
                prev.val > curr.val and (insertVal >= prev.val or insertVal <= curr.val)
            ):
                break
            prev, curr = curr, curr.next
        prev.next = node
        node.next = curr
        return head

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 代码使用递归调用。 完整实现位于本题的 Python 文件。返回处 `return head` 给出了这一版最终取值的位置。
# 时间 O(n)，辅助 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/insert-into-a-sorted-circular-linked-list.cpp
# Time:  O(n)
# Space: O(1)

class NodeV2(object):
    def __init__(self, val, next):
        self.val = val
        self.next = next


class SolutionV2(object):
    def insert(self, head, insertVal):
        """
        :type head: NodeV2
        :type insertVal: int
        :rtype: NodeV2
        """
        def insertAfter(node, val):
            node.next = NodeV2(val, node.next)
        
        if not head:
            node = NodeV2(insertVal, None)
            node.next = node
            return node

        curr = head
        while True:
            if curr.val < curr.next.val:
                if curr.val <= insertVal and \
                   insertVal <= curr.next.val:
                    insertAfter(curr, insertVal)
                    break
            elif curr.val > curr.next.val:
                if curr.val <= insertVal or \
                   insertVal <= curr.next.val:
                    insertAfter(curr, insertVal)
                    break
            else:
                if curr.next == head:
                    insertAfter(curr, insertVal)
                    break
            curr = curr.next
        return head

