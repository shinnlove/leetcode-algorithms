# LT_3781_堆与TopK_二进制交换后的最大分数

[Java（2 解）](<java/LT3781MaximumScoreAfterBinarySwaps.java>) · [Python（1 解）](<python/lt3781_maximum_score_after_binary_swaps.py>) · [C++（1 解）](<cpp/LT3781MaximumScoreAfterBinarySwaps.cpp>)

全局 **#1726 / 2000** · **20.65 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3781 · 美国站 3781 · Maximum Score After Binary Swaps · 贪心、数组、字符串、堆（优先队列）

[中国站](https://leetcode.cn/problems/maximum-score-after-binary-swaps/) · [美国站](https://leetcode.com/problems/maximum-score-after-binary-swaps/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个长度为 n 的整数数组 nums 和一个相同长度的二进制字符串 s 。

一开始，你的分数为 0。对于每一个 s[i] = '1' 的下标 i ，都会为分数贡献 nums[i] 。

你可以执行 任意 次操作（包括零次）。在一次操作中，你可以选择一个下标 i （ 0 <= i < n - 1 ），满足 s[i] = '0' 且 s[i + 1] = '1' ，并交换这两个字符。

返回一个整数，表示你可以获得的 最大可能分数 。

n == nums.length == s.length
1 <= n <= 10^(5)
1 <= nums[i] <= 10^(9)
s[i] 是 '0' 或 '1'

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [2,1,5,2,3], s = "01010"` | `7` |
| 2 | `nums = [4,7,2,9], s = "0000"` | `0` |

先试算 `maximumScore` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

`1` 只能与左边的 `0` 交换，因而每个 `1` 可以取到它出现时堆中尚未被取走的最大值。

## 04 · 找到瓶颈

从左到右把 $nums[i]$ 放入大根堆，遇到 `1` 就取出当前堆顶加入答案。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（大根堆）</summary>

`1` 只能与左边的 `0` 交换，因而每个 `1` 可以取到它出现时堆中尚未被取走的最大值。从左到右把 $nums[i]$ 放入大根堆，遇到 `1` 就取出当前堆顶加入答案。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [2,1] → [5,1] → [5,1,2]。
2. 本轮对 ans 的贡献是 pq.poll()。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [2,1,5,2,3], s = "01010"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = 0` | — | `ans=0` |
| `heappush(pq, -x)` | `pq=[], x=2` | `pq=[-2]` |
| `heappush(pq, -x)` | `pq=[-2], x=1` | `pq=[-2,-1]` |
| 判断 `c == '1'` | `c="1", nums=[2,1,5,2,3], s="01010"` | `True` |
| `ans -= heappop(pq)` | `ans=0, pq=[-2,-1]` | `ans=2` |
| 判断 `c == '1'` | `c="0", nums=[2,1,5,2,3], s="01010"` | `False` |
| `ans -= heappop(pq)` | `ans=2, pq=[-5,-1,-2]` | `ans=7` |
| 返回 `ans` | `nums=[2,1,5,2,3], s="01010", ans=7` | `7` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

只允许把 01 换成 10。扫到第一个 1 时，它能把分数贡献给哪些位置？能选右边的高分吗？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（大根堆）**。

样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [2,1] → [5,1] → [5,1,2]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 pq 放入下一个候选，考虑 x
2. c 满足什么条件才执行下面的操作？
3. 从 pq 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long maximumScore(int[] nums, String s) {
        long ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            char c = s.charAt(i);
            /* TODO 1 · 向 pq 放入下一个候选，考虑 x */;
            if (/* TODO 2 · c 满足什么条件才执行下面的操作？ */) {
                ans += /* TODO 3 · 从 pq 获取候选，判断是否同时移除 */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（大根堆）</summary>

```java
class Solution {
    public long maximumScore(int[] nums, String s) {
        long ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            char c = s.charAt(i);
            pq.offer(x);
            if (c == '1') {
                ans += pq.poll();
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3781MaximumScoreAfterBinarySwaps`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maximumScore`。各语言的实现编号见第 11 节。

`python3 run.py --id 3781 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3781 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `ans = 0` 改为 `ans = 1`，这一个初值或标记值会影响后续处理。本地样例 2 的参数为 `[[4,7,2,9],"0000"]`，修改后得到 `1`，参考结果为 `0`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。 |
| Java 2 | 优先队列、队列 | 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **优先队列（大根堆）** 与 **优先队列、队列**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（大根堆） · 补充实现</summary>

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

</details>

<details>
<summary>优先队列、队列</summary>

代码使用显式栈。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `maximumScore` using the Python version. With `c="1", nums=[2,1,5,2,3], s="01010"`, the condition `c == '1'` evaluates to `True`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的优先队列（大根堆）各自维护什么状态。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的优先队列（大根堆）各自维护什么状态。 |
| [871 最低加油次数](<LT_0871_堆与TopK_最低加油次数.md>) | 同一专题。比较「最低加油次数」的贪心 + 优先队列（大根堆）与本题的优先队列（大根堆）各自维护什么状态。 |
| [1383 最大的团队表现值](<LT_1383_堆与TopK_最大的团队表现值.md>) | 同一专题。比较「最大的团队表现值」的贪心 + 优先队列（小根堆）与本题的优先队列（大根堆）各自维护什么状态。 |
| [659 分割数组为连续子序列](<LT_0659_堆与TopK_分割数组为连续子序列.md>) | 同一专题。比较「分割数组为连续子序列」的哈希表 + 优先队列（小根堆）与本题的优先队列（大根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-score-after-binary-swaps/) · [美国站](https://leetcode.com/problems/maximum-score-after-binary-swaps/) · [官方正文未核实](https://leetcode.com/problems/maximum-score-after-binary-swaps/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3781_maximum_score_after_binary_swaps/Solution.java)

公司样本命中 Amazon。F 频率 4.35，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>
