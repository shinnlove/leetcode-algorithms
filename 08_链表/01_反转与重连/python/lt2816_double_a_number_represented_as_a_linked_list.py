# LeetCode 2816 · 翻倍以链表形式表示的数字 / Double a Number Represented as a Linked List · Medium
# 配套笔记  ../LT_2816_链表_翻倍以链表形式表示的数字.md
# 手算样例 1（参数列表 → 参考结果）  [[1,8,9]] → [3,7,8]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #1302
# https://leetcode.cn/problems/double-a-number-represented-as-a-linked-list/
# 翻转链表 + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2816.Double%20a%20Number%20Represented%20as%20a%20Linked%20List/README.md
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

# 解法 1 · 翻转链表 + 模拟
# 链表从高位指向低位，直接自左向右倍乘不便处理进位。先将链表翻转使低位在前，按乘法模拟进位，再翻转回去。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2816.Double%20a%20Number%20Represented%20as%20a%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def doubleIt(self, head: Optional[ListNode]) -> Optional[ListNode]:
        def reverse(head):
            # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
            dummy = ListNode()
            cur = head
            while cur:
                # 2. 样例 1 中的一步  cur.next=8→9, cur=1→8→9 → next=8→9。
                next = cur.next
                cur.next = dummy.next
                dummy.next = cur
                cur = next
            return dummy.next

        head = reverse(head)
        dummy = cur = ListNode()
        mul, carry = 2, 0
        while head:
            x = head.val * mul + carry
            carry = x // 10
            cur.next = ListNode(x % 10)
            cur = cur.next
            head = head.next
        if carry:
            cur.next = ListNode(carry)
        return reverse(dummy.next)

Solution = SolutionV1



# 解法 2 · 链表
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 与首解相比，省去反转顺序、递归调用。 完整实现位于本题的 Python 文件。返回处 `return head` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/double-a-number-represented-as-a-linked-list.cpp
# Time:  O(n)
# Space: O(1)

# linked list
class SolutionV2(object):
    def doubleIt(self, head):
        """
        :type head: Optional[ListNode]
        :rtype: Optional[ListNode]
        """
        if head.val >= 5:
            head = ListNode(0, head)
        curr = head
        while curr:
            curr.val = (curr.val*2)%10
            if curr.next and curr.next.val >= 5:
                curr.val += 1
            curr = curr.next
        return head
