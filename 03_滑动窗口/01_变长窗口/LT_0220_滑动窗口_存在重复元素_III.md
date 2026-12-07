# LT_0220_滑动窗口_存在重复元素_III

[Java（2 解）](<LT0220ContainsDuplicateIII.java>) · [Python（2 解）](<lt0220_contains_duplicate_iii.py>) · [C++（3 解）](<LT0220ContainsDuplicateIII.cpp>)

全局 **#1022 / 2000** · **29.95 分** · 困难 · 03_滑动窗口 / 01_变长窗口

中国站 220 · 美国站 220 · Contains Duplicate III · 数组、桶排序、有序集合、排序、滑动窗口

## 题意与边界

给你一个整数数组 nums 和两个整数 indexDiff 和 valueDiff 。 

 找出满足下述条件的下标对 (i, j) ： 

 
 i != j , 
 abs(i - j) <= indexDiff 
 abs(nums[i] - nums[j]) <= valueDiff 
 

 如果存在，返回 true ； 否则，返回 false 。

2 <= nums.length <= 10^(5) 
 -10^(9) <= nums[i] <= 10^(9) 
 1 <= indexDiff <= nums.length 
 0 <= valueDiff <= 10^(9)

输入 `[[1,2,3,1],3,0]` → `true`

输入 `[[1,5,9,1,5,9],2,3]` → `false`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 滑动窗口 + 有序集合 | 时间复杂度 O(n log k)。其中 n 是数组 nums 的长度。对于每个元素，我们需要 O(log k) 的时间来查找有序集合中的元素，一共有 n 个元素，因此总时间复杂度是 O(n log k)。 |
| Java 2 · Python 2 · C++ 2 | 有序集合 | 时间 O(nlog k)，空间 O(k) |
| C++ 3 | BFS与二分查找 | 时间 O(nlogk)，空间 O(k) |

### 滑动窗口 + 有序集合

除下标差不超过 $indexDiff$ 外，还要求值差不超过 $valueDiff$。哈希只能判相等，无法在窗口内找“最接近”的数。
维护长度为 $indexDiff$ 的有序集合：对 $v$ 查找不小于 $v-valueDiff$ 的最小元，若它也不超过 $v+valueDiff$ 则成功。随后插入 $v$，并删去滑出窗口的元素。

我们维护一个大小为 $k$ 的滑动窗口，窗口中的元素保持有序。

遍历数组 $nums$，对于每个元素 $nums[i]$，我们在有序集合中查找第一个大于等于 $nums[i] - t$ 的元素，如果元素存在，并且该元素小于等于 $nums[i] + t$，说明找到了一对符合条件的元素，返回 `true`。否则，我们将 $nums[i]$ 插入到有序集合中，并且如果有序集合的大小超过了 $k$，我们需要将最早加入有序集合的元素删除。

```python
class Solution:
    def containsNearbyAlmostDuplicate(
        self, nums: list[int], indexDiff: int, valueDiff: int
    ) -> bool:
        s = SortedSet()
        for i, v in enumerate(nums):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = s.bisect_left(v - valueDiff)
            if j < len(s) and s[j] <= v + valueDiff:
                return True
            s.add(v)
            if i >= indexDiff:
                s.remove(nums[i - indexDiff])
        return False
```

### 有序集合

完整实现位于本题的 Python 文件。返回处 `return False` 给出了这一版最终取值的位置。

### BFS与二分查找

搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

## 手写时容易漏掉

- 滑动窗口 + 有序集合：除下标差不超过 indexDiff 外，还要求值差不超过 valueDiff。哈希只能判相等，无法在窗口内找“最接近”的数。

## 三语源码与本地验证

Java 类 `LT0220ContainsDuplicateIII`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `containsNearbyAlmostDuplicate`。每种语言的编号与上表一致。

`python3 run.py --id 220 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [217 存在重复元素](<../../01_数组与哈希/01_查找与计数/LT_0217_数组与哈希_存在重复元素.md>) | 判断是否有重复 |
| [219 存在重复元素 II](<../../01_数组与哈希/01_查找与计数/LT_0219_数组与哈希_存在重复元素_II.md>) | 增加下标距离限制，维护最近出现位置 |
| [2817 限制条件下元素之间的最小绝对差](<../../04_二分查找/01_有序查找与边界/LT_2817_二分查找_限制条件下元素之间的最小绝对差.md>) | 有序集合：要求下标距离至少为 x 的两数之差的最小绝对值。若对每个 i 在 [0,i-x] 中线性扫描，复杂度偏高。有序集合保存已经落后至少 x 的元素，对 nums[i] 查询前驱与后继，即可在对数时间内得到最近点 |
| [1488 避免洪水泛滥](<../../04_二分查找/01_有序查找与边界/LT_1488_二分查找_避免洪水泛滥.md>) | 贪心 + 二分查找：n\le 10^5，同一湖泊第二次下雨前必须抽干，否则洪水。晴天应留给「最近将再次下雨且尚未抽干」的湖，且抽干日必须在上次下雨之后。   有序集合保存晴天下标，哈希表记下每湖上次下雨日。再次下雨时在晴天中二分出第一次晚于该日的空档；没有则失败 |
| [2601 质数减法运算](<../../04_二分查找/01_有序查找与边界/LT_2601_二分查找_质数减法运算.md>) | 预处理质数 + 二分查找：每个位置至多减一次质数，且须使整个数组严格递增。若从左向右贪心，当前值压得过低可能让后续无法衔接；若对每个位置枚举全部质数， n \le 1000 且值域不超过 1000，时间尚可，但需要确定扫描方向 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/contains-duplicate-iii/) · [美国站](https://leetcode.com/problems/contains-duplicate-iii/) · [中文官方正文](https://leetcode.cn/problems/contains-duplicate-iii/solutions/cun-zai-zhong-fu-yuan-su-iii-by-leetcode-bbkt/)

官方正文列出 方法一：滑动窗口 + 有序集合、方法二：桶。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0220.Contains%20Duplicate%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/220.%20Contains%20Duplicate%20III) · [C++3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/contains-duplicate-iii.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 9.05，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。
