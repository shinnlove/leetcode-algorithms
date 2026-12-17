# LeetCode 1100 · 长度为 K 的无重复字符子串 / Find K-Length Substrings With No Repeated Characters · Medium
# 配套笔记  ../LT_1100_滑动窗口_长度为_K_的无重复字符子串.md
# 手算样例 1（参数列表 → 参考结果）  ["havefunonleetcode",5] → 6
# 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
# 03_滑动窗口 / 02_定长窗口 · 全局 #1710
# https://leetcode.cn/problems/find-k-length-substrings-with-no-repeated-characters/
# 滑动窗口 + 哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1100.Find%20K-Length%20Substrings%20With%20No%20Repeated%20Characters/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-k-length-substrings-with-no-repeated-characters.md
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

# 解法 1 · 滑动窗口 + 哈希表
# 若枚举每个长度为 $k$ 的子串再扫描一遍判断字符是否互异，时间约为 $O(nk)$。在 $n,k≤ 10^4$ 时尚可接受，但相邻子串仅相差一头一尾两个字符，重复扫描没有必要。 为此维护长度为 $k$ 的窗口，并用哈希表记录窗内各字符频次：右端字符入窗、左端字符出窗，频次降为零则删键。表中键的个数恰为 $k$，当且仅当窗口内每个字符出现一次，据此累加答案。
# 时间复杂度 O(n)，空间复杂度 O(min(k, ／\Sigma／))。其中 n 为字符串 s 的长度；而 \Sigma 为字符集，本题中字符集为小写英文字母，所以 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1100.Find%20K-Length%20Substrings%20With%20No%20Repeated%20Characters/README.md
class SolutionV1:
    def numKLenSubstrNoRepeats(self, s: str, k: int) -> int:
        # 1. 样例 1 中的一步  s="havefunonleetcode", k=5 → cnt={"h":1,"a":1,"v":1,"e":1,"f":1}。
        cnt = Counter(s[:k])
        ans = int(len(cnt) == k)
        for i in range(k, len(s)):
            # 2. cnt 以 s[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s[i]] += 1
            cnt[s[i - k]] -= 1
            if cnt[s[i - k]] == 0:
                cnt.pop(s[i - k])
            ans += int(len(cnt) == k)
        return ans

# 解法 2 · 枚举所有候选
# The most direct approach is to examine every substring of length `k` and check if it contains all unique characters. For each starting position, we scan `k` characters and track their frequencies. If any character appears more than once, we stop early and move to the next substring.
# 时间: O(n · min(m, k)) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-k-length-substrings-with-no-repeated-characters.md
class SolutionV2:
    def numKLenSubstrNoRepeats(self, s: str, k: int) -> int:
        # 边界自测  令 k 恰好等于 26，不会进入这一分支。若改变比较符号，最小反例是什么？
        if k > 26:
            return 0
        answer = 0
        n = len(s)

        for i in range(n - k + 1):
            # Initializing an empty frequency array
            freq = [0] * 26

            for j in range(i, i + k):
                curr_char = ord(s[j]) - ord("a")

                # Incrementing the frequency of current character
                freq[curr_char] += 1

                # If a repeated character is found, we stop the loop
                if freq[curr_char] > 1:
                    break
            else:
                # If the substring does not have any repeated characters,
                # we increment the answer
                answer += 1

        return answer

Solution = SolutionV1



# 解法 3 · 哈希集合
# 时间 O(n)，空间 O(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-k-length-substrings-with-no-repeated-characters.cpp
# Time:  O(n)
# Space: O(k)

class SolutionV3(object):
    def numKLenSubstrNoRepeats(self, S, K):
        """
        :type S: str
        :type K: int
        :rtype: int
        """
        result, i = 0, 0
        lookup = set()
        for j in range(len(S)):
            while S[j] in lookup:
                lookup.remove(S[i])
                i += 1
            lookup.add(S[j])
            result += j-i+1 >= K
        return result
