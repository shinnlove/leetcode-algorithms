# LeetCode 160 · 相交链表 / Intersection of Two Linked Lists · Easy
# 配套笔记  ../LT_0160_链表_相交链表.md
# 两指针交换链表起点，用路程相等定位共享节点。
# 手算样例 1（参数列表 → 参考结果）  [8,[4,1,8,4,5],[5,6,1,8,4,5],2,3] → {"unparsed":"Intersected at '8'"}
# 自测  两个节点的值相等不能证明引用相同。请用节点身份判断何时真正相遇。
# 08_链表 / 04_环与交点 · 全局 #124
# https://leetcode.cn/problems/intersection-of-two-linked-lists/
# 双指针、哈希集合、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0160.Intersection%20of%20Two%20Linked%20Lists/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-linked-lists.md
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

# 解法 1 · 双指针
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# 找两链表第一个公共节点。哈希记下一条链再扫另一条是 $O(m+n)$ 时间、 $O(m)$ 空间；进阶要 $O(1)$ 内存。 $m,n≤ 3× 10^4$。 两条指针走完各自的链后改走另一条，路程都是 $a+b$，若有交点则在交点相遇，否则同时走到空。不必先算长度。 我们使用两个指针 $a$, $b$ 分别指向两个链表 $headA$, $headB$。 同时遍历链表，当 $a$ 到达链表 $headA$ 的末尾时，重新定位到链表 $headB$ 的头节点；当 $b$ 到达链表 $headB$ 的末尾时，重新定位到链表 $headA$ 的头节点。 若两指针相遇，所指向的结点就是第一个公共节点。若没相遇，说明两链表无公共节点，此时两个指针都指向 `null`，返回其中一个即可。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是链表 headA 和 headB 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0160.Intersection%20of%20Two%20Linked%20Lists/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None


class SolutionV1:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> ListNode:
        a, b = headA, headB
        while a != b:
            # 样例 1 中的一步  a=4→1→8→4→5, a.next=1→8→4→5, headB=5→6→1→8→4→5 → a=1→8→4→5。
            a = a.next if a else headB
            b = b.next if b else headA
        return a

# 解法 2 · 哈希集合
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# We can use a hash set to store all nodes from the first list. Then, as we traverse the second list, we check if each node exists in the set. The first node found in the set is the intersection point since it is the earliest shared node.
# 时间: O(m + n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-linked-lists.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None
class SolutionV2:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
        nodeSet = set()
        cur = headA
        while cur:
            nodeSet.add(cur)
            cur = cur.next

        cur = headB
        while cur:
            if cur in nodeSet:
                return cur
            cur = cur.next

        return None

# 解法 3 · 枚举所有候选
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# The most straightforward approach is to check every node in the first list against every node in the second list. If two nodes are the same object (not just equal values), we found the intersection point. This works because intersection means the lists share actual node references, not just duplicate values.
# 时间: O(m * n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-linked-lists.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None
class SolutionV3:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
        while headA:
            cur = headB
            while cur:
                if headA == cur:
                    return headA
                cur = cur.next
            headA = headA.next
        return None

Solution = SolutionV1
