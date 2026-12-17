# LeetCode 3081 · 替换字符串中的问号使分数最小 / Replace Question Marks in String to Minimize Its Value · Medium
# 配套笔记  ../LT_3081_堆与TopK_替换字符串中的问号使分数最小.md
# 手算样例 1（参数列表 → 参考结果）  ["???"] → "abc"
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1671
# https://leetcode.cn/problems/replace-question-marks-in-string-to-minimize-its-value/
# 贪心 + 优先队列、贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/126/c/README.md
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

# 解法 1 · 贪心 + 优先队列
# 把 `?` 换成小写字母，使 $\sum freq(freq-1)/2$ 最小，且结果字典序尽量小。 $n ≤ 10^5$。 该平方和在频次越均衡时越小，因此每次应把一个 `?` 给当前出现次数最少的字母。得到的字母多重集再按字典序填回 `?` 的位置。 小根堆维护 $26$ 个 $(cnt,c)$，弹出写入列表后排序，再按原串顺序替换问号。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md
class SolutionV1:
    def minimizeStringValue(self, s: str) -> str:
        cnt = Counter(s)
        pq = [(cnt[c], c) for c in ascii_lowercase]
        heapify(pq)
        t = []
        for _ in range(s.count("?")):
            # 1. 样例 1 中的一步  pq[0]=(0,"a") → v=0, c="a"。
            v, c = pq[0]
            t.append(c)
            heapreplace(pq, (v + 1, c))
        # 2. 先确定 t 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        t.sort()
        cs = list(s)
        j = 0
        for i, c in enumerate(s):
            if c == "?":
                cs[i] = t[j]
                j += 1
        return "".join(cs)

# 解法 2 · 贪心
# - 时间复杂度：$O(nlog n + nlog |\Sigma|)$，其中 $n$ 为 $s$ 的长度，$|\Sigma|$ 为字符集合的大小，本题字符均为小写字母，所以 $|\Sigma|=26$。 - 空间复杂度：$O(n + |\Sigma|)$。 下面介绍更快的做法，时间复杂度可以视作线性。 举例说明。为方便描述，假设字母表只有 $`a'$ 到 $`d'$ 四种字母。 1. 统计每种字母的出现次数 $freq$，假设为 $[6,8,4,2]$。 2. 复制一份 $f = freq$，将 $f$ 从小到大排序，得 $f=[2,4,6,8]$。 3. 设问号的个数 $q=5$。按照方法一的做法，我们实际上要找到一个最小的数 $limit$，把小于 $limit$ 的出现次数改成 $limit$。
# 时间复杂度：O(n + ／\Sigma／log ／\Sigma／)，其中 n 为 s 的长度，／\Sigma／ 为字符集合的大小，本题字符均为小写字母，所以 ／\Sigma／=26。 空间复杂度：O(n + ／\Sigma／)，或者 O(／\Sigma／)，如果可以像 C++ 那样原地修改的话。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/126/c/README.md
class SolutionV2:
    def minimizeStringValue(self, s: str) -> str:
        freq = [0] * 26
        for c in s:
            if c != '?':
                # 1. freq 以 ord(c) - ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                freq[ord(c) - ord('a')] += 1

        f = sorted(freq) + [inf]  # 哨兵
        q = s.count('?')
        for i in count(1):
            need = i * (f[i] - f[i - 1])
            if q <= need:
                limit, extra = f[i - 1] + q // i, q % i
                break
            q -= need

        target = freq.copy()
        for i in range(26):
            if target[i] > limit:
                continue
            target[i] = limit
            if extra:  # 还可以多分配一个
                extra -= 1
                # 2. target 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                target[i] += 1

        ans = list(s)
        j = 0
        for i, c in enumerate(ans):
            if c != '?':
                continue
            while freq[j] == target[j]:
                j += 1
            # 3. freq 以 j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            freq[j] += 1
            ans[i] = ascii_lowercase[j]
        return ''.join(ans)

Solution = SolutionV1



# 解法 3 · 贪心, 计数排序
# 时间 O(n + n * 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/replace-question-marks-in-string-to-minimize-its-value.cpp

class SolutionV3(object):
    def minimizeStringValue(self, s):
        """
        :type s: str
        :rtype: str
        """
        def counting_sort(cnt):
            for i in range(len(cnt)):
                for _ in range(cnt[i]):
                    yield i
    
        cnt = [0]*26
        for x in s:
            if x == '?':
                continue
            # 1. cnt 以 ord(x)-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ord(x)-ord('a')] += 1
        cnt2 = [0]*26
        for _ in range(s.count('?')):
            i = min(range(len(cnt)), key=lambda x: cnt[x]+cnt2[x])
            # 2. cnt2 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt2[i] += 1
        it = counting_sort(cnt2)
        result = list(s)
        for i in range(len(result)):
            if result[i] != '?':
                continue
            result[i] = chr(ord('a')+next(it))
        return "".join(result)
