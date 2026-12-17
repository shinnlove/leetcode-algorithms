# LeetCode 2785 · 将字符串中的元音字母排序 / Sort Vowels in a String · Medium
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1205
# https://leetcode.cn/problems/sort-vowels-in-a-string/
# 排序、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2785.Sort%20Vowels%20in%20a%20String/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/109/b/README.md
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

# 解法 1 · 排序
# 只对元音按 ASCII 排序，辅音位置不动。把整串排序会打乱辅音。 抽出全部元音排序，再按原串从左到右把元音位依次写回。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2785.Sort%20Vowels%20in%20a%20String/README.md
class SolutionV1:
    def sortVowels(self, s: str) -> str:
        vs = [c for c in s if c.lower() in "aeiou"]
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        vs.sort()
        cs = list(s)
        j = 0
        for i, c in enumerate(cs):
            if c.lower() in "aeiou":
                cs[i] = vs[j]
                j += 1
        return "".join(cs)

# 解法 2 · 哈希计数
# - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $s$ 的长度。 - 空间复杂度：$O(n)$。
# 时间复杂度：O(n+／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=10 或 52 或 128 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/109/b/README.md
class SolutionV2:
    def sortVowels(self, s: str) -> str:
        VOWELS = "AEIOUaeiou"
        cnt = Counter(ch for ch in s if ch in VOWELS)

        it = iter(VOWELS)
        cur = next(it)

        t = list(s)  # str 无法修改，转成 list
        for i, ch in enumerate(t):
            if ch in VOWELS:
                if cnt[cur] == 0:
                    # 找下一个出现次数大于 0 的元音字母
                    cur = next(c for c in it if cnt[c])
                t[i] = cur
                cnt[cur] -= 1
        return ''.join(t)

Solution = SolutionV1



# 解法 3 · 计数排序
# 代码使用反转顺序、递归调用。与首解相比，省去排序。 完整实现位于本题的 Python 文件。返回处 `return "".join(VOWELS[vowels.pop()] if x in LOOKUP else x for x in s)` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-vowels-in-a-string.cpp
# Time:  O(n)
# Space: O(1)

# counting sort
class SolutionV3(object):
    def sortVowels(self, s):
        """
        :type s: str
        :rtype: str
        """
        def inplace_counting_sort(nums, reverse=False):  # Time: O(n)
            if not nums:
                return
            count = [0]*(max(nums)+1)
            for num in nums:
                count[num] += 1
            for i in range(1, len(count)):
                count[i] += count[i-1]
            for i in reversed(range(len(nums))):  # inplace but unstable sort
                while nums[i] >= 0:
                    count[nums[i]] -= 1
                    j = count[nums[i]]
                    nums[i], nums[j] = nums[j], ~nums[i]
            for i in range(len(nums)):
                nums[i] = ~nums[i]  # restore values
            if reverse:  # unstable sort
                nums.reverse()
    
        VOWELS = "AEIOUaeiou"
        LOOKUP = {x:i for i, x in enumerate(VOWELS)}
        vowels = [LOOKUP[x] for x in s if x in LOOKUP]
        inplace_counting_sort(vowels, reverse=True)
        return "".join(VOWELS[vowels.pop()] if x in LOOKUP else x for x in s)


