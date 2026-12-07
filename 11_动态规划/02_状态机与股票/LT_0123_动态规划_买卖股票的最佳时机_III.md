# LT_0123_动态规划_买卖股票的最佳时机_III

[Java（1 解）](<LT0123BestTimeToBuyAndSellStockIII.java>) · [Python（1 解）](<lt0123_best_time_to_buy_and_sell_stock_iii.py>) · [C++（1 解）](<LT0123BestTimeToBuyAndSellStockIII.cpp>)

全局 **#0160 / 2000** · **64.36 分** · 困难 · 11_动态规划 / 02_状态机与股票

中国站 123 · 美国站 123 · Best Time to Buy and Sell Stock III · 数组、动态规划

## 题意与边界

给定一个数组，它的第 i 个元素是一支给定的股票在第 i 天的价格。 

 设计一个算法来计算你所能获取的最大利润。你最多可以完成 两笔 交易。 

 注意： 你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。

1 <= prices.length <= 10^(5) 
 0 <= prices[i] <= 10^(5)

输入 `[[3,3,5,0,0,3,1,4]]` → `6`

输入 `[[1,2,3,4,5]]` → `4`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 动态规划 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。 |

### 动态规划

最多两笔交易，方法二那种「无限次」状态不够用。若三维 DP 记下天数、已完成交易次数与是否持有，空间偏大。注意到合法顺序是「买一、卖一、买二、卖二」，四个变量按这个顺序更新：每一天用已经算好的上一阶段利润转移。同一天买了再卖利润为 $0$，不影响最优。

我们定义以下几个变量，其中：

- `f1` 表示第一次买入股票后的最大利润；
- `f2` 表示第一次卖出股票后的最大利润；
- `f3` 表示第二次买入股票后的最大利润；
- `f4` 表示第二次卖出股票后的最大利润。

遍历过程中，直接使用 `f1`, `f2`, `f3`, `f4` 计算，考虑的是在同一天买入和卖出时，收益是 $0$，不会对答案产生影响。

最后返回 `f4` 即可。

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

## 手写时容易漏掉

- 最多两次交易，跟踪交易次数。

## 三语源码与本地验证

Java 类 `LT0123BestTimeToBuyAndSellStockIII`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.stocks`。题目入口 `maxProfit`。每种语言的编号与上表一致。

`python3 run.py --id 123 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [122 买卖股票的最佳时机 II](<LT_0122_动态规划_买卖股票的最佳时机_II.md>) | 允许多次交易，可累加正收益或持有状态 DP |
| [188 买卖股票的最佳时机 IV](<LT_0188_动态规划_买卖股票的最佳时机_IV.md>) | 推广到 K 次，K 足够大时退化无限次 |
| [121 买卖股票的最佳时机](<LT_0121_动态规划_买卖股票的最佳时机.md>) | 最多一次交易，维护历史最低价 |
| [714 买卖股票的最佳时机含手续费](<LT_0714_动态规划_买卖股票的最佳时机含手续费.md>) | 卖出时增加手续费约束 |
| [309 买卖股票的最佳时机含冷冻期](<LT_0309_动态规划_买卖股票的最佳时机含冷冻期.md>) | 卖出后有冷冻期，前一日卖出不能立即再买 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/) · [美国站](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) · [中文官方正文](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iii/solutions/mai-mai-gu-piao-de-zui-jia-shi-ji-iii-by-wrnt/)

官方正文列出 方法一：动态规划。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0123.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20III/README.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 23.91，B 覆盖 12.45，C 官方清单 14.0，T 迁移 12.0，E 学习成本 2.0。
