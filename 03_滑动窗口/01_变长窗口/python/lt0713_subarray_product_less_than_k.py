# LeetCode 713 · 乘积小于 K 的子数组 / Subarray Product Less Than K · Medium
# 配套笔记  ../LT_0713_滑动窗口_乘积小于_K_的子数组.md
# 正数乘积窗口，k<=1 时答案为零。
# 手算样例 1（参数列表 → 参考结果）  [[10,5,2,6],100] → 8
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #311
# https://leetcode.cn/problems/subarray-product-less-than-k/
# 双指针、二分查找、滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0713.Subarray%20Product%20Less%20Than%20K/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-product-less-than-k.md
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
# 统计乘积严格小于 $k$ 的连续子数组个数。数组长度可达 $3× 10^4$，枚举左右端点再求积为 $O(n^2)$，偏紧。 元素均为正整数，窗口乘积随右端扩张而单调不减。一旦乘积达到 $k$，必须右移左端才能恢复合法，因此每个端点至多移动一次。 维护乘积 $p$ 与左端 $l$：右端纳入 $x$ 后，若 $p≥ k$ 则不断除掉 $nums[l]$。此时以 $r$ 结尾的合法子数组个数为 $r-l+1$。一遍扫描即可。 我们可以用双指针维护一个滑动窗口，窗口内所有元素的乘积小于 $k$。 定义两个指针 $l$ 和 $r$ 分别指向滑动窗口的左右边界，初始时 $l = r = 0$。我们用一个变量 $p$ 记录窗口内所有元素的乘积，初始时 $p = 1$。 每次，我们将 $r$ 右移一位，将 $r$ 指向的元素 $x$ 加入窗口，更新 $p = p × x$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0713.Subarray%20Product%20Less%20Than%20K/README.md
class SolutionV1:
    def numSubarrayProductLessThanK(self, nums: list[int], k: int) -> int:
        ans = l = 0
        p = 1
        for r, x in enumerate(nums):
            # 1. 样例 1 中的一步  p=1, x=10 → p=10。
            p *= x
            while l <= r and p >= k:
                p //= nums[l]
                l += 1
            # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans += r - l + 1
        return ans

# 解法 2 · 二分查找
# Products grow multiplicatively, which makes binary search tricky with raw values. However, taking logarithms converts products into sums: `log(a * b) = log(a) + log(b)`. This means we can build a prefix sum of logarithms and binary search for the rightmost position where the prefix sum difference is less than `log(k)`. For each starting index, we find how many valid ending positions exist.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-product-less-than-k.md
class SolutionV2:
    def numSubarrayProductLessThanK(self, nums: List[int], k: int) -> int:
        if k <= 1:
            return 0

        n = len(nums)
        res = 0
        logs = [0] * (n + 1)
        logK = log(k)
        for i in range(n):
            logs[i + 1] = logs[i] + log(nums[i])

        for i in range(n):
            l, r = i + 1, n + 1
            while l < r:
                mid = (l + r) >> 1
                if logs[mid] < logs[i] + logK - 1e-9:
                    l = mid + 1
                else:
                    r = mid
            # 本轮对 res 的贡献是 l - (i + 1)。手推时保留累加前后的两个值，检查是否多算了一次。
            res += l - (i + 1)

        return res

# 解法 3 · 滑动窗口
# Since all numbers are positive, the product of a subarray increases as we add elements and decreases as we remove them. This monotonic property makes sliding window ideal. We maintain a window [l, r] where the product is less than `k`. When adding `nums[r]` causes the product to exceed or equal `k`, we shrink from the left until the product drops below `k` again. Each valid window ending at `r` contributes `r - l + 1` new s…
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-product-less-than-k.md
class SolutionV3:
    def numSubarrayProductLessThanK(self, nums: List[int], k: int) -> int:
        res = 0
        l = 0
        product = 1
        for r in range(len(nums)):
            product *= nums[r]
            # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while l <= r and product >= k:
                product //= nums[l]
                l += 1
            # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            res += (r - l + 1)
        return res

Solution = SolutionV1
