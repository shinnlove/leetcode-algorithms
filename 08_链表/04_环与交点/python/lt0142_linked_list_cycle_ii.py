# LeetCode 142 · 环形链表 II / Linked List Cycle II · Medium
# 配套笔记  ../LT_0142_链表_环形链表_II.md
# 相遇后从头和相遇点同步走到环入口。
# 手算样例 1（参数列表 → 参考结果）  [[3,2,0,-4],1] → {"unparsed":"tail connects to node index 1"}
# 自测  两个节点的值相等不能证明引用相同。请用节点身份判断何时真正相遇。
# 08_链表 / 04_环与交点 · 全局 #140
# https://leetcode.cn/problems/linked-list-cycle-ii/
# 快慢指针、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0142.Linked%20List%20Cycle%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/linked-list-cycle-ii.md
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
# 不但要判断有环，还要返回入环节点。哈希表记下首次出现的节点即可，但进阶要 $O(1)$ 空间。 $n≤ 10^4$。 快慢指针相遇后，一个指针回到头、另一个留在相遇点，两者同速前进，相遇处即入口：头到入口的距离等于相遇点再走回入口的距离。 我们先利用快慢指针判断链表是否有环，如果有环的话，快慢指针一定会相遇，且相遇的节点一定在环中。 如果没有环，快指针会先到达链表尾部，直接返回 `null` 即可。 如果有环，我们再定义一个答案指针 $ans$ 指向链表头部，然后让 $ans$ 和慢指针一起向前走，每次走一步，直到 $ans$ 和慢指针相遇，相遇的节点即为环的入口节点。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是链表中节点的数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0142.Linked%20List%20Cycle%20II/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None


class SolutionV1:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        fast = slow = head
        while fast and fast.next:
            slow = slow.next
            # 1. 快指针一次走两步，先检查快指针本身和它的直接后继是否存在。
            fast = fast.next.next
            if slow == fast:
                # 2. 样例 1 中的一步  head=3→2→0→-4→↩2 → ans=3→2→0→-4→↩2。
                ans = head
                while ans != slow:
                    ans = ans.next
                    slow = slow.next
                return ans

# 解法 2 · 哈希集合
# 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
# If we visit the same node twice, that node must be the start of the cycle. We can track all visited nodes in a set. The first node we encounter that's already in the set is the cycle's entry point. If we reach the end of the list without revisiting any node, there's no cycle.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/linked-list-cycle-ii.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class SolutionV2:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        seen = set()
        cur = head
        while cur:
            if cur in seen:
                return cur
            seen.add(cur)
            cur = cur.next
        return None

Solution = SolutionV1
