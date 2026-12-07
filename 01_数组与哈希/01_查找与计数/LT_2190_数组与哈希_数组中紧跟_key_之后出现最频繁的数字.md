# LT_2190_数组与哈希_数组中紧跟_key_之后出现最频繁的数字

[Java（2 解）](<LT2190MostFrequentNumberFollowingKeyInAnArray.java>) · [Python（1 解）](<lt2190_most_frequent_number_following_key_in_an_array.py>) · [C++（1 解）](<LT2190MostFrequentNumberFollowingKeyInAnArray.cpp>)

全局 **#1918 / 2000** · **19.00 分** · 简单 · 01_数组与哈希 / 01_查找与计数

中国站 2190 · 美国站 2190 · Most Frequent Number Following Key In an Array · 数组、哈希表、计数

## 题意与边界

给你一个下标从 0 开始的整数数组 nums ，同时给你一个整数 key ，它在 nums 出现过。 

 统计 在 nums 数组中紧跟着 key 后面出现的不同整数 target 的出现次数。换言之， target 的出现次数为满足以下条件的 i 的数目： 

 
 0 <= i <= n - 2 
 nums[i] == key 且 
 nums[i + 1] == target 。 
 

 请你返回出现 最多 次数的 target 。测试数据保证出现次数最多的 target 是唯一的。

2 <= nums.length <= 1000 
 1 <= nums[i] <= 1000 
 测试数据保证答案是唯一的。

输入 `[[1,100,200,1,100],1]` → `100`

输入 `[[2,2,2,2,3],2]` → `2`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 遍历计数 | 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和数组 nums 中元素的最大值。 |
| Java 2 | 哈希表 | 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。 |

### 遍历计数

统计每个紧跟在 $key$ 之后的值出现次数，返回最频繁者（保证唯一）。一次扫描相邻对即可。 对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。 哈希表大小不超过值域。

```python
class Solution:
    def mostFrequent(self, nums: list[int], key: int) -> int:
        cnt = Counter()
        ans = mx = 0
        for a, b in pairwise(nums):
            if a == key:
                cnt[b] += 1
                if mx < cnt[b]:
                    mx = cnt[b]
                    ans = b
        return ans
```

### 哈希表

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT2190MostFrequentNumberFollowingKeyInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup`。题目入口 `mostFrequent`。每种语言的编号与上表一致。

`python3 run.py --id 2190 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1636 按照频率将数组升序排序](<LT_1636_数组与哈希_按照频率将数组升序排序.md>) | 题面列出的相似题。对照「按照频率将数组升序排序」的数组或哈希表计数，观察输入条件与返回值的变化。 |
| [169 多数元素](<LT_0169_数组与哈希_多数元素.md>) | 同一专题。比较「多数元素」的摩尔投票法与本题的遍历计数各自维护什么状态。 |
| [229 多数元素 II](<LT_0229_数组与哈希_多数元素_II.md>) | 同一专题。比较「多数元素 II」的题解实现与本题的遍历计数各自维护什么状态。 |
| [594 最长和谐子序列](<LT_0594_数组与哈希_最长和谐子序列.md>) | 同一专题。比较「最长和谐子序列」的哈希表与本题的遍历计数各自维护什么状态。 |
| [1512 好数对的数目](<LT_1512_数组与哈希_好数对的数目.md>) | 同一专题。比较「好数对的数目」的计数与本题的遍历计数各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/) · [美国站](https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/solutions/shu-zu-zhong-jin-gen-key-zhi-hou-chu-xia-elzm/)

官方正文列出 方法一：哈希表。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md) · [Java2](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2190.java)

公司样本命中 Google。F 频率 4.70，B 覆盖 3.30，C 官方清单 0，T 迁移 6，E 学习成本 5。
