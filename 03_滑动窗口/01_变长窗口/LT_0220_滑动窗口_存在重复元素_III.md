# LT_0220_滑动窗口_存在重复元素_III

[Java（2 解）](<java/LT0220ContainsDuplicateIII.java>) · [Python（2 解）](<python/lt0220_contains_duplicate_iii.py>) · [C++（3 解）](<cpp/LT0220ContainsDuplicateIII.cpp>)

全局 **#1022 / 2000** · **29.95 分** · 困难 · 03_滑动窗口 / 01_变长窗口

中国站 220 · 美国站 220 · Contains Duplicate III · 数组、桶排序、有序集合、排序、滑动窗口

[中国站](https://leetcode.cn/problems/contains-duplicate-iii/) · [美国站](https://leetcode.com/problems/contains-duplicate-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [1,2,3,1], indexDiff = 3, valueDiff = 0` | `true` |
| 2 | `nums = [1,5,9,1,5,9], indexDiff = 2, valueDiff = 3` | `false` |

维护长度为 $indexDiff$ 的有序集合：对 $v$ 查找不小于 $v-valueDiff$ 的最小元，若它也不超过 $v+valueDiff$ 则成功。

## 03 · 先想一个直接做法

除下标差不超过 $indexDiff$ 外，还要求值差不超过 $valueDiff$。

## 04 · 找到瓶颈

哈希只能判相等，无法在窗口内找“最接近”的数。

## 05 · 推导算法

<details>
<summary>查看推导 · 滑动窗口 + 有序集合</summary>

除下标差不超过 $indexDiff$ 外，还要求值差不超过 $valueDiff$。哈希只能判相等，无法在窗口内找“最接近”的数。
维护长度为 $indexDiff$ 的有序集合：对 $v$ 查找不小于 $v-valueDiff$ 的最小元，若它也不超过 $v+valueDiff$ 则成功。随后插入 $v$，并删去滑出窗口的元素。

我们维护一个大小为 $k$ 的滑动窗口，窗口中的元素保持有序。

遍历数组 $nums$，对于每个元素 $nums[i]$，我们在有序集合中查找第一个大于等于 $nums[i] - t$ 的元素，如果元素存在，并且该元素小于等于 $nums[i] + t$，说明找到了一对符合条件的元素，返回 `true`。否则，我们将 $nums[i]$ 插入到有序集合中，并且如果有序集合的大小超过了 $k$，我们需要将最早加入有序集合的元素删除。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [1,2,3,1], indexDiff = 3, valueDiff = 0`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `s = SortedSet()` | — | `s=set()` |
| `s.add(v)` | `v=1, s=set()` | `s={1}` |
| `j = s.bisect_left(v - valueDiff)` | `v=2, valueDiff=0, s={1}` | `j=1` |
| `s.add(v)` | `v=2, s={1}` | `s={1,2}` |
| `j = s.bisect_left(v - valueDiff)` | `v=3, valueDiff=0, s={1,2}` | `j=2` |
| 判断 `i >= indexDiff` | `i=2, indexDiff=3, nums=[1,2,3,1]` | `False` |
| 判断 `j < len(s) and s[j] <= v + valueDiff` | `j=0, s={1,2,3}, v=1` | `True` |
| 返回 `True` | `nums=[1,2,3,1], indexDiff=3, valueDiff=0` | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

滑动窗口 + 有序集合：除下标差不超过 indexDiff 外，还要求值差不超过 valueDiff。哈希只能判相等，无法在窗口内找“最接近”的数。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **滑动窗口 + 有序集合**。

随后插入 $v$，并删去滑出窗口的元素。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. x、nums、i 何时可直接判定成功？
2. 向 ts 写入本轮所需的元素，考虑 nums、i
3. 从 ts 移除本轮不再需要的元素，考虑 nums、i、indexDiff

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> ts = new TreeSet<>();
        for (int i = 0; i < nums.length; ++i) {
            Long x = ts.ceiling((long) nums[i] - (long) valueDiff);
            if (/* TODO 1 · x、nums、i 何时可直接判定成功？ */) {
                return true;
            }
            /* TODO 2 · 向 ts 写入本轮所需的元素，考虑 nums、i */;
            if (i >= indexDiff) {
                /* TODO 3 · 从 ts 移除本轮不再需要的元素，考虑 nums、i、indexDiff */;
            }
        }
        return false;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 滑动窗口 + 有序集合</summary>

```java
class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> ts = new TreeSet<>();
        for (int i = 0; i < nums.length; ++i) {
            Long x = ts.ceiling((long) nums[i] - (long) valueDiff);
            if (x != null && x <= (long) nums[i] + (long) valueDiff) {
                return true;
            }
            ts.add((long) nums[i]);
            if (i >= indexDiff) {
                ts.remove((long) nums[i - indexDiff]);
            }
        }
        return false;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0220ContainsDuplicateIII`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `containsNearbyAlmostDuplicate`。各语言的实现编号见第 11 节。

`python3 run.py --id 220 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 220 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 滑动窗口 + 有序集合：除下标差不超过 indexDiff 外，还要求值差不超过 valueDiff。哈希只能判相等，无法在窗口内找“最接近”的数。

**改错一处会怎样？** 在 Python 解法 1 中，把 `s[j] <= v + valueDiff` 改为 `s[j] < v + valueDiff`，两边相等时这个条件会从真变假。本地样例 1 的参数为 `[[1,2,3,1],3,0]`，修改后得到 `False`，参考结果为 `True`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 滑动窗口 + 有序集合 | 时间复杂度 O(n log k)。其中 n 是数组 nums 的长度。对于每个元素，我们需要 O(log k) 的时间来查找有序集合中的元素，一共有 n 个元素，因此总时间复杂度是 O(n log k)。 |
| Java 2 · Python 2 · C++ 2 | 有序集合 | 时间 O(nlog k)，空间 O(k) |
| C++ 3 | BFS与二分查找 | 时间 O(nlogk)，空间 O(k) |

## 12 · 解法与取舍

先对照 **滑动窗口 + 有序集合** 与 **有序集合**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>滑动窗口 + 有序集合 · 补充实现</summary>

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

</details>

<details>
<summary>有序集合</summary>

完整实现位于本题的 Python 文件。返回处 `return False` 给出了这一版最终取值的位置。

</details>

<details>
<summary>BFS与二分查找</summary>

搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**为什么有些求和题不能直接用滑动窗口？**

<details>
<summary>展开参考思路</summary>

有负数时，缩短窗口反而可能增加总和。例如 [−3,5] 的和只有 2，去掉 −3 后却达到 5。此时要重新检查收缩依据。

</details>

## 14 · 英文回答

> I’ll walk through one step of `containsNearbyAlmostDuplicate` using the Python version. With `i=2, indexDiff=3, nums=[1,2,3,1]`, the condition `i >= indexDiff` evaluates to `False`.

> I update the window as elements enter and leave. The key is to say exactly when to move each boundary and when to record the answer.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [217 存在重复元素](<../../01_数组与哈希/01_查找与计数/LT_0217_数组与哈希_存在重复元素.md>) | 判断是否有重复 |
| [219 存在重复元素 II](<../../01_数组与哈希/01_查找与计数/LT_0219_数组与哈希_存在重复元素_II.md>) | 增加下标距离限制，维护最近出现位置 |
| [2817 限制条件下元素之间的最小绝对差](<../../04_二分查找/01_有序查找与边界/LT_2817_二分查找_限制条件下元素之间的最小绝对差.md>) | 有序集合：要求下标距离至少为 x 的两数之差的最小绝对值。若对每个 i 在 [0,i-x] 中线性扫描，复杂度偏高。有序集合保存已经落后至少 x 的元素，对 nums[i] 查询前驱与后继，即可在对数时间内得到最近点 |
| [1488 避免洪水泛滥](<../../04_二分查找/01_有序查找与边界/LT_1488_二分查找_避免洪水泛滥.md>) | 贪心 + 二分查找：n\le 10^5，同一湖泊第二次下雨前必须抽干，否则洪水。晴天应留给「最近将再次下雨且尚未抽干」的湖，且抽干日必须在上次下雨之后。   有序集合保存晴天下标，哈希表记下每湖上次下雨日。再次下雨时在晴天中二分出第一次晚于该日的空档；没有则失败 |
| [2601 质数减法运算](<../../04_二分查找/01_有序查找与边界/LT_2601_二分查找_质数减法运算.md>) | 预处理质数 + 二分查找：每个位置至多减一次质数，且须使整个数组严格递增。若从左向右贪心，当前值压得过低可能让后续无法衔接；若对每个位置枚举全部质数， n \le 1000 且值域不超过 1000，时间尚可，但需要确定扫描方向 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/contains-duplicate-iii/) · [美国站](https://leetcode.com/problems/contains-duplicate-iii/) · [中文官方正文](https://leetcode.cn/problems/contains-duplicate-iii/solutions/cun-zai-zhong-fu-yuan-su-iii-by-leetcode-bbkt/)

官方正文列出 方法一：滑动窗口 + 有序集合、方法二：桶。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0220.Contains%20Duplicate%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/220.%20Contains%20Duplicate%20III) · [C++3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/contains-duplicate-iii.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 9.05，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

</details>
