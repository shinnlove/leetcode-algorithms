# LT_2974_堆与TopK_最小数字游戏

[Java（2 解）](<LT2974MinimumNumberGame.java>) · [Python（2 解）](<lt2974_minimum_number_game.py>) · [C++（2 解）](<LT2974MinimumNumberGame.cpp>)

全局 **#1112 / 2000** · **28.19 分** · 简单 · 09_堆与TopK / 04_堆辅助贪心

中国站 2974 · 美国站 2974 · Minimum Number Game · 数组、排序、模拟、堆（优先队列）

## 题意与边界

你有一个下标从 0 开始、长度为 偶数 的整数数组 nums ，同时还有一个空数组 arr 。Alice 和 Bob 决定玩一个游戏，游戏中每一轮 Alice 和 Bob 都会各自执行一次操作。游戏规则如下： 

 
 每一轮，Alice 先从 nums 中移除一个 最小 元素，然后 Bob 执行同样的操作。 
 接着，Bob 会将移除的元素添加到数组 arr 中，然后 Alice 也执行同样的操作。 
 游戏持续进行，直到 nums 变为空。 
 

 返回结果数组 arr 。

1 <= nums.length <= 100 
 1 <= nums[i] <= 100 
 nums.length % 2 == 0

输入 `[[5,4,2,3]]` → `[3,2,5,4]`

输入 `[[2,5]]` → `[5,2]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 + 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 排序 + 交换 | 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。 |

### 模拟 + 优先队列（小根堆）

每轮取出两个当前最小数，却按「先放较大、再放较小」写入答案。等价于反复弹出堆顶两个元素并交换顺序追加。 $n ≤ 100$ 且为偶数，堆模拟与题面过程一致。

```python
class Solution:
    def numberGame(self, nums: list[int]) -> list[int]:
        heapify(nums)
        ans = []
        while nums:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            a, b = heappop(nums), heappop(nums)
            ans.append(b)
            ans.append(a)
        return ans
```

### 排序 + 交换

方法一维护堆，但全局最小值序列在排序后即确定：相邻的 $(a_{2i},a_{2i+1})$ 正是每轮弹出的一对。交换这两位后写入，无需动态结构。时间仍由排序主导。

## 三语源码与本地验证

Java 类 `LT2974MinimumNumberGame`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `numberGame`。每种语言的编号与上表一致。

`python3 run.py --id 2974 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 同一专题。比较「IPO」的贪心 + 优先队列（双堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 同一专题。比较「最大子序列的分数」的排序 + 优先队列（小根堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [3362 零数组变换 III](<LT_3362_堆与TopK_零数组变换_III.md>) | 同一专题。比较「零数组变换 III」的贪心 + 差分数组 + 优先队列与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [857 雇佣 K 名工人的最低成本](<LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 同一专题。比较「雇佣 K 名工人的最低成本」的贪心 + 优先队列（大根堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [630 课程表 III](<LT_0630_堆与TopK_课程表_III.md>) | 同一专题。比较「课程表 III」的贪心 + 优先队列（大根堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-number-game/) · [美国站](https://leetcode.com/problems/minimum-number-game/) · [中文官方正文](https://leetcode.cn/problems/minimum-number-game/solutions/zui-xiao-shu-zi-you-xi-by-leetcode-solut-qcct/)

官方正文列出 方法一：排序。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 7.29，B 覆盖 9.90，C 官方清单 0，T 迁移 6，E 学习成本 5。
