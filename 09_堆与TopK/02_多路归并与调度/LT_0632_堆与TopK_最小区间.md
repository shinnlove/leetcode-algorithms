# LT_0632_堆与TopK_最小区间

[Java（2 解）](<LT0632SmallestRangeCoveringElementsFromKLists.java>) · [Python（3 解）](<lt0632_smallest_range_covering_elements_from_k_lists.py>) · [C++（2 解）](<LT0632SmallestRangeCoveringElementsFromKLists.cpp>)

全局 **#0581 / 2000** · **38.72 分** · 困难 · 09_堆与TopK / 02_多路归并与调度

中国站 632 · 美国站 632 · Smallest Range Covering Elements from K Lists · 贪心、数组、哈希表、排序、滑动窗口、堆（优先队列）

## 题意与边界

你有 k 个 非递减排列 的整数列表。找到一个 最小 区间，使得 k 个列表中的每个列表至少有一个数包含在其中。 

 我们定义如果 b-a < d-c 或者在 b-a == d-c 时 a < c ，则区间 [a,b] 比 [c,d] 小。

nums.length == k 
 1 <= k <= 3500 
 1 <= nums[i].length <= 50 
 -10^(5) <= nums[i][j] <= 10^(5) 
 nums[i] 按非递减顺序排列

输入 `[[[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]]` → `[20,24]`

输入 `[[[1,2,3],[1,2,3],[1,2,3]]]` → `[1,1]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 + 滑动窗口 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为所有数组中数字的个数。 |
| Java 2 · Python 2 · C++ 2 | 堆 | 时间 O(n^2log k), 其中 n = ／nums／，空间 O(k) |
| Python 3 | 排序与哈希计数 | 时间复杂度是O(N*log(N) + N)，空间复杂度是O(N)。其中N是所有数组的长度和。 |

### 排序 + 滑动窗口

要从 $k$ 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。
把所有 $(\text{值}, \text{组号})$ 排成一条有序序列后，问题变成最短窗口恰好覆盖 $k$ 个组。右端扩张、左端在组数仍为 $k$ 时收缩，用计数表维护窗口内的组。

我们将每个数字 $x$ 及其所在的组 $i$，构成数据项 $(x, i)$，存放在一个新的数组 $t$ 中，然后对 $t$ 按照数字的大小进行排序（类似于将多个有序数组合并成一个新的有序数组）。

接下来，我们遍历 $t$ 中的每个数据项，只看其中数字所在的组，用哈希表记录滑动窗口内的数字出现的组，如果组数为 $k$，说明当前窗口满足题目要求，此时算出窗口的起始和结束位置，更新答案。

```python
class Solution:
    def smallestRange(self, nums: list[list[int]]) -> list[int]:
        t = [(x, i) for i, v in enumerate(nums) for x in v]
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        t.sort()
        cnt = Counter()
        ans = [-inf, inf]
        j = 0
        for i, (b, v) in enumerate(t):
            cnt[v] += 1
            while len(cnt) == len(nums):
                a = t[j][0]
                x = b - a - (ans[1] - ans[0])
                if x < 0 or (x == 0 and a < ans[0]):
                    ans = [a, b]
                w = t[j][1]
                cnt[w] -= 1
                if cnt[w] == 0:
                    cnt.pop(w)
                j += 1
        return ans
```

### 堆

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。

### 排序与哈希计数

这个题是[76. Minimum Window Substring][1]的变形，第76题要我们查找出s中一个最小的窗口，使得这个窗口中包含t的所有字符。如果把本题的nums中的每个数组合并成一个总的数组，那么就是找出一个小的窗口，使得这个窗口包含有不同区间的最少一个字符。

所以把nums放到一个数组里面去，放的过程中需要把这个数组的索引号也放进去。然后就可以通过查找出一个小的区间，这个区间里包含所有数组的索引号了。就是第76题。

使用right指针向右搜索，同时要记录在left～right这个区间内包含的数组个数和。如果在[left,right]区间内，数组个数和的个数和与原始数组个数相等了，说明在这个区间是符合要求的一个区间，但是不一定是最短区间。

因此，现在要移动left指针，要求，在[left, right]区间内的数组出现个数应该把所有的数组个数都进行包含。同样使用cnt来验证是否包含了所有的数组。

在移动left指针的时候要注意存储最短的区间，当所有的循环都结束之后最短区间即为题目要求了。

这个题使用字典保存不同数组出现的次数，以此来维护cnt。

这个题是寻找子字符串的模板题，应该记住。

## 手写时容易漏掉

- 排序 + 滑动窗口：要从 k 个有序列表各取至少一个数，使覆盖区间最短。枚举每个列表的下标组合在总长度较大时不可行。   把所有 (值, 组号) 排成一条有序序列后，问题变成最短窗口恰好覆盖 k 个组。右端扩张、左端在组数仍为 k 时收缩，用计数表维护窗口内的组。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT0632SmallestRangeCoveringElementsFromKLists`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.merge`。题目入口 `smallestRange`。每种语言的编号与上表一致。

`python3 run.py --id 632 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [76 最小覆盖子串](<../../03_滑动窗口/01_变长窗口/LT_0076_滑动窗口_最小覆盖子串.md>) | 维护需求覆盖，满足后尽量缩小 |
| [1424 对角线遍历 II](<LT_1424_堆与TopK_对角线遍历_II.md>) | 排序：矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。   把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序 |
| [767 重构字符串](<../04_堆辅助贪心/LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [355 设计推特](<LT_0355_堆与TopK_设计推特.md>) | 用户时间线与堆合并：每条推文记录递增时间戳。取自己和关注者各自最近10条加入堆，弹出全局最近10条；任何人更早的推文不可能进入全局前10 |
| [1405 最长快乐字符串](<../04_堆辅助贪心/LT_1405_堆与TopK_最长快乐字符串.md>) | 贪心 + 优先队列：每次优先取剩余最多的字符；若它会导致三个连续相同字符，改取次多者并把首选放回。没有其他字符时必须结束，不能非法续接 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/smallest-range-covering-elements-from-k-lists/) · [美国站](https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/) · [中文官方正文](https://leetcode.cn/problems/smallest-range-covering-elements-from-k-lists/solutions/zui-xiao-qu-jian-by-leetcode-solution/)

官方正文列出 方法一：贪心 + 最小堆、方法二：哈希表 + 滑动窗口。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0632.Smallest%20Range%20Covering%20Elements%20from%20K%20Lists/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/632.%20Smallest%20Range%20Covering%20Elements%20from%20K%20Lists) · [Python3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/632.%20Smallest%20Range%20Covering%20Elements%20from%20K%20Lists%20%E6%9C%80%E5%B0%8F%E5%8C%BA%E9%97%B4.md)

公司样本命中 Google、Amazon、Meta。F 频率 14.82，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 2.0。
