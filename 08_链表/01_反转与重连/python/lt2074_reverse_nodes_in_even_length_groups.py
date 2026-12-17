# LeetCode 2074 · 反转偶数长度组的节点 / Reverse Nodes in Even Length Groups · Medium
# 配套笔记  ../LT_2074_链表_反转偶数长度组的节点.md
# 手算样例 1（参数列表 → 参考结果）  [[5,2,6,3,9,1,7,3,8,4]] → [5,6,2,3,9,1,4,8,3,7]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #1588
# https://leetcode.cn/problems/reverse-nodes-in-even-length-groups/
# 逐项迭代
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2074.%20Reverse%20Nodes%20in%20Even%20Length%20Groups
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

# 解法 1 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2074.%20Reverse%20Nodes%20in%20Even%20Length%20Groups
class SolutionV1:
  def reverseEvenLengthGroups(self, head: ListNode | None) -> ListNode | None:
    # prev -> (head -> ... -> tail) -> next -> ...
    dummy = ListNode(0, head)
    # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
    prev = dummy
    tail = head
    next = head.next
    groupLength = 1

    def getTailAndLength(head: ListNode | None, groupLength: int) -> tuple[ListNode | None, int]:
      length = 1
      tail = head
      while length < groupLength and tail.next:
        tail = tail.next
        length += 1
      return tail, length

    def reverse(head: ListNode | None) -> ListNode | None:
      prev = None
      while head:
        next = head.next
        # 2. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
        head.next = prev
        prev = head
        head = next
      return prev

    while True:
      if groupLength % 2 == 1:
        # 3. 把 prev 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        prev.next = head
        prev = tail
      else:
        tail.next = None
        prev.next = reverse(head)
        # Prev -> (tail -> ... -> head) -> next -> ...
        # 4. 样例 1 中的一步  next=None → head.next=None。
        head.next = next
        prev = head
      if not next:
        break
      head = next
      tail, length = getTailAndLength(head, groupLength + 1)
      next = tail.next
      groupLength = length

    return dummy.next

Solution = SolutionV1
