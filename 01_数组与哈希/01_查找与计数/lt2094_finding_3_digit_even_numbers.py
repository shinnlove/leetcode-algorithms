# LeetCode 2094 · 找出 3 位偶数 / Finding 3-Digit Even Numbers · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #819
# https://leetcode.cn/problems/finding-3-digit-even-numbers/
# 计数 + 枚举、暴力枚举、回溯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2094.Finding%203-Digit%20Even%20Numbers/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/270/a/2094.md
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

# 解法 1 · 计数 + 枚举
# 用 $digits$ 中的数字组成无前导零的三位偶数，并去重排序。三位偶数只有 $450$ 个，枚举它们再核对频次，比排列数字更直接。 先统计 $digits$ 的 $0..9$ 次数，对 $[100,998]$ 的偶数拆位比较计数。
# 时间复杂度 O(k 10^k)，空间复杂度 O(1)。其中 k 是目标偶数的位数，本题中 k = 3。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2094.Finding%203-Digit%20Even%20Numbers/README.md
class SolutionV1:
    def findEvenNumbers(self, digits: list[int]) -> list[int]:
        cnt = Counter(digits)
        ans = []
        for x in range(100, 1000, 2):
            cnt1 = Counter()
            y = x
            while y:
                y, v = divmod(y, 10)
                cnt1[v] += 1
            if all(cnt[i] >= cnt1[i] for i in range(10)):
                ans.append(x)
        return ans

# 解法 2 · 暴力枚举
# 完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。
# 时间复杂度：O(n + k 10^k)，其中 n 是 digits 的长度，k=3。 空间复杂度：O(1)。返回值不计入。cnt 的大小视作 O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/270/a/2094.md
class SolutionV2:
    def findEvenNumbers(self, digits: List[int]) -> List[int]:
        cnt = [0] * 10
        for d in digits:
            cnt[d] += 1

        ans = []
        for i in range(100, 1000, 2):  # 枚举所有三位数偶数 i
            c = [0] * 10
            x = i
            while x > 0:
                x, d = divmod(x, 10)
                c[d] += 1
                # 如果 i 中 d 的个数比 digits 中的还多，那么 i 无法由 digits 中的数字组成
                if c[d] > cnt[d]:
                    break
            else:  # 没有中途 break
                ans.append(i)
        return ans

# 解法 3 · 回溯
# - 时间复杂度：$O(n + k 10^k)$，其中 $n$ 是 $digits$ 的长度，$k=3$。 - 空间复杂度：$O(1)$。返回值不计入。$cnt$ 的大小视作 $O(1)$。 前置知识：回溯【基础算法精讲 14】 换一个角度，枚举百位数填什么，十位数填什么，个位数填什么。 - 百位数不能填 $0$。 - 十位数随便填。 - 个位数只能填偶数。 用回溯实现上述枚举，注意填的数字个数必须有剩余，或者说不能超过 $digits$ 中的数字个数。
# 时间复杂度：O(n + 10^k)，其中 n 是 digits 的长度，k=3。搜索树是一棵高度为 k 的 10 叉树，有 O(10^k) 个节点，遍历这棵树需要 O(10^k) 的时间。 空间复杂度：O(k)。返回值不计入。cnt 数组的大小视作 O(1)。递归需要 O(k) 的栈空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/270/a/2094.md
class SolutionV3:
    def findEvenNumbers(self, digits: List[int]) -> List[int]:
        cnt = [0] * 10
        for d in digits:
            cnt[d] += 1

        ans = []
        # i=0 百位，i=1 十位，i=2 个位，x 表示当前正在构造的数字
        def dfs(i: int, x: int):
            if i == 3:
                ans.append(x)
                return
            for d, c in enumerate(cnt):
                if c > 0 and (i == 0 and d > 0 or i == 1 or i == 2 and d % 2 == 0):
                    cnt[d] -= 1  # 消耗一个数字 d
                    dfs(i + 1, x * 10 + d)
                    cnt[d] += 1  # 复原
        dfs(0, 0)
        return ans

Solution = SolutionV1
