# LeetCode 206 · 反转链表 / Reverse Linked List · Easy
# 配套笔记  ../LT_0206_链表_反转链表.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → [5,4,3,2,1]
# 自测  反转 A→B→C 时，改写 B 的后继会失去通往 C 的入口。先保留未处理部分，再改变方向。
# 08_链表 / 01_反转与重连 · 全局 #27
# https://leetcode.cn/problems/reverse-linked-list/
# 头插法、递归、显式栈逆序重新串链
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0206.Reverse%20Linked%20List/README.md
# 本版依据题面条件独立编写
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

# 解法 1 · 头插法
# 把结点依次放入数组再反向重建可行，但只需改指针。头插可在一次遍历中完成反转：当前结点不断插到哑结点之后。 遍历结束时 $dummy.next$ 即为新头，空间为常数。 我们创建一个虚拟头节点 $dummy$，然后遍历链表，将每个节点依次插入 $dummy$ 的下一个节点。遍历结束，返回 $dummy.next$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0206.Reverse%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def reverseList(self, head: ListNode) -> ListNode:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode()
        curr = head
        while curr:
            # 2. 样例 1 中的一步  curr.next=2→3→4→5, curr=1→2→3→4→5 → next=2→3→4→5。
            next = curr.next
            curr.next = dummy.next
            dummy.next = curr
            curr = next
        return dummy.next

# 解法 2 · 递归
# 头插已是线性迭代。也可先递归反转后继链表，再把当前结点接到新尾之后。 指针操作更短，但系统栈占用 $O(n)$ 空间。 递归反转链表的第二个节点到尾部的所有节点，然后 $head$ 插在反转后的链表的尾部。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0206.Reverse%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def reverseList(self, head: ListNode) -> ListNode:
        # 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None or head.next is None:
            return head
        ans = self.reverseList(head.next)
        # 2. 把 next 的后继改为 head。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        head.next.next = head
        head.next = None
        return ans

# 解法 3 · 显式栈逆序重新串链
# 先保存所有节点，再按栈顶顺序重新连接。尾节点必须手工断开，避免保留原 next 链造成环。
# 时间 O(n)，辅助 O(n)。
# 本版依据题面条件独立编写
class SolutionV3:
    def reverseList(self, head):
        # 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None: return None
        nodes = []
        while head:
            nodes.append(head)
            head = head.next
        new_head = tail = nodes.pop()
        while nodes:
            tail.next = nodes.pop()
            tail = tail.next
        # 2. 把 tail 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        tail.next = None
        return new_head

Solution = SolutionV1
