# LeetCode 143 · 重排链表 / Reorder List · Medium
# 配套笔记  ../LT_0143_链表_重排链表.md
# 先断开前后半段，再反转后半段。交错拼接时先保存两条链的 next，最后检查尾节点是否指回中间节点。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → [1,4,2,3]
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #188
# https://leetcode.cn/problems/reorder-list/
# 快慢指针 + 反转链表 + 合并链表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0143.Reorder%20List/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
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

# 解法 1 · 快慢指针 + 反转链表 + 合并链表
# 要把链表重排成 $L_0\to L_n\to L_1\to L_{n-1}…$。放进数组按下标重接是 $O(n)$ 空间。 $n≤ 5× 10^4$。 后半段需要倒序穿插到前半段：快慢指针找到中点并断开，反转后半，再与前半交替合并。三次线性扫描，原地完成。 我们先用快慢指针找到链表的中点，然后将链表的后半部分反转，最后将左右两个链表合并。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0143.Reorder%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def reorderList(self, head: Optional[ListNode]) -> None:
        fast = slow = head
        # 1. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
        while fast.next and fast.next.next:
            slow = slow.next
            # 2. 样例 1 中的一步  fast.next.next=3→4, fast.next=2→3→4, fast=1→2→3→4 → fast=3→4。
            fast = fast.next.next

        cur = slow.next
        # 3. 把 slow 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        slow.next = None

        pre = None
        while cur:
            t = cur.next
            # 4. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
            cur.next = pre
            pre, cur = cur, t
        cur = head

        while pre:
            t = pre.next
            pre.next = cur.next
            cur.next = pre
            cur, pre = pre.next, t

# 解法 2 · 枚举所有候选
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# To reorder the linked list in the pattern: L0 → Ln → L1 → L(n−1) → L2 → ... A straightforward approach is to store all nodes in an array. Once stored, we can easily access nodes from both the start and end using two pointers. By alternately linking nodes from the front (index `i`) and back (index `j`), we can reshape the list in the required order.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class SolutionV2:
    def reorderList(self, head: Optional[ListNode]) -> None:
        if not head:
            return

        nodes = []
        cur = head
        while cur:
            nodes.append(cur)
            cur = cur.next

        i, j = 0, len(nodes) - 1
        while i < j:
            nodes[i].next = nodes[j]
            i += 1
            if i >= j:
                break
            nodes[j].next = nodes[i]
            j -= 1

        nodes[i].next = None

Solution = SolutionV1



# 解法 3 · 递归
# This recursive approach reorders the list by pairing nodes from the front and back during the recursion unwind phase. The idea is: - Move to the end of the list using recursion. - On the way back up (unwinding), connect the current node from the end (`cur`) to the corresponding node from the front (`root`). - Advance the front pointer (`root`) step-by-step as recursion unwinds. - Stop when the pointers meet or cross. Recurs…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorder-linked-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class SolutionV3:
    def reorderList(self, head: Optional[ListNode]) -> None:

        def rec(root: ListNode, cur: ListNode) -> ListNode:
            if not cur:
                return root

            root = rec(root, cur.next)
            if not root:
                return None

            tmp = None
            if root == cur or root.next == cur:
                # 1. 把 cur 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                cur.next = None
            else:
                tmp = root.next
                # 2. 把 root 的后继改为 cur。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                root.next = cur
                cur.next = tmp

            return tmp

        head = rec(head, head.next)
