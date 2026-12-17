# LeetCode 225 · 用队列实现栈 / Implement Stack using Queues · Easy
# 配套笔记  ../LT_0225_栈与队列_用队列实现栈.md
# 队列轮转把新元素放到可先出的位置。
# 手算样例 1（参数列表 → 参考结果）  [["MyStack","push","push","top","pop","empty"],[[],[1],[2],[],[],[]]] → [null,null,null,2,2,false]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #364
# https://leetcode.cn/problems/implement-stack-using-queues/
# 两个队列
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0225.Implement%20Stack%20using%20Queues/README.md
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

# 解法 1 · 两个队列
# 队列只能在队尾入、队头出，栈却要后入先出。若在入栈时就把新元素转到队头，则出栈与读顶都可直接取队首。 为此用 $q_2$ 先收下新元素，再把 $q_1$ 全部接到其后并交换，使 $q_1$ 队首始终为栈顶。 我们使用两个队列 $q_1$ 和 $q_2$，其中 $q_1$ 用于存储栈中的元素，而 $q_2$ 用于辅助实现栈的操作。
# - push 操作：将元素压入 q_2，然后将 q_1 中的元素依次弹出并压入 q_2，最后交换 q_1 和 q_2 的引用。时间复杂度 O(n)。 - pop 操作：直接弹出 q_1 的队首元素。时间复杂度 O(1)。 - top 操作：直接返回 q_1 的队首元素。时间复杂度 O(1)。 - empty 操作：判断 q_1 是否为空。时间复杂度 O(1)。 空间复杂度 O(n)。其中 n 是栈中元素的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0225.Implement%20Stack%20using%20Queues/README.md
class MyStackV1:
    def __init__(self):
        self.q1 = deque()
        self.q2 = deque()

    def push(self, x: int) -> None:
        self.q2.append(x)
        while self.q1:
            self.q2.append(self.q1.popleft())
        self.q1, self.q2 = self.q2, self.q1

    def pop(self) -> int:
        return self.q1.popleft()

    def top(self) -> int:
        return self.q1[0]

    def empty(self) -> bool:
        return len(self.q1) == 0


# Your MyStackV1 object will be instantiated and called as such:
# obj = MyStackV1()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.top()
# param_4 = obj.empty()

MyStack = MyStackV1
