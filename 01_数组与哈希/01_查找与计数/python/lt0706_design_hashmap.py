# LeetCode 706 · 设计哈希映射 / Design HashMap · Easy
# 配套笔记  ../LT_0706_数组与哈希_设计哈希映射.md
# 从接口设计理解哈希桶与冲突处理。
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #293
# https://leetcode.cn/problems/design-hashmap/
# 静态数组实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0706.Design%20HashMap/README.md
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

# 解法 1 · 静态数组实现
# 需要实现键值映射，键与值均在 $[0, 10^6]$，操作不超过 $10^4$ 次。与哈希集合类似，键可直接当作下标。 开辟长度为 $10^6+1$ 的数组，用 $-1$ 表示缺省。 $put$、 $get$、 $remove$ 分别写成赋值、读取和写回 $-1$，均为 $O(1)$。 值域与键域相同，哨兵 $-1$ 不会与合法值冲突。空间按值域分配，在本题限制下可行。 直接创建一个大小为 $1000001$ 的数组，初始时数组中的每个元素都为 $-1$，表示哈希表中不存在该键值对。 调用 $put$ 方法时，将数组中对应的位置赋值为 `value`；调用 $get$ 方法时，返回数组中对应的位置的值；调用 $remove$ 方法时，将数组中对应的位置赋值为 $-1$。
# 以上操作，时间复杂度均为 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0706.Design%20HashMap/README.md
class MyHashMapV1:
    def __init__(self):
        self.data = [-1] * 1000001

    def put(self, key: int, value: int) -> None:
        self.data[key] = value

    def get(self, key: int) -> int:
        return self.data[key]

    def remove(self, key: int) -> None:
        self.data[key] = -1


# Your MyHashMapV1 object will be instantiated and called as such:
# obj = MyHashMapV1()
# obj.put(key,value)
# param_2 = obj.get(key)
# obj.remove(key)

MyHashMap = MyHashMapV1
