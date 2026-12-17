# LeetCode 2958 · 最多 K 个重复元素的最长子数组 / Length of Longest Subarray With at Most K Frequency · Medium
# 配套笔记  ../LT_2958_滑动窗口_最多_K_个重复元素的最长子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,2,3,1,2],2] → 6
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1024
# https://leetcode.cn/problems/length-of-longest-subarray-with-at-most-k-frequency/
# 双指针、滑动窗口、滑动窗口 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2958.Length%20of%20Longest%20Subarray%20With%20at%20Most%20K%20Frequency/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-longest-subarray-with-at-most-k-frequency.md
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
# 求每个值出现次数均 $≤ k$ 的最长子数组。 $n ≤ 10^5$，不能枚举端点。频率约束对右端单调：右端右移只可能违约，左端右移只可能修复。 哈希表计数，右指针纳入 $x$ 后若 $cnt[x]>k$ 则收缩左端。窗口合法时更新长度。 我们可以用两个指针 $l$ 和 $r$ 分别表示子数组的左右端点，初始时两个指针都指向数组的第一个元素。 接下来，我们遍历数组 $nums$ 中的每个元素 $x$，对于每个元素 $x$，我们将 $x$ 的出现次数加一，然后判断当前子数组是否满足要求。如果当前子数组不满足要求，我们就将指针 $l$ 右移一位，并将 $nums[l]$ 的出现次数减一，直到当前子数组满足要求为止。然后我们更新答案 $ans = max(ans, r - l + 1)$。继续遍历，直到 $r$ 到达数组的末尾。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2958.Length%20of%20Longest%20Subarray%20With%20at%20Most%20K%20Frequency/README.md
class SolutionV1:
    def maxSubarrayLength(self, nums: list[int], k: int) -> int:
        ans = l = 0
        cnt = defaultdict(int)
        for r, x in enumerate(nums):
            # 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x] += 1
            while cnt[x] > k:
                # 2. cnt 以 nums[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[nums[l]] -= 1
                l += 1
            # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans = max(ans, r - l + 1)
        return ans

# 解法 2 · 滑动窗口
# Instead of restarting from scratch for each position, we can maintain a sliding window that always represents a valid subarray. When adding an element causes a frequency violation, we shrink the window from the left until the constraint is satisfied again. This way, we only process each element twice at most: once when entering and once when leaving the window.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-longest-subarray-with-at-most-k-frequency.md
class SolutionV2:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        res = 0
        count = defaultdict(int)
        l = 0
        for r in range(len(nums)):
            # 1. count 以 nums[r] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[nums[r]] += 1
            while count[nums[r]] > k:
                # 2. count 以 nums[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[nums[l]] -= 1
                l += 1
            # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            res = max(res, r - l + 1)
        return res

# 解法 3 · 滑动窗口 (优化)
# We can optimize further by observing that we only care about finding the maximum window size. Once we find a valid window of size `w`, we never need a smaller one. So instead of shrinking the window completely when invalid, we just slide it: move both left and right pointers by one. The window size either stays the same or grows, never shrinks. This guarantees we find the maximum valid window.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/length-of-longest-subarray-with-at-most-k-frequency.md
class SolutionV3:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        count = defaultdict(int)
        l = res = 0
        cnt = 0  # count of numbers with freq > k
        for r in range(len(nums)):
            # 1. count 以 nums[r] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[nums[r]] += 1
            cnt += count[nums[r]] > k
            if cnt > 0:
                cnt -= count[nums[l]] > k
                # 2. count 以 nums[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[nums[l]] -= 1
                l += 1
        return len(nums) - l

Solution = SolutionV1
