# LeetCode 1493 · 删掉一个元素以后全为 1 的最长子数组 / Longest Subarray of 1's After Deleting One Element · Medium
# 配套笔记  ../LT_1493_滑动窗口_删掉一个元素以后全为_1_的最长子数组.md
# 必须删除一个元素，答案要扣除删除位置。
# 手算样例 1（参数列表 → 参考结果）  [[1,1,0,1]] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #221
# https://leetcode.cn/problems/longest-subarray-of-1s-after-deleting-one-element/
# 枚举、双指针、双指针（优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1493.Longest%20Subarray%20of%201%27s%20After%20Deleting%20One%20Element/README.md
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

# 解法 1 · 枚举
# 必须删恰好一个元素，答案是删去位置两侧连续 $1$ 的长度之和。 $n≤ 10^5$，预处理以 $i$ 结尾、以 $i$ 开头的连续 $1$ 个数，枚举删除下标取最大。 我们可以枚举每个删除的位置 $i$，然后计算左侧和右侧的连续 1 的个数，最后取最大值。 具体地，我们使用两个长度为 $n+1$ 的数组 $left$ 和 $right$，其中 $left[i]$ 表示以 $nums[i-1]$ 结尾的连续 $1$ 的个数，而 $right[i]$ 表示以 $nums[i]$ 开头的连续 $1$ 的个数。 最终答案即为 $max_{0 ≤ i < n} \{left[i] + right[i+1]\}$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1493.Longest%20Subarray%20of%201%27s%20After%20Deleting%20One%20Element/README.md
class SolutionV1:
    def longestSubarray(self, nums: list[int]) -> int:
        n = len(nums)
        # 样例 1 中的一步  n=4 → left=[0,0,0,0,0]。
        left = [0] * (n + 1)
        right = [0] * (n + 1)
        for i, x in enumerate(nums, 1):
            if x:
                left[i] = left[i - 1] + 1
        for i in range(n - 1, -1, -1):
            if nums[i]:
                right[i] = right[i + 1] + 1
        return max(left[i] + right[i + 1] for i in range(n))

# 解法 2 · 双指针
# 方法一用了 $O(n)$ 额外数组。问题等价于最长且至多一个 $0$ 的窗口，删掉这个 $0$（或任意一个 $1$）后的长度。右端扩张、零的个数超过 $1$ 时收缩左端，窗口长度减一即答案。 题目实际上是让我们找出一个最长的子数组，该子数组中最多只包含一个 $0$，删掉该子数组中的其中一个元素后，剩余的长度即为答案。 因此，我们可以用两个指针 $j$ 和 $i$ 分别指向子数组的左右边界，初始时 $j = 0$, $i = 0$。另外，我们用一个变量 $cnt$ 记录子数组中 $0$ 的个数。 接下来，我们移动右指针 $i$，如果 $nums[i] = 0$，则 $cnt$ 加 $1$。当 $cnt > 1$ 时，我们需要移动左指针 $j$，直到 $cnt ≤ 1$。然后，我们更新答案，即 $ans = max(ans, i - j)$。继续移动右指针 $i$，直到 $i$ 到达数组的末尾。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1493.Longest%20Subarray%20of%201%27s%20After%20Deleting%20One%20Element/README.md
class SolutionV2:
    def longestSubarray(self, nums: list[int]) -> int:
        ans = 0
        cnt = j = 0
        for i, x in enumerate(nums):
            cnt += x ^ 1
            while cnt > 1:
                cnt -= nums[j] ^ 1
                j += 1
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, i - j)
        return ans

# 解法 3 · 双指针（优化）
# 方法二在零过多时会把窗口缩短。求的是最大长度，左端每次只需右移一格与右端同步前进，窗口单调不缩，最后长度为 $n-l-1$。 方法二中，我们每次会循环移动左指针，直到 $cnt ≤ 1$。由于题目求的是最长子数组，意味着我们不需要缩小子数组的长度，因此，如果 $cnt \gt 1$，我们只移动左指针一次，右指针也继续向右移动。这样可以保证子数组的长度不会减小。 最后，我们返回的答案即为 $n - l - 1$，其中 $l$ 为左指针的位置。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1493.Longest%20Subarray%20of%201%27s%20After%20Deleting%20One%20Element/README.md
class SolutionV3:
    def longestSubarray(self, nums: list[int]) -> int:
        cnt = l = 0
        for x in nums:
            cnt += x ^ 1
            # 边界自测  令 cnt 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if cnt > 1:
                cnt -= nums[l] ^ 1
                l += 1
        return len(nums) - l - 1

Solution = SolutionV1
