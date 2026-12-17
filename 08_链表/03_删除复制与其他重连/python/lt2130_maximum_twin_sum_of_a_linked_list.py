# LeetCode 2130 · 链表最大孪生和 / Maximum Twin Sum of a Linked List · Medium
# 配套笔记  ../LT_2130_链表_链表最大孪生和.md
# 反转一半后计算对应节点最大和。
# 手算样例 1（参数列表 → 参考结果）  [[5,4,2,1]] → 6
# 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
# 08_链表 / 03_删除复制与其他重连 · 全局 #273
# https://leetcode.cn/problems/maximum-twin-sum-of-a-linked-list/
# 模拟、快慢指针 + 反转链表 + 双指针、Convert To Array
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-twin-sum-of-a-linked-list.md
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
# 孪生结点是与对称下标配对的两个值，需要最大和。链表不能按下标随机访问，若反复走链表定位配对，时间为二次。 将值收入数组后，下标 $i$ 与 $n-1-i$ 可直接相加， $n$ 为偶数且至多 $10^5$，线性额外空间可接受。 遍历存入数组，再对前一半下标取 $s[i]+s[-(i+1)]$ 的最大值。 我们可以将链表中的节点值依次存入数组中，然后使用双指针分别指向数组的开头和结尾，计算每对孪生节点的孪生和，取最大值即为答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV1:
    def pairSum(self, head: Optional[ListNode]) -> int:
        s = []
        while head:
            # 样例 1 中的一步  head.val=5, head=5→4→2→1, s=[] → s=[5]。
            s.append(head.val)
            head = head.next
        n = len(s)
        return max(s[i] + s[-(i + 1)] for i in range(n >> 1))

# 解法 2 · 快慢指针 + 反转链表 + 双指针
# 方法一使用了 $O(n)$ 数组。若要求常数空间，则需在链表上完成配对。 快慢指针找到中点后切断，反转后半段，再与前半段同步前进，孪生和即为对应结点值之和。 反转在原地完成，空间降为 $O(1)$。
# 时间复杂度 O(n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2130.Maximum%20Twin%20Sum%20of%20a%20Linked%20List/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV2:
    def pairSum(self, head: Optional[ListNode]) -> int:
        def reverse(head):
            # 1. 哨兵给第一个真实节点补一个前驱，接链时无须为头节点另写一套逻辑。
            dummy = ListNode()
            curr = head
            while curr:
                next = curr.next
                curr.next = dummy.next
                dummy.next = curr
                curr = next
            return dummy.next

        slow, fast = head, head.next
        while fast and fast.next:
            # 2. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
            slow, fast = slow.next, fast.next.next
        pa = head
        q = slow.next
        # 3. 把 slow 的后继改为 None。在这里断开旧边前，确认原后继仍可通过其他变量找到。
        slow.next = None
        pb = reverse(q)
        ans = 0
        while pa and pb:
            ans = max(ans, pa.val + pb.val)
            pa = pa.next
            pb = pb.next
        return ans

# 解法 3 · 转存数组后排序
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# A twin sum pairs the `i`-th node from the start with the `i`-th node from the end. Since linked lists do not support random access, we first convert the list into an array. With an array, we can use two pointers starting at opposite ends to easily compute each twin sum and track the maximum.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-twin-sum-of-a-linked-list.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class SolutionV3:
    def pairSum(self, head: Optional[ListNode]) -> int:
        arr = []
        cur = head
        while cur:
            arr.append(cur.val)
            cur = cur.next

        i, j = 0, len(arr) - 1
        res = 0
        while i < j:
            # res 是滚动维护的历史最大值。新候选 arr[i] + arr[j] 不能改进时保留原值。
            res = max(res, arr[i] + arr[j])
            i, j = i + 1, j - 1

        return res

Solution = SolutionV1
