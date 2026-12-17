# LeetCode 402 · 移掉 K 位数字 / Remove K Digits · Medium
# 配套笔记  ../LT_0402_栈与队列_移掉_K_位数字.md
# 删 K 位时尽量弹出前面的较大数字。
# 手算样例 1（参数列表 → 参考结果）  ["1432219",3] → "1219"
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #215
# https://leetcode.cn/problems/remove-k-digits/
# 贪心算法、双指针、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0402.Remove%20K%20Digits/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-k-digits.md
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

# 解法 1 · 贪心算法
# 删除 $k$ 位后希望剩下的数字最小。相同位数的大小由最高不同位决定，因此应从高位起尽量丢掉左侧偏大的数字。 从左到右维护单调不降栈：当前位更小则弹出栈顶，相当于删掉更高位的大数，并消耗一次删除额度。删满 $k$ 位后截取剩余长度，再去掉前导零。 扫描必须自左向右：只有先删掉左侧较大数字，右侧较小数字才能进入更高位。 前置知识：两个相同位数的数字大小关系取决于第一个不同位的数的大小。 基本的思路如下： - 从左到右遍历数组元素； - 对于遍历到的当前元素，选择保留； - 但可以选择性丢弃前面的相邻元素，丢弃与否取决于当前元素和前面相邻元素的大小； - 根据前置知识可知当当前元素小于前面相邻元素时可以移除前面相邻的元素。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0402.Remove%20K%20Digits/README.md
class SolutionV1:
    def removeKdigits(self, num: str, k: int) -> str:
        stk = []
        # 样例 1 中的一步  num="1432219", k=3 → remain=4。
        remain = len(num) - k
        for c in num:
            while k and stk and stk[-1] > c:
                stk.pop()
                k -= 1
            stk.append(c)
        return ''.join(stk[:remain]).lstrip('0') or '0'

# 解法 2 · 双指针
# Instead of using a separate stack, we can simulate stack behavior in place using two pointers. The left pointer `l` represents the top of our virtual stack, while the right pointer `r` scans through the input. When we see a smaller digit, we backtrack `l` to remove larger digits, then place the current digit. This achieves the same greedy logic with better space efficiency.
# 时间: O(n) 空间: O(1) or O(n) depending on the language.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-k-digits.md
class SolutionV2:
    def removeKdigits(self, num: str, k: int) -> str:
        l = 0
        num = list(num)

        for r in range(len(num)):
            while l > 0 and k > 0 and num[l - 1] > num[r]:
                l -= 1
                k -= 1
            num[l] = num[r]
            l += 1

        l -= k
        i = 0
        while i < l and num[i] == '0':
            i += 1
        res = ''.join(num[i:l])
        return res if res else '0'

# 解法 3 · 枚举所有候选
# To make the smallest possible number, we want smaller digits to appear earlier. If a digit is followed by a smaller digit, removing the larger one produces a smaller result. We repeatedly find the first position where a digit is greater than its successor and remove it. After `k` removals, we strip leading zeros and return the result.
# 时间: O(n * k) 空间: O(1) or O(n) depending on the language.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-k-digits.md
class SolutionV3:
    def removeKdigits(self, num: str, k: int) -> str:
        num = list(num)
        while k:
            i = 1
            while i < len(num) and num[i] >= num[i - 1]:
                i += 1
            num.pop(i - 1)
            k -= 1

        i = 0
        while i < len(num) and num[i] == '0':
            i += 1

        num = num[i:]
        return ''.join(num) if num else '0'

Solution = SolutionV1
