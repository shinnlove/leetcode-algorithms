# LeetCode 2770 · 达到末尾下标所需的最大跳跃次数 / Maximum Number of Jumps to Reach the Last Index · Medium
# 配套笔记  ../LT_2770_动态规划_达到末尾下标所需的最大跳跃次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,6,4,1,2],2] → 3
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1589
# https://leetcode.cn/problems/maximum-number-of-jumps-to-reach-the-last-index/
# 记忆化搜索、动态规划、四、1:1 翻译成递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2770.Maximum%20Number%20of%20Jumps%20to%20Reach%20the%20Last%20Index/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/353/b/2770.md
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

# 解法 1 · 记忆化搜索
# 从 $0$ 跳到末下标，一步要求值差的绝对值不超过 $target$，求最多跳数。 $n≤ 1000$，若用最短路思想会得到最少跳数，与题意相反。 $dfs(i)$ 为从 $i$ 出发的最多跳数：枚举合法的 $j>i$ 取 $1+dfs(j)$ 的最大，到终点为 $0$，无路则为负无穷。记忆化后若结果为负则返回 $-1$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2770.Maximum%20Number%20of%20Jumps%20to%20Reach%20the%20Last%20Index/README.md
class SolutionV1:
    def maximumJumps(self, nums: list[int], target: int) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> int:
            if i == n - 1:
                return 0
            ans = -inf
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if abs(nums[i] - nums[j]) <= target:
                    # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, 1 + dfs(j))
            return ans

        n = len(nums)
        ans = dfs(0)
        return -1 if ans < 0 else ans

# 解法 2 · 动态规划
# 枚举全部跳跃序列是指数级的。数组长度可以到 $1000$，而相邻元素之差不超过 $target$ 时，第一次总会先跳到下一个下标，递归深度就是 $n$。从位置 $i$ 出发的最多跳数只依赖更靠右的位置。于是令 $f[i]$ 为从 $i$ 到末尾的最多跳数， $f[n-1]=0$，从右往左枚举合法落点 $j$，用 $1+f[j]$ 更新；若 $f[0]$ 仍为负，说明到不了终点，返回 $-1$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2770.Maximum%20Number%20of%20Jumps%20to%20Reach%20the%20Last%20Index/README.md
class SolutionV2:
    def maximumJumps(self, nums: list[int], target: int) -> int:
        n = len(nums)
        f = [-inf] * n
        f[-1] = 0
        for i in range(n - 2, -1, -1):
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if abs(nums[i] - nums[j]) <= target:
                    # 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], 1 + f[j])
        return -1 if f[0] < 0 else f[0]

# 解法 3 · 四、1:1 翻译成递推
# - 时间复杂度：$O(n^2)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(n)$。 如果 $n=10^5$，上面的做法就超时了。 遍历到 $nums[j]$ 时，我们需要知道满足 $nums[j]-target ≤ nums[i] ≤ nums[j]+target$ 的最大的 $f[i]$。 这可以用一棵值域线段树维护。线段树的区间是值域区间，例如区间 $[20,23]$ 指的是 $nums$ 中的元素 $20,21,22,23$。线段树的每个节点保存的是值域区间对应的最大的 $f[i]$。例如 $nums[4]=20$ 且 $f[4] = 3$，那么线段树维护的位置 $20$ 更新为 $3$。 如此一来，满足 $nums[j]-target ≤ nums[i] ≤ nums[j]+target$ 的最大的 $f[i]$，可以通过线段树的区间最值查询得到。
# 时间复杂度：O(nlog n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/353/b/2770.md
class SegmentTreeV3:
    def __init__(self, n: int) -> None:
        self.t = [-inf] * (2 << (n - 1).bit_length())

    def update(self, node: int, l: int, r: int, i: int, val: int) -> None:
        if l == r:  # 叶子
            self.t[node] = val
            return
        m = (l + r) // 2
        if i <= m:  # i 在左子树
            self.update(node * 2, l, m, i, val)
        else:  # i 在右子树
            self.update(node * 2 + 1, m + 1, r, i, val)
        self.t[node] = max(self.t[node * 2], self.t[node * 2 + 1])

    def query(self, node: int, l: int, r: int, ql: int, qr: int) -> int:
        if ql <= l and r <= qr:  # 当前子树完全在 [ql, qr] 内
            return self.t[node]
        m = (l + r) // 2
        if qr <= m:  # [ql, qr] 在左子树
            return self.query(node * 2, l, m, ql, qr)
        if ql > m:  # [ql, qr] 在右子树
            return self.query(node * 2 + 1, m + 1, r, ql, qr)
        return max(self.query(node * 2, l, m, ql, qr), self.query(node * 2 + 1, m + 1, r, ql, qr))


class SolutionV3:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        # 去重排序，便于离散化
        sorted_nums = sorted(set(nums))

        n = len(nums)
        m = len(sorted_nums)
        t = SegmentTreeV3(m)  # 值域线段树

        # nums[0] 对应的 f[0] = 0
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        t.update(1, 0, m - 1, bisect_left(sorted_nums, nums[0]), 0)

        for j in range(1, n):
            # 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            l = bisect_left(sorted_nums, nums[j] - target)       # >= nums[j]-target 的第一个数
            r = bisect_right(sorted_nums, nums[j] + target) - 1  # <= nums[j]+target 的最后一个数
            # t.query 返回满足 nums[j]-target <= nums[i] <= nums[j]+target 的最大的 f[i]
            fj = t.query(1, 0, m - 1, l, r) + 1
            t.update(1, 0, m - 1, bisect_left(sorted_nums, nums[j]), fj)

        return -1 if fj < 0 else fj

Solution = SolutionV1
