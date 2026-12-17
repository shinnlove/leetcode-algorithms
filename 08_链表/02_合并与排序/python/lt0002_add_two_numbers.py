# LeetCode 2 · 两数相加 / Add Two Numbers · Medium
# 配套笔记  ../LT_0002_链表_两数相加.md
# 手算样例 1（参数列表 → 参考结果）  [[2,4,3],[5,6,4]] → [7,0,8]
# 自测  两个链表长度可以不同。即使刚好同时走完，末尾仍可能有进位，例如 [9] 加 [1] 得 [0,1]。
# 08_链表 / 02_合并与排序 · 全局 #29
# https://leetcode.cn/problems/add-two-numbers/
# 迭代逐位加法、携带进位的递归、按四位十进制分块加法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0002.Add%20Two%20Numbers/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers.md
# 本版依据题面条件独立编写
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 迭代逐位加法
# 题目已经将个位放在链表头部，按位逆序存放，本质上就是竖式加法。若先把链表转成整数再相加，反而绕开了这一结构，也需要处理大整数。 两条链的长度可能不同，最高位还可能产生额外进位。每一位都是「当前两位数字（缺省为 $0$）与进位 $carry$ 之和」，再拆出个位和新的进位。从哑节点依次接上答案节点，两个指针同步前进；循环条件应为 $l_1$、 $l_2$ 或 $carry$ 仍未结束，否则像 $[9] + [1]$ 这样的情况会丢失最后的进位。
# 时间复杂度 O(max(m, n))，空间复杂度 O(1)。其中 m 和 n 分别为两个链表的长度。我们需要遍历两个链表的全部位置，而处理每个位置只需要 O(1) 的时间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0002.Add%20Two%20Numbers/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def addTwoNumbers(
        self, l1: Optional[ListNode], l2: Optional[ListNode]
    ) -> Optional[ListNode]:
        # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = ListNode()
        carry, curr = 0, dummy
        while l1 or l2 or carry:
            # 2. 样例 1 中的一步  l1=2→4→3, l1.val=2, l2=5→6→4 → s=7。
            s = (l1.val if l1 else 0) + (l2.val if l2 else 0) + carry
            carry, val = divmod(s, 10)
            curr.next = ListNode(val)
            curr = curr.next
            l1 = l1.next if l1 else None
            l2 = l2.next if l2 else None
        return dummy.next

# 解法 2 · 携带进位的递归
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# We add the two linked lists exactly like adding two numbers on paper. Each node contains one digit, and since the lists are stored in reverse order, the head contains the ones place — making addition easy. At every step: 1. Take a digit from `l1` (or `0` if it's finished) 2. Take a digit from `l2` (or `0` if it's finished) 3. Add them with the incoming `carry` 4. Create a new node for the current digit (`sum % 10`) 5. Pass …
# 时间: O(max(m, n)) 空间: O(max(m, n))
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-two-numbers.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class SolutionV2:
    def add(self, l1: Optional[ListNode], l2: Optional[ListNode], carry: int) -> Optional[ListNode]:
        if not l1 and not l2 and carry == 0:
            return None

        v1 = l1.val if l1 else 0
        v2 = l2.val if l2 else 0

        carry, val = divmod(v1 + v2 + carry, 10)

        next_node = self.add(
            l1.next if l1 else None,
            l2.next if l2 else None,
            carry
        )
        return ListNode(val, next_node)

    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        return self.add(l1, l2, 0)

# 解法 3 · 按四位十进制分块加法
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 把相邻四个逆序数字打包成一个万进制块。以 10000 为基数进位，拆回链表时每个非最高块必须输出四位，包括零。
# 设较长链长为 n。三种实现均为 O(n) 时间、O(n) 辅助空间。
# 本版依据题面条件独立编写
class SolutionV3:
    def addTwoNumbers(self, l1, l2):
        def blocks(node):
            out = []
            while node:
                val, scale = 0, 1
                for _ in range(4):
                    if not node: break
                    val += node.val * scale; scale *= 10; node = node.next
                out.append(val)
            return out
        a, b = blocks(l1), blocks(l2)
        c, carry = [], 0
        for i in range(max(len(a),len(b))):
            total = carry + (a[i] if i<len(a) else 0) + (b[i] if i<len(b) else 0)
            carry, val = divmod(total,10000); c.append(val)
        if carry: c.append(carry)
        # 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
        dummy = tail = ListNode(0)
        for i,val in enumerate(c):
            for j in range(4):
                val,digit = divmod(val,10); tail.next=ListNode(digit); tail=tail.next
                if i==len(c)-1 and not val: break
        return dummy.next

Solution = SolutionV1
