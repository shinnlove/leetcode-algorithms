# LeetCode 504 · 七进制数 / Base 7 · Easy
# 配套笔记  ../LT_0504_字符串专项_七进制数.md
# 手算样例 1（参数列表 → 参考结果）  [100] → "202"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1000
# https://leetcode.cn/problems/base-7/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0504.Base%207/README.md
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
# 七进制转换就是反复除 $7$ 取余。负数可先转绝对值再补符号； $0$ 单独返回。余数序列是低位在前，拼接前需要反转。 除法次数与位数成正比，位数为 $O(log |num|)$，远小于任何更重的字符串模拟。 我们不妨假设 $num$ 大于等于 $0$，那么，如果 $num$ 等于 $0$，只需要返回 $0$ 即可。否则，我们将 $num$ 模 $7$ 的结果保存起来，最后逆序拼接成字符串即可。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是 num 的绝对值大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0504.Base%207/README.md
class SolutionV1:
    def convertToBase7(self, num: int) -> str:
        if num == 0:
            return '0'
        # 1. 边界自测  令 num 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if num < 0:
            return '-' + self.convertToBase7(-num)
        ans = []
        while num:
            # 2. 样例 1 中的一步  num=100, ans=[] → ans=["2"]。
            ans.append(str(num % 7))
            num //= 7
        return ''.join(ans[::-1])

Solution = SolutionV1



# 解法 2 · 逐位计算
# 用数学方法，判断正负之后，逐位求：
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/504.%20Base%207%20%E4%B8%83%E8%BF%9B%E5%88%B6%E6%95%B0.md
class SolutionV2:
    def convertToBase7(self, num):
        """
        :type num: int
        :rtype: str
        """
        if num == 0: return "0"
        res = []
        sign =  num >= 0
        num = abs(num)
        while num != 0:
            res.append(num % 7)
            num //= 7
        return ("" if sign else "-") + "".join(map(str, res[::-1]))
