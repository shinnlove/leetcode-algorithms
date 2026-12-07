# LT_3781_堆与TopK_二进制交换后的最大分数

[Java（2 解）](<LT3781MaximumScoreAfterBinarySwaps.java>) · [Python（1 解）](<lt3781_maximum_score_after_binary_swaps.py>) · [C++（1 解）](<LT3781MaximumScoreAfterBinarySwaps.cpp>)

全局 **#1726 / 2000** · **20.65 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3781 · 美国站 3781 · Maximum Score After Binary Swaps · 贪心、数组、字符串、堆（优先队列）

## 题意与边界

给你一个长度为 n 的整数数组 nums 和一个相同长度的二进制字符串 s 。 

 一开始，你的分数为 0。对于每一个 s[i] = '1' 的下标 i ，都会为分数贡献 nums[i] 。 

 你可以执行 任意 次操作（包括零次）。在一次操作中，你可以选择一个下标 i （ 0 <= i < n - 1 ），满足 s[i] = '0' 且 s[i + 1] = '1' ，并交换这两个字符。 

 返回一个整数，表示你可以获得的 最大可能分数 。

n == nums.length == s.length 
 1 <= n <= 10^(5) 
 1 <= nums[i] <= 10^(9) 
 s[i] 是 '0' 或 '1'

输入 `[[2,1,5,2,3],"01010"]` → `7`

输入 `[[4,7,2,9],"0000"]` → `0`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。 |
| Java 2 | 优先队列、队列 | 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

### 优先队列（大根堆）

`1` 只能与左边的 `0` 交换，因而每个 `1` 可以取到它出现时堆中尚未被取走的最大值。从左到右把 $nums[i]$ 放入大根堆，遇到 `1` 就取出当前堆顶加入答案。

```python
class Solution:
    def maximumScore(self, nums: list[int], s: str) -> int:
        ans = 0
        pq = []
        for x, c in zip(nums, s):
            heappush(pq, -x)
            if c == "1":
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                ans -= heappop(pq)
        return ans
```

### 优先队列、队列

代码使用显式栈。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

## 三语源码与本地验证

Java 类 `LT3781MaximumScoreAfterBinarySwaps`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maximumScore`。每种语言的编号与上表一致。

`python3 run.py --id 3781 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的优先队列（大根堆）各自维护什么状态。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的优先队列（大根堆）各自维护什么状态。 |
| [871 最低加油次数](<LT_0871_堆与TopK_最低加油次数.md>) | 同一专题。比较「最低加油次数」的贪心 + 优先队列（大根堆）与本题的优先队列（大根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的优先队列（大根堆）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/maximum-score-after-binary-swaps/) · [美国站](https://leetcode.com/problems/maximum-score-after-binary-swaps/) · [官方正文未核实](https://leetcode.com/problems/maximum-score-after-binary-swaps/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3781_maximum_score_after_binary_swaps/Solution.java)

公司样本命中 Amazon。F 频率 4.35，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。
