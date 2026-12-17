# LeetCode 923 · 三数之和的多种可能 / 3Sum With Multiplicity · Medium
# 配套笔记  ../LT_0923_双指针_三数之和的多种可能.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,3,4,4,5,5],8] → 20
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1078
# https://leetcode.cn/problems/3sum-with-multiplicity/
# 计数 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0923.3Sum%20With%20Multiplicity/README.md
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
# 求三元组之和等于 $target$ 的方案数，值域 $[0,100]$， $n≤ 3000$。枚举三个下标为立方级，偏紧。先计数，再枚举 $i<j$，第三个数 $c=target-a-b$ 必须在 $j$ 之后。 枚举 $j$ 时先把当前 $b$ 从计数中减掉，再用表 $O(1)$ 取右侧 $c$ 的个数。
# 时间复杂度 O(n^2)，空间复杂度 O(C)。其中 n 为数组 arr 的长度，而 C 为数组 arr 中元素的最大值，本题中 C = 100。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0923.3Sum%20With%20Multiplicity/README.md
class SolutionV1:
    def threeSumMulti(self, arr: list[int], target: int) -> int:
        mod = 10**9 + 7
        cnt = Counter(arr)
        ans = 0
        for j, b in enumerate(arr):
            # 1. cnt 以 b 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[b] -= 1
            for a in arr[:j]:
                c = target - a - b
                # 2. 样例 1 中的一步  ans=10, cnt[4]=2, c=4 → ans=12。
                ans = (ans + cnt[c]) % mod
        return ans

Solution = SolutionV1



# 解法 2 · 排序与哈希计数
# 看到3sum直接就3sum走起啊！因为需要统计总共出现的次数，那么直接暴力肯定是不行的，需要我们先统计每个数字出现了多少次，过会进行一个查找和组合。使用了set和list来保存去重的数字。 两重循环i, j，分别对应了第一二个数字，需要注意的是第二个数字和第一个数字相同，所以j从i开始向后遍历。第三个数字等于target减去前两个数字，比较重要的一步是需要判断第三个数字要不比第二个数字小，而且第三个数字必须在set中，因为第三个数字不能向前找，得向后找，而且可以等于第二个数字！ 如果把上面的a, b, c全都找到了，那么底下的方法就很简单了，求一个组合数字！从counter里面知道每个数字出现了多少次，判断一下，这三个数字是不是都不相等、有两个相等、三个全相等，这三种情况，然后就知道了总的数字组合会出现多少次。 最后最后，需要模一个数，就是因为忘了求模，导致又浪费了一次提交。。
# 时间复杂度是O(N^2)，空间复杂度是O(N)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/923.%203Sum%20With%20Multiplicity%20%E4%B8%89%E6%95%B0%E4%B9%8B%E5%92%8C%E7%9A%84%E5%A4%9A%E7%A7%8D%E5%8F%AF%E8%83%BD.md
class SolutionV2(object):
    def threeSumMulti(self, A, target):
        """
        :type A: List[int]
        :type target: int
        :rtype: int
        """
        count = collections.Counter(A)
        Aset = set(A)
        Alist = list(Aset)
        # 先把 Alist 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        Alist.sort()
        _lenA = len(Alist)
        res = 0
        for i in range(_lenA):
            for j in range(i, _lenA):
                c = target - Alist[i] - Alist[j]
                if c >= Alist[j] and c in Aset:
                    if Alist[i] != Alist[j] != c:
                        res += count[Alist[i]] * count[Alist[j]] * count[c]
                    elif Alist[i] == Alist[j] and Alist[j] != c:
                        res += count[c] * self.caculate(count[Alist[i]], 2)
                    elif Alist[j] == c and Alist[i] != Alist[j]:
                        res += count[Alist[i]] * self.caculate(count[Alist[j]], 2)
                    elif Alist[i] == c and Alist[j] != c:
                        res += count[Alist[j]] * self.caculate(count[c], 2)
                    else:
                        res += self.caculate(count[Alist[i]], 3)
        return res % (10 ** 9 + 7)
    
    def caculate(self, x, i):
        if i == 2:
            return x * (x - 1) / 2
        elif i == 3:
            return x * (x - 1) * (x - 2) / 6
