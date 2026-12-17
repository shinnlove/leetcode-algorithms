# LT_2190_数组与哈希_数组中紧跟_key_之后出现最频繁的数字

[Java（2 解）](<java/LT2190MostFrequentNumberFollowingKeyInAnArray.java>) · [Python（1 解）](<python/lt2190_most_frequent_number_following_key_in_an_array.py>) · [C++（1 解）](<cpp/LT2190MostFrequentNumberFollowingKeyInAnArray.cpp>)

全局 **#1918 / 2000** · **19.00 分** · 简单 · 01_数组与哈希 / 01_查找与计数

中国站 2190 · 美国站 2190 · Most Frequent Number Following Key In an Array · 数组、哈希表、计数

[中国站](https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/) · [美国站](https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个下标从 0 开始的整数数组 nums ，同时给你一个整数 key ，它在 nums 出现过。

统计 在 nums 数组中紧跟着 key 后面出现的不同整数 target 的出现次数。换言之， target 的出现次数为满足以下条件的 i 的数目：

0 <= i <= n - 2
nums[i] == key 且
nums[i + 1] == target 。

请你返回出现 最多 次数的 target 。测试数据保证出现次数最多的 target 是唯一的。

2 <= nums.length <= 1000
1 <= nums[i] <= 1000
测试数据保证答案是唯一的。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [1,100,200,1,100], key = 1` | `100` |
| 2 | `nums = [2,2,2,2,3], key = 2` | `2` |

一次扫描相邻对即可。

## 03 · 先想一个直接做法

统计每个紧跟在 $key$ 之后的值出现次数，返回最频繁者（保证唯一）。

## 04 · 找到瓶颈

一次扫描相邻对即可。对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。

## 05 · 推导算法

<details>
<summary>查看推导 · 遍历计数</summary>

统计每个紧跟在 $key$ 之后的值出现次数，返回最频繁者（保证唯一）。一次扫描相邻对即可。 对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。 哈希表大小不超过值域。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [1,100,200,1,100], key = 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `a == key` | `a=1, key=1, nums=[1,100,200,1,100]` | `True` |
| `cnt[b] += 1` | `b=100` | `cnt[100]=1` |
| 判断 `mx < cnt[b]` | `mx=0, cnt[100]=1, b=100` | `True` |
| `mx = cnt[b]` | `cnt[100]=1, b=100` | `mx=1` |
| `ans = b` | `b=100` | `ans=100` |
| `cnt[b] += 1` | `cnt[100]=1, b=100` | `cnt[100]=2` |
| `mx = cnt[b]` | `cnt[100]=2, b=100` | `mx=2` |
| 返回 `ans` | `nums=[1,100,200,1,100], key=1, ans=100` | `100` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **遍历计数**。

哈希表大小不超过值域。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. nums、i、key 满足什么条件才执行下面的操作？
2. mx、cnt、nums 如何比较？注意等号归哪一侧
3. 用 nums、i 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int mostFrequent(int[] nums, int key) {
        int[] cnt = new int[1001];
        int ans = 0, mx = 0;
        for (int i = 0; i < nums.length - 1; ++i) {
            if (/* TODO 1 · nums、i、key 满足什么条件才执行下面的操作？ */) {
                if (/* TODO 2 · mx、cnt、nums 如何比较？注意等号归哪一侧 */) {
                    mx = cnt[nums[i + 1]];
                    ans = /* TODO 3 · 用 nums、i 选取正确的下标并计算本轮的值 */;
                }
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 遍历计数</summary>

```java
class Solution {
    public int mostFrequent(int[] nums, int key) {
        int[] cnt = new int[1001];
        int ans = 0, mx = 0;
        for (int i = 0; i < nums.length - 1; ++i) {
            if (nums[i] == key) {
                if (mx < ++cnt[nums[i + 1]]) {
                    mx = cnt[nums[i + 1]];
                    ans = nums[i + 1];
                }
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2190MostFrequentNumberFollowingKeyInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup`。题目入口 `mostFrequent`。各语言的实现编号见第 11 节。

`python3 run.py --id 2190 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2190 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `cnt[b] += 1` 改为 `cnt[b] -= 1`，该位置的更新方向反了。本地样例 2 的参数为 `[[2,2,2,2,3],2]`，修改后得到 `0`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 遍历计数 | 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和数组 nums 中元素的最大值。 |
| Java 2 | 哈希表 | 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。 |

## 12 · 解法与取舍

先对照 **遍历计数** 与 **哈希表**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>遍历计数 · 补充实现</summary>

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

</details>

<details>
<summary>哈希表</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「1636 按照频率将数组升序排序」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「按照频率将数组升序排序」的数组或哈希表计数，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `mostFrequent` using the Python version. With `a=1, key=1, nums=[1,100,200,1,100]`, the condition `a == key` evaluates to `True`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1636 按照频率将数组升序排序](<LT_1636_数组与哈希_按照频率将数组升序排序.md>) | 题面列出的相似题。对照「按照频率将数组升序排序」的数组或哈希表计数，观察输入条件与返回值的变化。 |
| [169 多数元素](<LT_0169_数组与哈希_多数元素.md>) | 同一专题。比较「多数元素」的摩尔投票法与本题的遍历计数各自维护什么状态。 |
| [229 多数元素 II](<LT_0229_数组与哈希_多数元素_II.md>) | 同一专题。比较「多数元素 II」的题解实现与本题的遍历计数各自维护什么状态。 |
| [594 最长和谐子序列](<LT_0594_数组与哈希_最长和谐子序列.md>) | 同一专题。比较「最长和谐子序列」的哈希表与本题的遍历计数各自维护什么状态。 |
| [1512 好数对的数目](<LT_1512_数组与哈希_好数对的数目.md>) | 同一专题。比较「好数对的数目」的计数与本题的遍历计数各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/) · [美国站](https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/solutions/shu-zu-zhong-jin-gen-key-zhi-hou-chu-xia-elzm/)

官方正文列出 方法一：哈希表。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md) · [Java2](https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2190.java)

公司样本命中 Google。F 频率 4.70，B 覆盖 3.30，C 官方清单 0，T 迁移 6，E 学习成本 5。

</details>
