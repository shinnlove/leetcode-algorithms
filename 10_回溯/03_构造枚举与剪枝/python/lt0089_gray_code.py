# LeetCode 89 · 格雷编码 / Gray Code · Medium
# 配套笔记  ../LT_0089_回溯_格雷编码.md
# 手算样例 1（参数列表 → 参考结果）  [2] → [0,1,3,2]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1234
# https://leetcode.cn/problems/gray-code/
# 二进制码转格雷码
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0089.Gray%20Code/README.md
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

# 解法 1 · 二进制码转格雷码
# 从 $0$ 出发回溯，每次翻转一个尚未使用的比特，直到得到 $2^n$ 个数，可以构造出一条格雷码序列。 $n ≤ 16$ 搜索能完成，但要显式判重，还要保证首尾也只差一位。 其实不必搜索。二进制反射格雷码有闭式： $i$ 对应 $i \oplus (i \gg 1)$。该公式保证相邻整数的码只差一位，且 $0$ 与 $2^n - 1$ 也只差最高位。 因此直接把 $[0, 2^n)$ 映射过去即可得到答案。
# 时间复杂度 O(2^n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0089.Gray%20Code/README.md
class SolutionV1:
    def grayCode(self, n: int) -> list[int]:
        return [i ^ (i >> 1) for i in range(1 << n)]

Solution = SolutionV1



# 解法 2 · 哈希计数
# 这个题目是属于回溯法的题目。但是，查了一下百度百科的格雷码，根本用不到回溯啊摔！！ 下面是百度百科告诉的如何求n位的格雷码的方法。 > 递归生成码表 > > 这种方法基于格雷码是反射码的事实，利用递归的如下规则来构造： > > 1. 1位格雷码有两个码字 > 2. (n+1)位格雷码中的前2n个码字等于n位格雷码的码字，按顺序书写，加前缀0 > 3. (n+1)位格雷码中的后2n个码字等于n位格雷码的码字，按逆序书写，加前缀1 > 4. n+1位格雷码的集合 = n位格雷码集合(顺序)加前缀0 + n位格雷码集合(逆序)加前缀1 简言之就是递归。第（n+1）位的格雷码序列=（'0'+第n位的正序） + （'1'+第n位的逆序） 题目中说了n是非负数，当n=0的时候，返回[0]即可。 所以循环版本：
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/89.%20Gray%20Code%20%E6%A0%BC%E9%9B%B7%E7%BC%96%E7%A0%81.md
class SolutionV2(object):
    def grayCode(self, n):
        """
        :type n: int
        :rtype: List[int]
        """
        grays = dict()
        grays[0] = ['0']
        grays[1] = ['0', '1']
        for i in range(2, n + 1):
            n_gray = []
            for pre in grays[i - 1]:
                n_gray.append('0' + pre)
            for pre in grays[i - 1][::-1]:
                n_gray.append('1' + pre)
            grays[i] = n_gray
        return map(lambda x: int(x, 2), grays[n])



# 解法 3 · 位运算
# 时间 O(2^n)，空间 O(2^n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/89.%20Gray%20Code
class SolutionV3:
  def grayCode(self, n: int) -> list[int]:
    ans = [0]

    for i in range(n):
      for j in reversed(range(len(ans))):
        ans.append(ans[j] | 1 << i)

    return ans
