# LeetCode 2807 · 在链表中插入最大公约数 / Insert Greatest Common Divisors in Linked List · Medium
# 配套笔记  ../LT_2807_链表_在链表中插入最大公约数.md
# 手算样例 1（参数列表 → 参考结果）  [[18,6,10,3]] → [18,6,6,2,10,1,3]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #1876
# https://leetcode.cn/problems/insert-greatest-common-divisors-in-linked-list/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2807.Insert%20Greatest%20Common%20Divisors%20in%20Linked%20List/README.md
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

# 解法 1 · 模拟
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 只需在每对相邻结点之间插入它们的最大公约数，一次顺序扫描即可完成。用 $pre$、 $cur$ 指向相邻结点，插入新结点后把 $pre$ 移到原 $cur$，继续直到链表结束。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 是链表的长度，而 M 是链表中结点的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2807.Insert%20Greatest%20Common%20Divisors%20in%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def insertGreatestCommonDivisors(
        self, head: Optional[ListNode]
    ) -> Optional[ListNode]:
        pre, cur = head, head.next
        while cur:
            # 样例 1 中的一步  pre.val=18, pre=18→6→10→3, cur.val=6 → x=6。
            x = gcd(pre.val, cur.val)
            pre.next = ListNode(x, cur)
            pre, cur = cur, cur.next
        return head

Solution = SolutionV1



# 解法 2 · 链表
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/insert-greatest-common-divisors-in-linked-list.cpp
# Time:  O(n)
# Space: O(1)

# linked list
class SolutionV2(object):
    def insertGreatestCommonDivisors(self, head):
        """
        :type head: Optional[ListNode]
        :rtype: Optional[ListNode]
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a

        curr = head
        while curr.next:
            curr.next = ListNode(gcd(curr.val, curr.next.val), curr.next)
            curr = curr.next.next
        return head
