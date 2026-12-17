# LeetCode 1520 · 最多的不重叠子字符串 / Maximum Number of Non-Overlapping Substrings · Hard
# 配套笔记  ../LT_1520_贪心_最多的不重叠子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["adefaddaccc"] → ["e","f","ccc"]
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1197
# https://leetcode.cn/problems/maximum-number-of-non-overlapping-substrings/
# 贪心、DFS、二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1520.Maximum%20Number%20of%20Non-Overlapping%20Substrings/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/198/c/1520.md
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

# 解法 1 · 贪心
# 要选出尽量多段互不重叠的子串，且每段必须覆盖其中每个字符在整个字符串里的全部出现。 $n≤ 10^5$，不能枚举全部子串再验证。 每个字符有确定的首次与末次出现。从某一左端出发，不断把区间扩大到内部字符的最右出现，得到一条不可再缩的合法段。所有这样的极小段构成区间图，按右端点贪心选取互不重叠者，即可同时达到数量最多且总长度最短。
# 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 是字符集的大小。本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1520.Maximum%20Number%20of%20Non-Overlapping%20Substrings/README.md
class SolutionV1:
    def maxNumOfSubstrings(self, s: str) -> list[str]:
        first, last = {}, {}
        for i, c in enumerate(s):
            if c not in first:
                # 1. 样例 1 中的一步  c="d", i=1 → first["d"]=1。
                first[c] = i
            last[c] = i
        segs = []
        for l in first.values():
            r, i = last[s[l]], l
            while i <= r:
                if first[s[i]] < l:
                    break
                # 2. r 是滚动维护的历史最大值。新候选 last[s[i]] 不能改进时保留原值。
                r = max(r, last[s[i]])
                i += 1
            if i > r:
                segs.append((l, r))
        segs.sort(key=lambda x: x[1])
        ans, end = [], -1
        for l, r in segs:
            if l > end:
                ans.append(s[l : r + 1])
                end = r
        return ans

# 解法 2 · DFS、二分查找、排序
# 以 dfs(x: str) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 根据题目的第二个要求，如果子串包含字母 $a$，那么最左边的 $a$ 和最右边的 $a$ 一定要在子串中。把子串的下标区间记作 $A$。 如果子串中还有字母 $b$，那么同理，最左边的 $b$ 和最右边的 $b$ 也一定要在子串中。如果这些 $b$ 的下标在 $A$ 外面，我们就需要扩大 $A$ 的范围。 如果扩大后，又需要包含其他字母呢？ 为了方便分析，把上述问题用有向图建模： - 设最左边的 $a$ 和最右边的 $a$ 对应的下标区间为 $A$。 - 如果区间 $A$ 包含字母 $b$，那么连一条从 $a$ 到 $b$ 的有向边。预处理字母的下标列表，在列表中二分查找，可以判断区间是否包含某个字母。 - 为什么不是无向边？例如 $s=aba$，那么 $b$ 对应的区间并没有包含字母 $a$。 - 图中每个节点（字母）额外保存该字母在 $s$ 中的最左边的下标和最右边的下标。
# 时间复杂度：O(n+／\Sigma／^2log n)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(n + ／\Sigma／^2)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/198/c/1520.md
class SolutionV2:
    def maxNumOfSubstrings(self, s: str) -> List[str]:
        # 记录每种字母的出现位置
        pos = defaultdict(list)
        for i, b in enumerate(s):
            pos[b].append(i)

        # 构建有向图
        g = defaultdict(list)
        for i, p in pos.items():
            l, r = p[0], p[-1]
            for j, q in pos.items():
                if j == i:
                    continue
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                k = bisect_left(q, l)
                # [l, r] 包含第 j 个小写字母
                if k < len(q) and q[k] <= r:
                    g[i].append(j)

        # 遍历有向图
        def dfs(x: str) -> None:
            nonlocal l, r
            vis.add(x)
            p = pos[x]
            l = min(l, p[0])  # 合并区间
            # r 是滚动维护的历史最大值。新候选 p[-1] 不能改进时保留原值。
            r = max(r, p[-1])
            for y in g[x]:
                if y not in vis:
                    dfs(y)

        intervals = []
        for i, p in pos.items():
            # 如果要包含第 i 个小写字母，最终得到的区间是什么？
            vis = set()
            l, r = inf, 0
            dfs(i)
            intervals.append((l, r))

        # 435. 无重叠区间
        # 直接计算所选子串
        ans = []
        intervals.sort(key=lambda x: x[1])
        pre_r = -1
        for l, r in intervals:
            if l > pre_r:
                ans.append(s[l: r + 1])
                pre_r = r
        return ans

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-non-overlapping-substrings.cpp
# Time:  O(n)
# space: O(1)

class SolutionV3(object):
    def maxNumOfSubstrings(self, s):
        """
        :type s: str
        :rtype: List[str]
        """
        def find_right_from_left(s, first, last, left):
            right, i = last[ord(s[left])-ord('a')], left
            while i <= right:
                if first[ord(s[i])-ord('a')] < left:
                    return -1
                # right 是滚动维护的历史最大值。新候选 last[ord(s[i])-ord('a')] 不能改进时保留原值。
                right = max(right, last[ord(s[i])-ord('a')])
                i += 1
            return right
            
        first, last = [float("inf")]*26, [float("-inf")]*26
        for i, c in enumerate(s):
            first[ord(c)-ord('a')] = min(first[ord(c)-ord('a')], i)
            last[ord(c)-ord('a')] = max(last[ord(c)-ord('a')], i)
        result = [""]
        right = float("inf")
        for left, c in enumerate(s):
            if left != first[ord(c)-ord('a')]:
                continue
            new_right = find_right_from_left(s, first, last, left)
            if new_right == -1:
                continue
            if left > right:
                result.append("")
            right = new_right
            result[-1] = s[left:right+1]
        return result


