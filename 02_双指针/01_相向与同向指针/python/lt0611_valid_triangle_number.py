# LeetCode 611 · 有效三角形的个数 / Valid Triangle Number · Medium
# 配套笔记  ../LT_0611_双指针_有效三角形的个数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,3,4]] → 3
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #561
# https://leetcode.cn/problems/valid-triangle-number/
# 排序 + 二分查找、枚举最短边 + 同向双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0611.Valid%20Triangle%20Number/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/611.md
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

# 解法 1 · 排序 + 二分查找
# 三重循环枚举边在 $n≤ 10^3$ 时尚可，但可压到 $O(n^2 log n)$。排序后 $a≤ b≤ c$ 只需 $a+b>c$。 固定较小两边 $i,j$，在右侧二分第一处 $≥ nums[i]+nums[j]$ 的位置，其间下标都可作为第三边。 一个有效三角形需要满足：任意两边之和大于第三边。即： $$a + b \gt c \tag{1}$$ $$a + c \gt b \tag{2}$$ $$b + c \gt a \tag{3}$$ 如果我们将边按从小到大顺序排列，即 $a ≤ b ≤ c$，那么显然 (2)(3) 成立，我们只需要确保 (1) 也成立，就可以形成一个有效三角形。
# 时间复杂度 O(n^2 log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0611.Valid%20Triangle%20Number/README.md
class SolutionV1:
    def triangleNumber(self, nums: list[int]) -> int:
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        ans, n = 0, len(nums)
        for i in range(n - 2):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n - 1):
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                k = bisect_left(nums, nums[i] + nums[j], lo=j + 1) - 1
                # 3. 本轮对 ans 的贡献是 k - j。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += k - j
        return ans

# 解法 2 · 枚举最短边 + 同向双指针
# - 时间复杂度：$O(n^2)$，其中 $n$ 为 $nums$ 的长度。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 枚举最短边 $a$，问题变成计算满足 $c-b<a$ 的 $(b,c)$ 个数。 这个条件意味着，当 $a$ 固定不变时，$b$ 和 $c$ 不能隔太远。 这可以用同向双指针解决，原理见 滑动窗口【基础算法精讲 03】。 1. 枚举 $a=nums[i]$，其中 $i=0,1,2,\ldots,n-3$。 2. 如果 $a=0$，则跳过。 3. 现在计算，对于 $k=i+2,i+3,\ldots,n-1$，有多少个符合要求的 $j$？。 4. 枚举 $k$ 的同时，维护指针 $j$，初始值为 $i+1$。 5. 如果发现 $nums[k]-nums[j]≥ a$，说明 $b$ 和 $c$ 隔太远了，那么把 $j$ 不断加一，直到 $c-b<a$，也就是 $nums[k]-nums[j]< a$ 为止。
# 时间复杂度：O(n^2)，其中 n 为 nums 的长度。里面的二重循环，由于 j 一直在增大，所以里面的二重循环的时间复杂度是 O(n) 的。 空间复杂度：O(1)。忽略排序的栈开销。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/611.md
class SolutionV2:
    def triangleNumber(self, nums: List[int]) -> int:
        # 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        n = len(nums)
        ans = 0
        for i in range(n - 2):
            a = nums[i]
            if a == 0:  # 三角形的边不能是 0
                continue
            j = i + 1
            for k in range(i + 2, n):
                while nums[k] - nums[j] >= a:
                    j += 1
                # 如果 a=nums[i] 和 c=nums[k] 固定不变
                # 那么 b 可以是 nums[j],nums[j+1],...,nums[k-1]，一共有 k-j 个
                ans += k - j
        return ans

Solution = SolutionV1
