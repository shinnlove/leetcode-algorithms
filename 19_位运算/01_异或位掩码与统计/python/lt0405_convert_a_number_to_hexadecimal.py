# LeetCode 405 · 数字转换为十六进制数 / Convert a Number to Hexadecimal · Easy
# 配套笔记  ../LT_0405_位运算_数字转换为十六进制数.md
# 手算样例 1（参数列表 → 参考结果）  [26] → "1a"
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #993
# https://leetcode.cn/problems/convert-a-number-to-hexadecimal/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0405.Convert%20a%20Number%20to%20Hexadecimal/README.md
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

# 解法 1 · 依次提取十六进制数位
# 补码 $32$ 位整数转十六进制，负数亦按位解释。逐位模拟十进制转码需要处理符号，不如直接按 $4$ 位一组取出。 从高到低共 $8$ 组，每组与 `0xF` 得到 $0$– $15$，再映射到字符表。跳过尚未写出的前导零； $0$ 单独返回。 从高位开始扫描，才能在不反转缓冲区的前提下丢掉前导零。
# b 位机器整数每次取 4 位，时间 O(b)，输出 O(b)，除结果外辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0405.Convert%20a%20Number%20to%20Hexadecimal/README.md
class SolutionV1:
    def toHex(self, num: int) -> str:
        if num == 0:
            return '0'
        chars = '0123456789abcdef'
        s = []
        for i in range(7, -1, -1):
            x = (num >> (4 * i)) & 0xF
            if s or x != 0:
                # 样例 1 中的一步  chars[1]="1", x=1, s=[] → s=["1"]。
                s.append(chars[x])
        return ''.join(s)

Solution = SolutionV1



# 解法 2 · Python解法
# 二刷的时候使用的是Python解法，这个解法对负数的处理方式是加上2的31次方，这样也就变成了题目要求的补码形式。
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/405.%20Convert%20a%20Number%20to%20Hexadecimal%20%E6%95%B0%E5%AD%97%E8%BD%AC%E6%8D%A2%E4%B8%BA%E5%8D%81%E5%85%AD%E8%BF%9B%E5%88%B6%E6%95%B0.md
class SolutionV2(object):
    def toHex(self, num):
        """
        :type num: int
        :rtype: str
        """
        if num == 0:
            return "0"
        res = ""
        # 边界自测  令 num 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if num < 0:
            num += 1 << 32
        while num != 0:
            last = num % 16
            if last < 10:
                res = str(last) + res
            else:
                res = chr(last - 10 + ord('a')) + res
            num //= 16
        return res
