# LT_1801_堆与TopK_积压订单中的订单总数

[Java（1 解）](<LT1801NumberOfOrdersInTheBacklog.java>) · [Python（1 解）](<lt1801_number_of_orders_in_the_backlog.py>) · [C++（1 解）](<LT1801NumberOfOrdersInTheBacklog.cpp>)

全局 **#1860 / 2000** · **19.51 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 1801 · 美国站 1801 · Number of Orders in the Backlog · 数组、模拟、堆（优先队列）

## 题意与边界

给你一个二维整数数组 orders ，其中每个 orders[i] = [price i , amount i , orderType i ] 表示有 amount i 笔类型为 orderType i 、价格为 price i 的订单。 

 订单类型 orderType i 可以分为两种： 

 
 0 表示这是一批采购订单 buy 
 1 表示这是一批销售订单 sell 
 

 注意， orders[i] 表示一批共计 amount i 笔的独立订单，这些订单的价格和类型相同。对于所有有效的 i ，由 orders[i] 表示的所有订单提交时间均早于 orders[i+1] 表示的所有订单。 

 存在由未执行订单组成的 积压订单 。积压订单最初是空的。提交订单时，会发生以下情况： 

 
 如果该订单是一笔采购订单 buy ，则可以查看积压订单中价格 最低 的销售订单 sell 。如果该销售订单 sell 的价格 低于或等于 当前采购订单 buy 的价格，则匹配并执行这两笔订单，并将销售订单 sell 从积压订单中删除。否则，采购订单 buy 将会添加到积压订单中。 
 反之亦然，如果该订单是一笔销售订单 sell ，则可以查看积压订单中价格 最高 的采购订单 buy 。如果该采购订单 buy 的价格 高于或等于 当前销售订单 sell 的价格，则匹配并执行这两笔订单，并将采购订单 buy 从积压订单中删除。否则，销售订单 sell 将会添加到积压订单中。 
 

 输入所有订单后，返回积压订单中的 订单总数 。由于数字可能很大，所以需要返回对 10^(9) + 7 取余的结果。

1 <= orders.length <= 10^(5) 
 orders[i].length == 3 
 1 <= price i , amount i <= 10^(9) 
 orderType i 为 0 或 1

输入 `[[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]]` → `6`

输入 `[[[7,1000000000,1],[15,3,0],[5,999999995,0],[5,1,1]]]` → `999999984`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大小根堆） + 模拟 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是 orders 的长度。 |

### 优先队列（大小根堆） + 模拟

每笔订单都可能与当前积压中价格更优的对手盘成交，剩余部分再进入积压。若每次成交都线性扫描全部积压订单，单次匹配可至 $O(n)$，整体为 $O(n^2)$。 $n ≤ 10^5$，无法接受。 采购只要不高于报价的最低卖单，销售只要不低于报价的最高买单。为此分别用小根堆维护卖单、大根堆维护买单，堆顶即当前最优对手价。按输入顺序弹出并扣减数量，未成交部分再入堆，最后统计两堆剩余数量并对 $10^9+7$ 取模。

```python
class Solution:
    def getNumberOfBacklogOrders(self, orders: list[list[int]]) -> int:
        buy, sell = [], []
        for p, a, t in orders:
            if t == 0:
                while a and sell and sell[0][0] <= p:
                    # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    x, y = heappop(sell)
                    if a >= y:
                        a -= y
                    else:
                        heappush(sell, (x, y - a))
                        a = 0
                if a:
                    heappush(buy, (-p, a))
            else:
                while a and buy and -buy[0][0] >= p:
                    x, y = heappop(buy)
                    if a >= y:
                        a -= y
                    else:
                        heappush(buy, (x, y - a))
                        a = 0
                if a:
                    heappush(sell, (p, a))
        mod = 10**9 + 7
        return sum(v[1] for v in buy + sell) % mod
```

## 三语源码与本地验证

Java 类 `LT1801NumberOfOrdersInTheBacklog`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `getNumberOfBacklogOrders`。每种语言的编号与上表一致。

`python3 run.py --id 1801 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2974 最小数字游戏](<LT_2974_堆与TopK_最小数字游戏.md>) | 同一专题。比较「最小数字游戏」的模拟 + 优先队列（小根堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 同一专题。比较「IPO」的贪心 + 优先队列（双堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 同一专题。比较「可以到达的最远建筑」的贪心 + 优先队列（小根堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 同一专题。比较「最大子序列的分数」的排序 + 优先队列（小根堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [2163 删除元素后和的最小差值](<LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 同一专题。比较「删除元素后和的最小差值」的优先队列（大小根堆）+ 前后缀和 + 枚举分割点与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/number-of-orders-in-the-backlog/) · [美国站](https://leetcode.com/problems/number-of-orders-in-the-backlog/) · [中文官方正文](https://leetcode.cn/problems/number-of-orders-in-the-backlog/solutions/ji-ya-ding-dan-zhong-de-ding-dan-zong-sh-6g22/)

官方正文列出 方法一：优先队列模拟。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md)

公司样本命中 Google、Amazon。F 频率 2.91，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。
