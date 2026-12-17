# LeetCode 1441 · 用栈操作构建数组 / Build an Array With Stack Operations · Medium
# 配套笔记  ../LT_1441_栈与队列_用栈操作构建数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3],3] → ["Push","Push","Pop","Push"]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1354
# https://leetcode.cn/problems/build-an-array-with-stack-operations/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1441.Build%20an%20Array%20With%20Stack%20Operations/README.md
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
# 流是 $1,2,\ldots,n$， $target$ 严格递增。对 $target$ 中未出现的数必须 $Push$ 再立刻 $Pop$，出现的数只 $Push$。 用指针 $cur$ 表示下一个读入的数，对每个目标值 $x$，先把空隙填成 Push/Pop，再 Push $x$。 $n≤ 100$，模拟即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 target 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1441.Build%20an%20Array%20With%20Stack%20Operations/README.md
class SolutionV1:
    def buildArray(self, target: list[int], n: int) -> list[str]:
        ans = []
        cur = 1
        for x in target:
            # 边界自测  令 cur 恰好等于 x，不会进入循环体。若改变比较符号，最小反例是什么？
            while cur < x:
                ans.extend(["Push", "Pop"])
                cur += 1
            ans.append("Push")
            cur += 1
        return ans

Solution = SolutionV1
