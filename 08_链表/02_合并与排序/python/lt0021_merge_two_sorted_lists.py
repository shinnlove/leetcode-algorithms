# LeetCode 21 · 合并两个有序链表 / Merge Two Sorted Lists · Easy
# 配套笔记  ../LT_0021_链表_合并两个有序链表.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,4],[1,3,4]] → [1,1,2,3,4,4]
# 自测  某条链先结束时，另一条链的剩余部分仍然有序，应保留整个尾段。
# 08_链表 / 02_合并与排序 · 全局 #40
# https://leetcode.cn/problems/merge-two-sorted-lists/
# 迭代、递归、最小堆归并多个有序来源
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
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

# 解法 1 · 迭代
# 递归合并需要线性时间，最坏情况下调用栈也随节点数线性增长。我们可以用常数额外空间完成同一选择过程。 注意到每一步仍是比较两个头、接上较小者。设置虚拟头与尾指针，在循环中反复执行这一选择，直至某一条耗尽，再把另一条剩余部分接到尾部即可。时间复杂度与递归合并相同，空间降至 $O(1)$。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别为两个链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def mergeTwoLists(
        self, list1: Optional[ListNode], list2: Optional[ListNode]
    ) -> Optional[ListNode]:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode()
        curr = dummy
        while list1 and list2:
            if list1.val <= list2.val:
                # 2. 把 curr 的后继改为 list1。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                curr.next = list1
                list1 = list1.next
            else:
                # 3. 把 curr 的后继改为 list2。在这里断开旧边前，确认原后继仍可通过其他变量找到。
                curr.next = list2
                list2 = list2.next
            # 4. 样例 1 中的一步  curr.next=1→2→4, curr=0→1→2→4 → curr=1→2→4。
            curr = curr.next
        curr.next = list1 or list2
        return dummy.next

# 解法 2 · 递归
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 两条链表均已按非递减排列。若取出全部节点值再排序并重建，时间复杂度为 $O((m+n) log(m+n))$，且没有利用有序这一条件。 合并时，答案的下一个节点必为当前两个头结点中的较小者。选定之后，剩余部分仍是两条有序链表，与原问题同构；若其中一侧已空，则另一侧整段即为剩余结果。 因此问题具有最优子结构，可以用递归求解：每次留下较小的头，再合并两条剩余链表。递归深度与节点总数同阶，本题长度不超过 $50$，额外空间 $O(m+n)$ 可以接受。
# 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为两个链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0021.Merge%20Two%20Sorted%20Lists/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def mergeTwoLists(
        self, list1: Optional[ListNode], list2: Optional[ListNode]
    ) -> Optional[ListNode]:
        # 处理 list1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if list1 is None or list2 is None:
            return list1 or list2
        if list1.val <= list2.val:
            list1.next = self.mergeTwoLists(list1.next, list2)
            return list1
        else:
            list2.next = self.mergeTwoLists(list1, list2.next)
            return list2

# 解法 3 · 最小堆归并多个有序来源
# 堆中每条未耗尽的链只保留一个头节点。弹出最小头后补入其后继，直接复用原节点。这一实现可原样扩展到第 23 题。
# 两条链时间 O(n+m)，堆最多 2 个节点。扩至 k 条链为 O(N log k)、O(k)。
# 本版依据题面条件独立编写
class SolutionV3:
    def mergeTwoLists(self, list1, list2):
        heap = []
        for stream, node in enumerate((list1, list2)):
            if node: heappush(heap, (node.val, stream, node))
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = tail = ListNode(0)
        while heap:
            _, stream, node = heappop(heap)
            if node.next: heappush(heap, (node.next.val, stream, node.next))
            # 2. 把 tail 的后继改为 node。在这里断开旧边前，确认原后继仍可通过其他变量找到。
            tail.next = node
            tail = node
        return dummy.next

Solution = SolutionV1
