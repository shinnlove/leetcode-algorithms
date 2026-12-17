# LeetCode 622 · 设计循环队列 / Design Circular Queue · Medium
# 配套笔记  ../LT_0622_数据结构设计_设计循环队列.md
# 环形数组用头指针和长度区分空满。
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #424
# https://leetcode.cn/problems/design-circular-queue/
# 数组模拟、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0622.Design%20Circular%20Queue/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-circular-queue.md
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

# 解法 1 · 数组模拟
# 循环队列要在定长数组上 $O(1)$ 入队出队，并区分空与满。只用头尾指针时，二者相等会歧义。 另存 $size$：队头为 $front$，队尾写在 $(front+size)\bmod k$。空满直接看 $size$ 与容量，取尾用 $(front+size-1)\bmod k$。 我们可以使用一个长度为 $k$ 的数组 $q$ 来模拟循环队列，用一个指针 $front$ 记录队首元素的位置，初始时队列为空，而 $front$ 为 $0$。另外，我们用一个变量 $size$ 记录队列中元素的个数，初始时 $size$ 为 $0$。 调用 `enQueue` 方法时，我们首先检查队列是否已满，即 $size = k$，如果满了则直接返回 $false$。否则，我们将元素插入到 $(front + size) \bmod k$ 的位置，然后 $size = size + 1$，表示队列中元素的个数增加了 $1$。最后返回 $true$。
# 时间复杂度方面，以上操作的时间复杂度均为 O(1)。空间复杂度为 O(k)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0622.Design%20Circular%20Queue/README.md
class MyCircularQueueV1:
    def __init__(self, k: int):
        self.q = [0] * k
        self.size = 0
        self.capacity = k
        self.front = 0

    def enQueue(self, value: int) -> bool:
        if self.isFull():
            return False
        self.q[(self.front + self.size) % self.capacity] = value
        self.size += 1
        return True

    def deQueue(self) -> bool:
        if self.isEmpty():
            return False
        self.front = (self.front + 1) % self.capacity
        self.size -= 1
        return True

    def Front(self) -> int:
        return -1 if self.isEmpty() else self.q[self.front]

    def Rear(self) -> int:
        if self.isEmpty():
            return -1
        return self.q[(self.front + self.size - 1) % self.capacity]

    def isEmpty(self) -> bool:
        return self.size == 0

    def isFull(self) -> bool:
        return self.size == self.capacity


# Your MyCircularQueueV1 object will be instantiated and called as such:
# obj = MyCircularQueueV1(k)
# param_1 = obj.enQueue(value)
# param_2 = obj.deQueue()
# param_3 = obj.Front()
# param_4 = obj.Rear()
# param_5 = obj.isEmpty()
# param_6 = obj.isFull()

# 解法 2 · 枚举所有候选
# The simplest approach is to use a dynamic array and treat it like a regular queue. We add elements to the back and remove from the front. While this works, removing from the front requires shifting all remaining elements, making it inefficient. We check the array size against the capacity to determine if the queue is full.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-circular-queue.md
class MyCircularQueueV2:

    def __init__(self, k: int):
        self.q = []
        self.k = k

    def enQueue(self, value: int) -> bool:
        if len(self.q) == self.k:
            return False
        self.q.append(value)
        return True

    def deQueue(self) -> bool:
        if not self.q:
            return False
        self.q.pop(0)
        return True

    def Front(self) -> int:
        if self.q:
            return self.q[0]
        return -1

    def Rear(self) -> int:
        if self.q:
            return self.q[-1]
        return -1

    def isEmpty(self) -> bool:
        return len(self.q) == 0

    def isFull(self) -> bool:
        return len(self.q) == self.k

MyCircularQueue = MyCircularQueueV1
