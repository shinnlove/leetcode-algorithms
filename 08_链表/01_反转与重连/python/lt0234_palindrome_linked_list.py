# LeetCode 234 · 回文链表 / Palindrome Linked List · Easy
# 配套笔记  ../LT_0234_链表_回文链表.md
# 找中点并反转后半比较，留意是否恢复输入。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1]] → true
# 自测  画出前驱、当前节点和原后继。改写一条链接前，确认余下节点仍然可以找到。
# 08_链表 / 01_反转与重连 · 全局 #107
# https://leetcode.cn/problems/palindrome-linked-list/
# 快慢指针、Convert To Array、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0234.Palindrome%20Linked%20List/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-linked-list.md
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

# 解法 1 · 快慢指针
# 放入数组再比较首尾可行，但要求常数空间。回文关于中点对称，可先找中点、反转后半，再与前半逐一比较。 快慢指针定位中点后原地反转后半段，比较结束后不必恢复。 我们可以先用快慢指针找到链表的中点，接着反转右半部分的链表。然后同时遍历前后两段链表，若前后两段链表节点对应的值不等，说明不是回文链表，否则说明是回文链表。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0234.Palindrome%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        # 1. 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None: return True
        if head is None: return True
        slow, fast = head, head.next
        while fast and fast.next:
            # 2. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
            slow, fast = slow.next, fast.next.next
        pre, cur = None, slow.next
        while cur:
            t = cur.next
            # 3. 改写当前后继使链条反向。下一轮要接着走原来的后继，因此必须保留那条路径。
            cur.next = pre
            pre, cur = cur, t
        while pre:
            if pre.val != head.val:
                return False
            pre, head = pre.next, head.next
        return True

# 解法 2 · 转存数组后排序
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# A palindrome reads the same forwards and backwards. Linked lists only allow forward traversal, making direct comparison difficult. The simplest approach is to convert the linked list to an array where we can use random access. Once we have an array, we can use two pointers from both ends moving toward the center, comparing values as we go.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-linked-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        # 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None: return True
        if head is None: return True
        arr = []
        cur = head
        while cur:
            arr.append(cur.val)
            cur = cur.next

        l, r = 0, len(arr) - 1
        while l < r:
            if arr[l] != arr[r]:
                return False
            l, r = l + 1, r - 1

        return True

# 解法 3 · 栈
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# A stack provides LIFO (last-in-first-out) access. If we push all elements onto a stack and then traverse the list while popping, we compare elements from the front and back simultaneously. This is similar to the array approach but uses a stack to reverse the order of comparison.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/palindrome-linked-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV3:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        # 处理 head 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if head is None: return True
        if head is None: return True
        stack = []
        cur = head

        while cur:
            stack.append(cur.val)
            cur = cur.next

        cur = head
        while cur and cur.val == stack.pop():
            cur = cur.next

        return not cur

Solution = SolutionV1
