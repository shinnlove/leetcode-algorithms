# LeetCode 556 · 下一个更大元素 III / Next Greater Element III · Medium
# 配套笔记  ../LT_0556_双指针_下一个更大元素_III.md
# 同一下一个排列思路，加上整数溢出检查。
# 手算样例 1（参数列表 → 参考结果）  [12] → 21
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #443
# https://leetcode.cn/problems/next-greater-element-iii/
# 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md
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

# 解法 1 · 双指针
# 要找比 $n$ 大的最小整数，且所用数字是 $n$ 的一个排列。下一个排列算法正好做这件事。 从右找第一个下降位置 $i$（ $cs[i] < cs[i+1]$），再从右找刚好比 $cs[i]$ 大的 $j$，交换后把 $i$ 右侧反转成升序。若不存在下降位置则已是最大排列，返回 $-1$。结果超出 $32$ 位整数也返回 $-1$。 从右找到首次上升位置，与右侧最小更大数字交换，然后反转后缀取得最小尾部。没有上升位置则不存在更大排列；结果超过 int 最大值也返回负一。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
# 时间 O(d)，辅助空间 O(d)，d 为十进制位数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0556.Next%20Greater%20Element%20III/README.md
class SolutionV1:
    def nextGreaterElement(self, n: int) -> int:
        # 1. 样例 1 中的一步  n=12 → cs=["1","2"]。
        cs = list(str(n))
        n = len(cs)
        i, j = n - 2, n - 1
        while i >= 0 and cs[i] >= cs[i + 1]:
            i -= 1
        # 2. 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if i < 0:
            return -1
        while cs[i] >= cs[j]:
            j -= 1
        cs[i], cs[j] = cs[j], cs[i]
        cs[i + 1 :] = cs[i + 1 :][::-1]
        ans = int(''.join(cs))
        return -1 if ans > 2**31 - 1 else ans

Solution = SolutionV1



# 解法 2 · 位运算
# 和[31. Next Permutation][1]解题方式基本一模一样，先找到从后向前数，第一个降序的位置，把此位置后面的翻转。再把这个降序数字和后面第一个比它大的位置交换即可。 > 如果从第n个数字到最后都是递减的并且第n-1个数字小于第n个，说明从第n个数字开始的这段序列是字典序组合的最后一个，在下一个组合中他们要倒序变为字典序第一个，然后从这段序列中找出第一个大于第n-1个数字的数和第n-1个数字交换就可以了。 > > 举个栗子，当前组合为12431，可以看出431是递减的，同时4>2，这样我们把431倒序，组合就变为12134，然后从134中找出第一个大于2的数字和2交换，这样就得到了下一个组合13124。对于完全递减的组合例如4321在倒序之后就可以结束了。 大体和Leetcode的这个解答方式类似： ![此处输入图片的描述][2] 十分需要注意的是，找到了下一个更大的数字，有可能超出了题目中所说的32位的正数。需要额外注意。
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/556.%20Next%20Greater%20Element%20III%20%E4%B8%8B%E4%B8%80%E4%B8%AA%E6%9B%B4%E5%A4%A7%E5%85%83%E7%B4%A0%20III.md
class SolutionV2(object):
    def nextGreaterElement(self, n):
        """
        :type n: int
        :rtype: int
        """
        nums = list(str(n))
        n = len(nums)
        i = n - 1
        while i > 0 and nums[i] <= nums[i - 1]:
            i -= 1
        if i == 0:
            return -1
        self.reverse(nums, i, n - 1)
        for j in range(i, n):
            if nums[j] > nums[i-1]:
                self.swap(nums, i-1, j)
                break
        ans = int("".join(nums))
        if ans > 1 << 31:
            return -1
        else:
            return ans
        
    def reverse(self, nums, i, j):
        """
        contains i and j.
        """
        for k in range(i, (i + j) // 2 + 1):
            self.swap(nums, k, i + j - k)

        
    def swap(self, nums, i, j):
        """
        contains i and j.
        """
        nums[i], nums[j] = nums[j], nums[i]
