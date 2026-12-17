# LeetCode 768 · 最多能完成排序的块 II / Max Chunks To Make Sorted II · Hard
# 配套笔记  ../LT_0768_栈与队列_最多能完成排序的块_II.md
# 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1]] → 1
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1262
# https://leetcode.cn/problems/max-chunks-to-make-sorted-ii/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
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

# 解法 1 · 单调栈
# 数组可有重复，求最多切成多少块，使各块分别排序后整体有序。 $n≤ 2000$，枚举切点需快速判断「左侧都 $≤$ 右侧」。 从左到右，已形成的块的最大值应单调不降。新值若小于栈顶，说明它必须并入前面某几块，弹出直到栈顶不大于它，再把原先的块最大值压回。 栈里留下的每个最大值对应一块，栈长即答案。
# 时间复杂度 O(n)。其中 n 表示 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
class SolutionV1:
    def maxChunksToSorted(self, arr: list[int]) -> int:
        stk = []
        for v in arr:
            if not stk or v >= stk[-1]:
                # 1. 样例 1 中的一步  v=5, stk=[] → stk=[5]。
                stk.append(v)
            else:
                mx = stk.pop()
                # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while stk and stk[-1] > v:
                    stk.pop()
                stk.append(mx)
        return len(stk)

Solution = SolutionV1



# 解法 2 · 前缀最大值 + 后缀最小值
# 单调栈没有显式表达切点条件。在 $i$ 切开当且仅当前缀最大 $≤$ 后缀最小。 预处理前缀最大，从右扫后缀最小，每处满足不等式则多一块。整段本身算一块，故初值 $1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
class SolutionV2:
    def maxChunksToSorted(self, arr: list[int]) -> int:
        prefix_maxs = []  # Max of each arr[:i + 1] where 0 <= i < len(arr).

        for num in arr:
            if not prefix_maxs:
                prefix_maxs.append(num)
                continue

            prefix_maxs.append(max(num, prefix_maxs[-1]))

        max_chunks = 1  # Base case.
        suffix_min = arr[-1]  # Min of arr[i:] where 0 <= i < len(arr).

        for idx in range(len(arr) - 1, 0, -1):
            # 边界自测  令 arr[idx] 恰好等于 suffix_min，不会进入这一分支。若改变比较符号，最小反例是什么？
            if arr[idx] < suffix_min:
                suffix_min = arr[idx]

            if prefix_maxs[idx - 1] <= suffix_min:
                max_chunks += 1

        return max_chunks



# 解法 3 · 排序
# 第一种方法就是观察分块的结果和原始数组排序的结果，发现每个块中的``元素和``与对应的排序切片的元素和是相等，所以根据这个可以解决。 2 1 4 3 4 (1 2) (3 4) (4) 1 2 3 4 4 可能会想到为什么和相等就能判断一定是在同一个块中？比如上面的4,3和是7，会不会出现5,2和也是7导致判断错误呢？看一个例子就知道了，数字不同会排序到不同的位置的，所以不用多虑。 2 1 5 2 4 (1 2) (2 4 5) 1 2 2 4 5 代码中，我把划分出每个块之后的sum1,sum2复原成0，对于Python没有必要，但是对于c++和java要注意是否会超过int范围。
# 时间复杂度是O(N*log(N))，空间复杂度是O(1)。其中N是所有数组的长度。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/768.%20Max%20Chunks%20To%20Make%20Sorted%20II%20%E6%9C%80%E5%A4%9A%E8%83%BD%E5%AE%8C%E6%88%90%E6%8E%92%E5%BA%8F%E7%9A%84%E5%9D%97%20II.md
class SolutionV3(object):
    def maxChunksToSorted(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        asort = sorted(arr)
        res = 0
        sum1 = 0
        sum2 = 0
        for i, a in enumerate(arr):
            sum1 += a
            sum2 += asort[i]
            if sum1 == sum2:
                res += 1
                sum1 = 0
                sum2 = 0
        return res
