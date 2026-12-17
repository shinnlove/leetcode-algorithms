# LeetCode 946 · 验证栈序列 / Validate Stack Sequences · Medium
# 配套笔记  ../LT_0946_栈与队列_验证栈序列.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],[4,5,3,2,1]] → true
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #725
# https://leetcode.cn/problems/validate-stack-sequences/
# 栈模拟、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0946.Validate%20Stack%20Sequences/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-stack-sequences.md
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

# 解法 1 · 栈模拟
# 判断 $popped$ 是否为某次入栈顺序下的合法出栈。元素互不相同，按 $pushed$ 入栈，栈顶与下一个应出元素相等就弹出。能弹出全部则序列合法。 我们遍历 $pushed$ 数组，对于当前遍历到的元素 $x$，我们将其压入栈 $stk$ 中，然后判断栈顶元素是否和 $popped$ 数组中下一个要弹出的元素相等，如果相等，我们就将栈顶元素弹出并将 $popped$ 数组中下一个要弹出的元素的索引 $i$ 加一。最后，如果要弹出的元素都能按照 $popped$ 数组的顺序弹出，返回 $true$，否则返回 $false$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 pushed 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0946.Validate%20Stack%20Sequences/README.md
class SolutionV1:
    def validateStackSequences(self, pushed: list[int], popped: list[int]) -> bool:
        stk = []
        i = 0
        for x in pushed:
            # 样例 1 中的一步  x=1, stk=[] → stk=[1]。
            stk.append(x)
            while stk and stk[-1] == popped[i]:
                stk.pop()
                i += 1
        return i == len(popped)

# 解法 2 · 双指针
# Instead of using a separate stack, we can reuse the `pushed` array itself as the stack. The left portion of the array acts as our stack, eliminating the need for extra space. This works because as we process elements, we overwrite positions that are no longer needed.
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-stack-sequences.md
class SolutionV2:
    def validateStackSequences(self, pushed: List[int], popped: List[int]) -> bool:
        l = r = 0
        for num in pushed:
            pushed[l] = num
            l += 1
            while l > 0 and pushed[l - 1] == popped[r]:
                r += 1
                l -= 1
        return l == 0

Solution = SolutionV1
