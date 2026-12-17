# LeetCode 2487 · 从链表中移除节点 / Remove Nodes From Linked List · Medium
# 配套笔记  ../LT_2487_链表_从链表中移除节点.md
# 手算样例 1（参数列表 → 参考结果）  [[5,2,13,3,8]] → [13,8]
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #795
# https://leetcode.cn/problems/remove-nodes-from-linked-list/
# 单调栈（数组辅助）、单调栈（链表原地）、Convert To Array
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2487.Remove%20Nodes%20From%20Linked%20List/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-nodes-from-linked-list.md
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

# 解法 1 · 单调栈（数组辅助）
# 删除所有右侧存在更大值的节点，即保留从右看的单调递减序列。 $n ≤ 10^5$，先把值放入数组，再维护从底到顶递减的栈，最后按栈重建链表。 先将链表中的节点值存入数组 $nums$，再遍历 $nums$，维护一个从栈底到栈顶单调递减的栈 $stk$。若当前元素比栈顶大，就弹出栈顶，直到当前值不大于栈顶，再入栈。最后按栈底到栈顶重建链表。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2487.Remove%20Nodes%20From%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        nums = []
        while head:
            # 1. 样例 1 中的一步  head.val=8, head=8, nums=[5,2,13,3] → nums=[5,2,13,3,8]。
            nums.append(head.val)
            head = head.next
        stk = []
        for v in nums:
            while stk and stk[-1] < v:
                stk.pop()
            stk.append(v)
        # 2. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode()
        head = dummy
        for v in stk:
            head.next = ListNode(v)
            head = head.next
        return dummy.next

# 解法 2 · 单调栈（链表原地）
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 方法一额外用了值数组与新节点。改为在原链表上维护节点栈：当前值更大则弹栈，再把新的栈顶 $next$ 接到当前节点。虚拟头初值为 $+\infty$，避免空栈。 不使用数组，直接遍历链表，维护从栈底到栈顶单调递减的节点栈。当前值更大时弹出栈顶；若栈非空，把栈顶的 $next$ 指向当前节点，否则接到虚拟头节点后面。然后将当前节点入栈。遍历结束后返回虚拟头节点的 $next$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2487.Remove%20Nodes%20From%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode(inf, head)
        cur = head
        stk = [dummy]
        while cur:
            while stk[-1].val < cur.val:
                stk.pop()
            stk[-1].next = cur
            stk.append(cur)
            cur = cur.next
        return dummy.next

# 解法 3 · 转存数组后排序
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# A node should be removed if there exists a larger value somewhere to its right. To check this efficiently, we first convert the linked list into an array. Then we traverse the array from right to left, keeping track of the maximum value seen so far. Any node with a value smaller than this running maximum gets removed by adjusting the previous node's pointer.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-nodes-from-linked-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV3:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        cur, arr = head, [ListNode(0, head)]
        while cur:
            arr.append(cur)
            cur = cur.next

        rightMaxi = ListNode(0, None)
        for i in range(len(arr) - 1, 0, -1):
            if rightMaxi.val > arr[i].val:
                arr[i - 1].next = rightMaxi
            else:
                rightMaxi = arr[i]

        return arr[0].next

Solution = SolutionV1
