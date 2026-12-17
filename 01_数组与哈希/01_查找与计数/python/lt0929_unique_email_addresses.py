# LeetCode 929 · 独特的电子邮件地址 / Unique Email Addresses · Easy
# 配套笔记  ../LT_0929_数组与哈希_独特的电子邮件地址.md
# 手算样例 2（参数列表 → 参考结果）  [["a@leetcode.com","b@leetcode.com","c@leetcode.com"]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1244
# https://leetcode.cn/problems/unique-email-addresses/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0929.Unique%20Email%20Addresses/README.md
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

# 解法 1 · 哈希表
# 规则只作用于 `@` 左侧：忽略 `.`，并丢掉第一个 `+` 及其后内容。规范化后相同的地址应只计一次。对每个邮箱按规则改写本地名，再与域名拼回，放入集合，集合大小即为答案。
# 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有电子邮件地址的长度之和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0929.Unique%20Email%20Addresses/README.md
class SolutionV1:
    def numUniqueEmails(self, emails: list[str]) -> int:
        s = set()
        for email in emails:
            local, domain = email.split("@")
            t = []
            for c in local:
                if c == ".":
                    continue
                if c == "+":
                    break
                # 样例 1 中的一步  c="t", t=[] → t=["t"]。
                t.append(c)
            s.add("".join(t) + "@" + domain)
        return len(s)

Solution = SolutionV1



# 解法 2 · set + 字符串操作
# Python处理这种字符串题目简直不要太简单，这个题是周赛第一题，用了6分钟读完题目，然后提交通过了。 首先把``'.'``给替换掉，然后查找是不是包含``'+'``，如果有的话，只保留其前面的部分就好了。 因为要去重，所以要使用一个set保存所有不重复的结果。
# 时间复杂度是O(N)，空间复杂度是O(N)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/900-999/929.%20Unique%20Email%20Addresses%20%E7%8B%AC%E7%89%B9%E7%9A%84%E7%94%B5%E5%AD%90%E9%82%AE%E4%BB%B6%E5%9C%B0%E5%9D%80.md
class SolutionV2(object):
    def numUniqueEmails(self, emails):
        """
        :type emails: List[str]
        :rtype: int
        """
        eset = set()
        for email in emails:
            simper = self.simpifyEmail(email)
            eset.add(simper)
        return len(eset)
    
    def simpifyEmail(self, email):
        local, domain = email.split("@")
        local = local.replace('.', '')
        plus_i = local.find('+')
        if plus_i != -1:
            local = local[:plus_i]
        return local + "@" + domain
