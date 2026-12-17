# LT_2974_堆与TopK_最小数字游戏

[Java（2 解）](<java/LT2974MinimumNumberGame.java>) · [Python（2 解）](<python/lt2974_minimum_number_game.py>) · [C++（2 解）](<cpp/LT2974MinimumNumberGame.cpp>)

全局 **#1112 / 2000** · **28.19 分** · 简单 · 09_堆与TopK / 04_堆辅助贪心

中国站 2974 · 美国站 2974 · Minimum Number Game · 数组、排序、模拟、堆（优先队列）

[中国站](https://leetcode.cn/problems/minimum-number-game/) · [美国站](https://leetcode.com/problems/minimum-number-game/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

你有一个下标从 0 开始、长度为 偶数 的整数数组 nums ，同时还有一个空数组 arr 。Alice 和 Bob 决定玩一个游戏，游戏中每一轮 Alice 和 Bob 都会各自执行一次操作。游戏规则如下：

每一轮，Alice 先从 nums 中移除一个 最小 元素，然后 Bob 执行同样的操作。
接着，Bob 会将移除的元素添加到数组 arr 中，然后 Alice 也执行同样的操作。
游戏持续进行，直到 nums 变为空。

返回结果数组 arr 。

1 <= nums.length <= 100
1 <= nums[i] <= 100
nums.length % 2 == 0

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [5,4,2,3]` | `[3,2,5,4]` |
| 2 | `nums = [2,5]` | `[5,2]` |

先试算 `numberGame` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

每轮取出两个当前最小数，却按「先放较大、再放较小」写入答案。等价于反复弹出堆顶两个元素并交换顺序追加。

## 04 · 找到瓶颈

$n ≤ 100$ 且为偶数，堆模拟与题面过程一致。

## 05 · 推导算法

<details>
<summary>查看推导 · 模拟 + 优先队列（小根堆）</summary>

每轮取出两个当前最小数，却按「先放较大、再放较小」写入答案。等价于反复弹出堆顶两个元素并交换顺序追加。 $n ≤ 100$ 且为偶数，堆模拟与题面过程一致。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `nums = [5,4,2,3]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `heapify(nums)` | `nums=[5,4,2,3]` | `nums=[2,3,5,4]` |
| `ans = []` | — | `ans=[]` |
| `a, b = (heappop(nums), heappop(nums))` | `nums=[2,3,5,4]` | `a=2, b=3` |
| `ans.append(b)` | `b=3, ans=[]` | `ans=[3]` |
| `ans.append(a)` | `a=2, ans=[3]` | `ans=[3,2]` |
| `a, b = (heappop(nums), heappop(nums))` | `nums=[4,5]` | `a=4, b=5` |
| `ans.append(b)` | `b=5, ans=[3,2]` | `ans=[3,2,5]` |
| `ans.append(a)` | `a=4, ans=[3,2,5]` | `ans=[3,2,5,4]` |
| 返回 `ans` | `nums=[], ans=[3,2,5,4]` | `[3,2,5,4]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

若这一轮最小的两个数是 2 和 5，谁先拿走哪一个？把数放进结果时，顺序还相同吗？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **模拟 + 优先队列（小根堆）**。

$n ≤ 100$ 且为偶数，堆模拟与题面过程一致。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 pq 放入下一个候选，考虑 x
2. pq 满足什么条件时还有元素可处理？
3. 从 pq 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] numberGame(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            /* TODO 1 · 向 pq 放入下一个候选，考虑 x */;
        }
        int[] ans = new int[nums.length];
        int i = 0;
        while (/* TODO 2 · pq 满足什么条件时还有元素可处理？ */) {
            int a = pq.poll();

            ans[i++] = /* TODO 3 · 从 pq 获取候选，判断是否同时移除 */;
            ans[i++] = a;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 模拟 + 优先队列（小根堆）</summary>

```java
class Solution {
    public int[] numberGame(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.offer(x);
        }
        int[] ans = new int[nums.length];
        int i = 0;
        while (!pq.isEmpty()) {
            int a = pq.poll();

            ans[i++] = pq.poll();
            ans[i++] = a;
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2974MinimumNumberGame`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `numberGame`。各语言的实现编号见第 11 节。

`python3 run.py --id 2974 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2974 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**专题自测**　需要资金 10 的高收益项目在本金只有 3 时还不能选。不要让尚未满足条件的候选挡住当前可执行的选择。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 + 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 排序 + 交换 | 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。 |

## 12 · 解法与取舍

先对照 **模拟 + 优先队列（小根堆）** 与 **排序 + 交换**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>模拟 + 优先队列（小根堆） · 补充实现</summary>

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

</details>

<details>
<summary>排序 + 交换</summary>

方法一维护堆，但全局最小值序列在排序后即确定：相邻的 $(a_{2i},a_{2i+1})$ 正是每轮弹出的一对。交换这两位后写入，无需动态结构。时间仍由排序主导。

</details>

## 13 · 面试追问

**用堆快速找到局部最优，能证明最终全局最优吗？**

<details>
<summary>展开参考思路</summary>

堆只实现取候选的规则。还要说明局部选择可以替代某个最优解的选择，并保持剩余部分可行。

</details>

## 14 · 英文回答

> I’ll walk through one step of `numberGame` using the Python version. With `nums=[], ans=[3,2,5,4]`, the expression `ans` returns `[3,2,5,4]`.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 同一专题。比较「IPO」的贪心 + 优先队列（双堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 同一专题。比较「最大子序列的分数」的排序 + 优先队列（小根堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [3362 零数组变换 III](<LT_3362_堆与TopK_零数组变换_III.md>) | 同一专题。比较「零数组变换 III」的贪心 + 差分数组 + 优先队列与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [857 雇佣 K 名工人的最低成本](<LT_0857_堆与TopK_雇佣_K_名工人的最低成本.md>) | 同一专题。比较「雇佣 K 名工人的最低成本」的贪心 + 优先队列（大根堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |
| [630 课程表 III](<LT_0630_堆与TopK_课程表_III.md>) | 同一专题。比较「课程表 III」的贪心 + 优先队列（大根堆）与本题的模拟 + 优先队列（小根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/minimum-number-game/) · [美国站](https://leetcode.com/problems/minimum-number-game/) · [中文官方正文](https://leetcode.cn/problems/minimum-number-game/solutions/zui-xiao-shu-zi-you-xi-by-leetcode-solut-qcct/)

官方正文列出 方法一：排序。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 7.29，B 覆盖 9.90，C 官方清单 0，T 迁移 6，E 学习成本 5。

</details>
