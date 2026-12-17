# LT_0123_动态规划_买卖股票的最佳时机_III

[Java（1 解）](<java/LT0123BestTimeToBuyAndSellStockIII.java>) · [Python（1 解）](<python/lt0123_best_time_to_buy_and_sell_stock_iii.py>) · [C++（1 解）](<cpp/LT0123BestTimeToBuyAndSellStockIII.cpp>)

全局 **#0160 / 2000** · **64.36 分** · 困难 · 11_动态规划 / 02_状态机与股票

中国站 123 · 美国站 123 · Best Time to Buy and Sell Stock III · 数组、动态规划

[中国站](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/) · [美国站](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个数组，它的第 i 个元素是一支给定的股票在第 i 天的价格。

设计一个算法来计算你所能获取的最大利润。你最多可以完成 两笔 交易。

注意： 你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。

1 <= prices.length <= 10^(5)
0 <= prices[i] <= 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `prices = [3,3,5,0,0,3,1,4]` | `6` |
| 2 | `prices = [1,2,3,4,5]` | `4` |

价格从 0 涨到 3 时完成第一笔交易，赚 3。随后以 1 买入、4 卖出，再赚 3，总利润为 6。两笔交易在时间上没有重叠。

## 03 · 先想一个直接做法

枚举两笔交易的分界日，在前后两段中各用一次线性扫描求最大单笔利润，再选利润和最大的切分。

## 04 · 找到瓶颈

每换一个分界日都会重扫大部分价格。每天只需保留第一次买入、第一次卖出、第二次买入和第二次卖出后的四个最佳净收益。

## 05 · 推导算法

<details>
<summary>查看推导 · 动态规划</summary>

最多两笔交易，只区分持股和空仓无法表达交易次数的上限。若三维 DP 记下天数、已完成交易次数与是否持有，空间偏大。注意到合法顺序是「买一、卖一、买二、卖二」，四个变量按这个顺序更新：每一天用已经算好的上一阶段利润转移。同一天买了再卖利润为 $0$，不影响最优。

我们定义以下几个变量，其中：

- `f1` 表示第一次买入股票后的最大利润；
- `f2` 表示第一次卖出股票后的最大利润；
- `f3` 表示第二次买入股票后的最大利润；
- `f4` 表示第二次卖出股票后的最大利润。

遍历过程中，直接使用 `f1`, `f2`, `f3`, `f4` 计算，考虑的是在同一天买入和卖出时，收益是 $0$，不会对答案产生影响。

最后返回 `f4` 即可。

**对照 Java 的关键语句**

1. 最多两笔交易，只区分持股和空仓无法表达交易次数的上限。若三维 DP 记下天数、已完成交易次数与是否持有，空间偏大。注意到合法顺序是「买一、卖一、买二、卖二」，四个变量按这个顺序更新：每一天用已经算好的上一阶段利润转移。同一天买了再卖利润为 0，不影响最优。
2. f1 是滚动维护的历史最大值。新候选 -prices[i] 不能改进时保留原值。
3. f3 是滚动维护的历史最大值。新候选 f2 - prices[i] 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `prices = [3,3,5,0,0,3,1,4]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `f1 = max(f1, -price)` | `f1=-3, price=3` | `f1=-3` |
| `f3 = max(f3, f2 - price)` | `f3=-3, f2=0, price=3` | `f3=-3` |
| `f2 = max(f2, f1 + price)` | `f2=0, f1=-3, price=5` | `f2=2` |
| `f4 = max(f4, f3 + price)` | `f4=0, f3=-3, price=5` | `f4=2` |
| `f1 = max(f1, -price)` | `f1=-3, price=0` | `f1=0` |
| `f4 = max(f4, f3 + price)` | `f4=2, f3=2, price=3` | `f4=5` |
| `f2 = max(f2, f1 + price)` | `f2=3, f1=0, price=4` | `f2=4` |
| 返回 `f4` | `prices=[3,3,5,0,0,3,1,4], f4=6` | `6` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

第二次买入时要带上第一笔利润。若第一笔已赚 3，现在花 1 买入，手上净收益仍是 2，所以候选值是 f2 减去今天的价格。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **动态规划**。

最多两笔交易，只区分持股和空仓无法表达交易次数的上限。若三维 DP 记下天数、已完成交易次数与是否持有，空间偏大。注意到合法顺序是「买一、卖一、买二、卖二」，四个变量按这个顺序更新：每一天用已经算好的上一阶段利润转移。同一天买了再卖利润为 0，不影响最优。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 比较可行的状态转移，确定最优值，留意 f1、prices、i
2. 比较可行的状态转移，确定最优值，留意 f2、f1、prices、i
3. 比较可行的状态转移，确定最优值，留意 f3、f2、prices、i

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int maxProfit(int[] prices) {
        int f1 = -prices[0], f2 = 0, f3 = -prices[0], f4 = 0;
        for (int i = 1; i < prices.length; ++i) {
            f1 = /* TODO 1 · 比较可行的状态转移，确定最优值，留意 f1、prices、i */;
            f2 = /* TODO 2 · 比较可行的状态转移，确定最优值，留意 f2、f1、prices、i */;
            f3 = /* TODO 3 · 比较可行的状态转移，确定最优值，留意 f3、f2、prices、i */;
            f4 = Math.max(f4, f3 + prices[i]);
        }
        return f4;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 动态规划</summary>

```java
class Solution {
    public int maxProfit(int[] prices) {
        int f1 = -prices[0], f2 = 0, f3 = -prices[0], f4 = 0;
        for (int i = 1; i < prices.length; ++i) {
            f1 = Math.max(f1, -prices[i]);
            f2 = Math.max(f2, f1 + prices[i]);
            f3 = Math.max(f3, f2 - prices[i]);
            f4 = Math.max(f4, f3 + prices[i]);
        }
        return f4;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0123BestTimeToBuyAndSellStockIII`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.stocks`。题目入口 `maxProfit`。各语言的实现编号见第 11 节。

`python3 run.py --id 123 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 123 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 最多两次交易，跟踪交易次数。

**改错一处会怎样？** 在 Python 解法 1 中，把 `max(f1, -price)` 改为 `min(f1, -price)`，这里需要保留较大的候选值。本地样例 1 的参数为 `[[3,3,5,0,0,3,1,4]]`，修改后得到 `4`，参考结果为 `6`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 动态规划 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>动态规划 · 补充实现</summary>

```python
class Solution:
    def maxProfit(self, prices: list[int]) -> int:
        f1, f2, f3, f4 = -prices[0], 0, -prices[0], 0
        for price in prices[1:]:
            f1 = max(f1, -price)
            f2 = max(f2, f1 + price)
            f3 = max(f3, f2 - price)
            f4 = max(f4, f3 + price)
        return f4
```

</details>

## 13 · 面试追问

**题目允许少做交易，为什么最后返回第二次卖出的状态也可以？**

<details>
<summary>展开参考思路</summary>

卖出状态的初值为 0，可以选择一直不交易。没有手续费时，同价买卖带来的利润为 0，所以一次有效交易也能由这组状态表示。

</details>

## 14 · 英文回答

> I track the best cash balance after each of four actions, from the first buy to the second sale. On each day I either keep the previous balance or perform the next action at today's price.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [122 买卖股票的最佳时机 II](<LT_0122_动态规划_买卖股票的最佳时机_II.md>) | 允许多次交易，可累加正收益或持有状态 DP |
| [188 买卖股票的最佳时机 IV](<LT_0188_动态规划_买卖股票的最佳时机_IV.md>) | 推广到 K 次，K 足够大时退化无限次 |
| [121 买卖股票的最佳时机](<LT_0121_动态规划_买卖股票的最佳时机.md>) | 最多一次交易，维护历史最低价 |
| [714 买卖股票的最佳时机含手续费](<LT_0714_动态规划_买卖股票的最佳时机含手续费.md>) | 卖出时增加手续费约束 |
| [309 买卖股票的最佳时机含冷冻期](<LT_0309_动态规划_买卖股票的最佳时机含冷冻期.md>) | 卖出后有冷冻期，前一日卖出不能立即再买 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/) · [美国站](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) · [中文官方正文](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/solutions/mai-mai-gu-piao-de-zui-jia-shi-ji-iii-by-wrnt/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0123.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20III/README.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 23.91，B 覆盖 12.45，C 官方清单 14.0，T 迁移 12.0，E 学习成本 2.0。

</details>
