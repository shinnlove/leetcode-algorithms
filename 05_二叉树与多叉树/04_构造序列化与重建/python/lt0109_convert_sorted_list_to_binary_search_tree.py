# LeetCode 109 · 有序链表转换二叉搜索树 / Convert Sorted List to Binary Search Tree · Medium
# 配套笔记  ../LT_0109_二叉树与多叉树_有序链表转换二叉搜索树.md
# 输入改为链表，可用中序模拟避免反复找中点。
# 手算样例 1（参数列表 → 参考结果）  [[-10,-3,0,5,9]] → [0,-3,9,-10,null,5]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #410
# https://leetcode.cn/problems/convert-sorted-list-to-binary-search-tree/
# DFS、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0109.Convert%20Sorted%20List%20to%20Binary%20Search%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/109.%20Convert%20Sorted%20List%20to%20Binary%20Search%20Tree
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

# 解法 1 · DFS
# 以 dfs(i, mid - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 链表不能按下标 $O(1)$ 取中点，若每次快慢指针找中点再递归，时间是 $O(n log n)$。节点数可达 $2× 10^4$。 有序链表与有序数组一样对应中序序列。先线性扫成数组，之后与「有序数组建平衡 BST」相同：取区间中点为根并递归两侧。额外 $O(n)$ 空间换来每次 $O(1)$ 定位中点。 我们先将链表转换为数组 $nums$，然后使用深度优先搜索构造二叉搜索树。 我们定义一个函数 $dfs(i, j)$，其中 $i$ 和 $j$ 表示当前区间为 $[i, j]$。每次我们选择区间中间位置 $mid$ 的数字作为根节点，递归地构造左侧区间 $[i, mid - 1]$ 的子树，以及右侧区间 $[mid + 1, j]$ 的子树。最后返回 $mid$ 对应的节点作为当前子树的根节点。 在主函数中，我们只需要调用 $dfs(0, n - 1)$ 并返回即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是链表的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0109.Convert%20Sorted%20List%20to%20Binary%20Search%20Tree/README.md
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class SolutionV1:
    def sortedListToBST(self, head: Optional[ListNode]) -> Optional[TreeNode]:
        def dfs(i: int, j: int) -> Optional[TreeNode]:
            if i > j:
                return None
            mid = (i + j) >> 1
            l, r = dfs(i, mid - 1), dfs(mid + 1, j)
            return TreeNode(nums[mid], l, r)

        nums = []
        while head:
            nums.append(head.val)
            # 样例 1 中的一步  head.next=-3→0→5→9, head=-10→-3→0→5→9 → head=-3→0→5→9。
            head = head.next
        return dfs(0, len(nums) - 1)

# 解法 2 · 递归
# 时间 O(nlog n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/109.%20Convert%20Sorted%20List%20to%20Binary%20Search%20Tree
class SolutionV2:
  def sortedListToBST(self, head: ListNode | None) -> TreeNode | None:
    arr = []

    # Construct the array.
    curr = head
    while curr:
      arr.append(curr.val)
      curr = curr.next

    def helper(l: int, r: int) -> TreeNode | None:
      if l > r:
        return None
      m = (l + r) // 2
      root = TreeNode(arr[m])
      # 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
      root.left = helper(l, m - 1)
      root.right = helper(m + 1, r)
      return root

    return helper(0, len(arr) - 1)


Solution = SolutionV1
