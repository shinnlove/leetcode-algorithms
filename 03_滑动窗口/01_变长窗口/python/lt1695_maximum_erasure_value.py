# LeetCode 1695 · 删除子数组的最大得分 / Maximum Erasure Value · Medium
# 配套笔记  ../LT_1695_滑动窗口_删除子数组的最大得分.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,4,5,6]] → 17
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #675
# https://leetcode.cn/problems/maximum-erasure-value/
# 数组或哈希表 + 前缀和、双指针（滑动窗口）、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1695.Maximum%20Erasure%20Value/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1695.%20Maximum%20Erasure%20Value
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

# 解法 1 · 数组或哈希表 + 前缀和
# 求元素互异的连续子数组的最大和。 $n$ 达 $10^5$，用上次出现位置把左端 $j$ 推到重复点之后，前缀和给出区间和。 数组 $d$ 记下每个值最近下标，扫到 $v$ 时 $j=max(j,d[v])$，用 $s[i]-s[j]$ 更新答案。 我们用数组或哈希表 $d$ 记录每个数字最后一次出现的位置，用前缀和数组 $s$ 记录从起点到当前位置的和。我们用变量 $j$ 记录当前不重复子数组的左端点。 遍历数组，对于每个数字 $v$，如果 $d[v]$ 存在，那么我们更新 $j$ 为 $max(j, d[v])$，这样就保证了当前不重复子数组不包含 $v$。然后我们更新答案为 $max(ans, s[i] - s[j])$，最后更新 $d[v]$ 为 $i$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1695.Maximum%20Erasure%20Value/README.md
class SolutionV1:
    def maximumUniqueSubarray(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[4,2,4,5,6] → d=[0,0,0,0,0,0,0]。
        d = [0] * (max(nums) + 1)
        s = list(accumulate(nums, initial=0))
        ans = j = 0
        for i, v in enumerate(nums, 1):
            # 2. j 是滚动维护的历史最大值。新候选 d[v] 不能改进时保留原值。
            j = max(j, d[v])
            ans = max(ans, s[i] - s[j])
            d[v] = i
        return ans

# 解法 2 · 双指针（滑动窗口）
# 方法一用前缀和与下标表。也可用滑动窗口维护当前互异段的和：右端纳入时若重复则左端弹出，省掉前缀数组。 题目实际上是让我们找出一个最长的子数组，该子数组中所有元素都不相同。我们可以用两个指针 $i$ 和 $j$ 分别指向子数组的左右边界，初始时 $i = 0$, $j = 0$。另外，我们用一个哈希表 $vis$ 记录子数组中的元素。 遍历数组，对于每个数字 $x$，如果 $x$ 在 $vis$ 中，那么我们不断地将 $nums[i]$ 从 $vis$ 中移除，直到 $x$ 不在 $vis$ 中为止。这样我们就找到了一个不包含重复元素的子数组。我们将 $x$ 加入 $vis$，并更新子数组的和 $s$，然后更新答案 $ans = max(ans, s)$。 遍历结束后，我们就可以得到最大的子数组和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1695.Maximum%20Erasure%20Value/README.md
class SolutionV2:
    def maximumUniqueSubarray(self, nums: list[int]) -> int:
        vis = set()
        ans = s = i = 0
        for x in nums:
            # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while x in vis:
                y = nums[i]
                s -= y
                vis.remove(y)
                i += 1
            vis.add(x)
            # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            ans = max(ans, s)
        return ans

# 解法 3 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1695.%20Maximum%20Erasure%20Value
class SolutionV3:
  def maximumUniqueSubarray(self, nums: list[int]) -> int:
    ans = 0
    score = 0
    seen = set()

    l = 0
    for r, num in enumerate(nums):
      while num in seen:
        score -= nums[l]
        seen.remove(nums[l])
        l += 1
      seen.add(nums[r])
      score += nums[r]
      # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, score)

    return ans

Solution = SolutionV1
