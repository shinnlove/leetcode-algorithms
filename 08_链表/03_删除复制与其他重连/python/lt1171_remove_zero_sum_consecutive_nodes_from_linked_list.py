# LeetCode 1171 · 从链表中删去总和值为零的连续节点 / Remove Zero Sum Consecutive Nodes from Linked List · Medium
# 配套笔记  ../LT_1171_链表_从链表中删去总和值为零的连续节点.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,-3,3,1]] → [3,1]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #1081
# https://leetcode.cn/problems/remove-zero-sum-consecutive-nodes-from-linked-list/
# 前缀和 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1171.Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List/README.md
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

# 解法 1 · 前缀和 + 哈希表
# 连续结点和为 $0$ 当且仅当两处前缀和相等。若每次找到一段就删再重扫，最坏多次遍历。先扫一遍，哈希表记下每个前缀和最后出现的结点；再扫一遍，把 $cur.next$ 接到该前缀和最后结点的后继，中间段落被一次性跳过。哑结点处理从头开始的零和段。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1171.Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def removeZeroSumSublists(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode(next=head)
        last = {}
        s, cur = 0, dummy
        while cur:
            # 2. 本轮对 s 的贡献是 cur.val。手推时保留累加前后的两个值，检查是否多算了一次。
            s += cur.val
            last[s] = cur
            cur = cur.next
        s, cur = 0, dummy
        while cur:
            s += cur.val
            # 3. 样例 1 中的一步  last[3].next=1, last[3]=3→1, s=3 → cur.next=1。
            cur.next = last[s].next
            cur = cur.next
        return dummy.next

Solution = SolutionV1



# 解法 2 · 前缀和
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1171.%20Remove%20Zero%20Sum%20Consecutive%20Nodes%20from%20Linked%20List
class SolutionV2:
  def removeZeroSumSublists(self, head: ListNode) -> ListNode:
    # 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
    dummy = ListNode(0, head)
    prefix = 0
    prefixToNode = {0: dummy}

    while head:
      prefix += head.val
      prefixToNode[prefix] = head
      head = head.next

    prefix = 0
    head = dummy

    while head:
      prefix += head.val
      head.next = prefixToNode[prefix].next
      head = head.next

    return dummy.next
