# LeetCode 2401 · 最长优雅子数组 / Longest Nice Subarray · Medium
# 配套笔记  ../LT_2401_滑动窗口_最长优雅子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,8,48,10]] → 3
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #846
# https://leetcode.cn/problems/longest-nice-subarray/
# 双指针、逐项迭代、暴力枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2401.Longest%20Nice%20Subarray/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2401.%20Longest%20Nice%20Subarray
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/309/c/README.md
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
# 枚举全部子数组再检查两两按位与是否为 $0$，子数组有 $O(n^2)$ 个， $n ≤ 10^5$ 无法通过。对每个右端点向左扫描，最坏仍是平方级。 「任意两数按位与为 $0$」等价于各数置 $1$ 的二进制位互不重叠，因此窗口内所有数的按位或即可作为占用位集合。窗口一旦与新元素冲突，必须从左侧移出元素直至冲突消失，故左端点单调右移。 用 $mask$ 维护窗口按位或，右指针扫描；冲突时用异或撤销左端元素。每个下标进出窗口至多一次，即可在线性时间内得到最长合法窗口。 根据题目描述，子数组的每个元素的二进制位上的 $1$ 的位置不能相同，这样才能保证任意两个元素的按位与结果为 $0$。 因此，我们可以使用双指针 $l$ 和 $r$ 维护一个滑动窗口，使得窗口内的元素满足题目条件。 我们用一个变量 $mask$ 来表示窗口内的元素的按位或的结果，接下来，遍历数组的每个元素。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2401.Longest%20Nice%20Subarray/README.md
class SolutionV1:
    def longestNiceSubarray(self, nums: list[int]) -> int:
        ans = mask = l = 0
        for r, x in enumerate(nums):
            while mask & x:
                mask ^= nums[l]
                # 1. 样例 1 中的一步  l=0 → l=1。
                l += 1
            mask |= x
            # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans = max(ans, r - l + 1)
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2401.%20Longest%20Nice%20Subarray
class SolutionV2:
  def longestNiceSubarray(self, nums: list[int]) -> int:
    ans = 0
    used = 0

    l = 0
    for r, num in enumerate(nums):
      while used & num:
        used ^= nums[l]
        l += 1
      used |= num
      # 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1)

    return ans

# 解法 3 · 暴力枚举
# 子数组中任意两个数按位与均为 $0$，意味着任意两个数对应的集合的交集为空（见 从集合论到位运算，常见位运算技巧分类总结）。 这意味着子数组中的从低到高的第 $i$ 个比特位上，至多有一个比特 $1$，其余均为比特 $0$。例如子数组不可能有两个奇数（最低位为 $1$)，否则这两个数按位与是大于 $0$ 的。 根据鸽巢原理（抽屉原理），在本题数据范围下，优雅子数组的长度不会超过 $30$。例如子数组为 $[2^0,2^1,2^2,…,2^{29}]$，我们无法再加入一个数 $x$，使 $x$ 与子数组中的任何一个数按位与均为 $0$。 既然长度不会超过 $30$，直接暴力枚举子数组的右端点 $i$ 即可。 代码实现时，可以把在子数组中的元素按位或起来（求并集），这样可以 $O(1)$ 判断当前元素是否与前面的元素按位与的结果为 $0$（交集为空）。
# 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/309/c/README.md
class SolutionV3:
    def longestNiceSubarray(self, nums: List[int]) -> int:
        ans = 0
        for i, or_ in enumerate(nums):  # 枚举子数组右端点 i
            j = i - 1
            while j >= 0 and (or_ & nums[j]) == 0:  # nums[j] 与子数组中的任意元素 AND 均为 0
                or_ |= nums[j]  # 加到子数组中
                j -= 1  # 向左扩展
            # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, i - j)
        return ans

Solution = SolutionV1
