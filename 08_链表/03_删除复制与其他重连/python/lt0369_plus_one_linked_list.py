# LeetCode 369 · 给单链表加一 / Plus One Linked List · Medium
# 配套笔记  ../LT_0369_链表_给单链表加一.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [1,2,4]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #1452
# https://leetcode.cn/problems/plus-one-linked-list/
# 链表遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0369.Plus%20One%20Linked%20List/README.md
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

# 解法 1 · 链表遍历
# 链表表示的非负整数加一。转成数组再重建需 $O(n)$ 额外空间。进位只影响末尾连续的 $9$。 设哑结点以免最高位进位丢头。一次扫描记下最后一个非 $9$，将其加一，其后一律置 $0$。若哑结点变为 $1$ 则它就是新头。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0369.Plus%20One%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def plusOne(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode(0, head)
        target = dummy
        while head:
            if head.val != 9:
                target = head
            # 2. 样例 1 中的一步  head.next=2→3, head=1→2→3 → head=2→3。
            head = head.next
        target.val += 1
        target = target.next
        while target:
            target.val = 0
            target = target.next
        return dummy if dummy.val else dummy.next

Solution = SolutionV1



# 解法 2 · 迭代
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/369.%20Plus%20One%20Linked%20List
class SolutionV2:
  def plusOne(self, head: ListNode) -> ListNode:
    if not head:
      return ListNode(1)
    if self._addOne(head) == 1:
      return ListNode(1, head)
    return head

  def _addOne(self, node: ListNode) -> int:
    carry = self._addOne(node.next) if node.next else 1
    summ = node.val + carry
    node.val = summ % 10
    return summ // 10
