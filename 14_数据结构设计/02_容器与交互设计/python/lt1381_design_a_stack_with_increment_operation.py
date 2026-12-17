# LeetCode 1381 · 设计一个支持增量操作的栈 / Design a Stack With Increment Operation · Medium
# 配套笔记  ../LT_1381_数据结构设计_设计一个支持增量操作的栈.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #907
# https://leetcode.cn/problems/design-a-stack-with-increment-operation/
# 数组模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1381.Design%20a%20Stack%20With%20Increment%20Operation/README.md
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
# $increment$ 要把栈底 $k$ 个元素都加 $val$。若每次扫描栈内，三种操作各 $10^3$ 次尚可，但可以做到 $O(1)$：差分数组 $add[i]$ 表示位置 $i$ 及以下应加的增量。增量记在第 $min(k,size)-1$ 位；弹出时把该位增量传给下一层并清零，使懒标记随出栈下沉。 我们可以用一个数组 $stk$ 来模拟栈，用一个整数 $i$ 表示下一个入栈的元素位置。另外，我们还需要一个数组 $add$ 来记录每个位置上的增量累加值。 调用 $push(x)$ 时，如果 $i \lt maxSize$，我们将 $x$ 放入 $stk[i]$ 中，并将 $i$ 加一。 调用 $pop()$ 时，如果 $i ≤ 0$，说明栈为空，返回 $-1$。否则我们将 $i$ 减一，答案为 $stk[i] + add[i]$，然后我们将 $add[i - 1]$ 加上 $add[i]$，并将 $add[i]$ 清零。最后返回答案。
# 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 是栈的最大容量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1381.Design%20a%20Stack%20With%20Increment%20Operation/README.md
class CustomStackV1:
    def __init__(self, maxSize: int):
        self.stk = [0] * maxSize
        self.add = [0] * maxSize
        self.i = 0

    def push(self, x: int) -> None:
        if self.i < len(self.stk):
            self.stk[self.i] = x
            self.i += 1

    def pop(self) -> int:
        if self.i <= 0:
            return -1
        self.i -= 1
        ans = self.stk[self.i] + self.add[self.i]
        if self.i > 0:
            self.add[self.i - 1] += self.add[self.i]
        self.add[self.i] = 0
        return ans

    def increment(self, k: int, val: int) -> None:
        i = min(k, self.i) - 1
        # 边界自测  令 i 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if i >= 0:
            self.add[i] += val


# Your CustomStackV1 object will be instantiated and called as such:
# obj = CustomStackV1(maxSize)
# obj.push(x)
# param_2 = obj.pop()
# obj.increment(k,val)

CustomStack = CustomStackV1
