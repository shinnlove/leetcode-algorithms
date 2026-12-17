# LT_1801_堆与TopK_积压订单中的订单总数

[Java（1 解）](<java/LT1801NumberOfOrdersInTheBacklog.java>) · [Python（1 解）](<python/lt1801_number_of_orders_in_the_backlog.py>) · [C++（1 解）](<cpp/LT1801NumberOfOrdersInTheBacklog.cpp>)

全局 **#1860 / 2000** · **19.51 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 1801 · 美国站 1801 · Number of Orders in the Backlog · 数组、模拟、堆（优先队列）

[中国站](https://leetcode.cn/problems/number-of-orders-in-the-backlog/) · [美国站](https://leetcode.com/problems/number-of-orders-in-the-backlog/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `orders = [[10,5,0],[15,2,1],[25,1,1],[30,4,0]]` | `6` |
| 2 | `orders = [[7,1000000000,1],[15,3,0],[5,999999995,0],[5,1,1]]` | `999999984` |

采购只要不高于报价的最低卖单，销售只要不低于报价的最高买单。

## 03 · 先想一个直接做法

每笔订单都可能与当前积压中价格更优的对手盘成交，剩余部分再进入积压。若每次成交都线性扫描全部积压订单，单次匹配可至 $O(n)$，整体为 $O(n^2)$。

## 04 · 找到瓶颈

$n ≤ 10^5$，无法接受。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（大小根堆） + 模拟</summary>

每笔订单都可能与当前积压中价格更优的对手盘成交，剩余部分再进入积压。若每次成交都线性扫描全部积压订单，单次匹配可至 $O(n)$，整体为 $O(n^2)$。 $n ≤ 10^5$，无法接受。 采购只要不高于报价的最低卖单，销售只要不低于报价的最高买单。为此分别用小根堆维护卖单、大根堆维护买单，堆顶即当前最优对手价。按输入顺序弹出并扣减数量，未成交部分再入堆，最后统计两堆剩余数量并对 $10^9+7$ 取模。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 p 的变化（节选）  10 → 15 → 25 → 30。
2. 本轮对 ans 的贡献是 buy.poll()[1]。手推时保留累加前后的两个值，检查是否多算了一次。
3. 本轮对 ans 的贡献是 sell.poll()[1]。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `orders = [[10,5,0],[15,2,1],[25,1,1],[30,4,0]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `heappush(buy, (-p, a))` | `buy=[], p=10, a=5` | `buy=[(-10,5)]` |
| `heappush(sell, (p, a))` | `sell=[], p=15, a=2` | `sell=[(15,2)]` |
| 判断 `t == 0` | `t=0, orders=[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]` | `True` |
| `x, y = heappop(sell)` | `sell=[(15,2),(25,1)]` | `x=15, y=2` |
| 判断 `a >= y` | `a=4, y=2` | `True` |
| `a -= y` | `a=4, y=2` | `a=2` |
| `a -= y` | `a=2, y=1` | `a=1` |
| 返回 `sum((v[1] for v in buy + sell)) % mod` | `buy=[(-30,1),(-10,5)], sell=[], mod=1000000007` | `6` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

为此分别用小根堆维护卖单、大根堆维护买单，堆顶即当前最优对手价。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（大小根堆） + 模拟**。

样例 1 中，观察本行执行后 p 的变化（节选）  10 → 15 → 25 → 30。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. a、sell、p 满足什么条件时还有元素可处理？
2. a、y 如何比较？注意等号归哪一侧
3. 向 sell 放入下一个候选，考虑 x、y、a
4. a 如何比较？注意等号归哪一侧

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int getNumberOfBacklogOrders(int[][] orders) {
        PriorityQueue<int[]> buy = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        PriorityQueue<int[]> sell = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (var e : orders) {
            int p = e[0], a = e[1], t = e[2];
            if (t == 0) {
                while (/* TODO 1 · a、sell、p 满足什么条件时还有元素可处理？ */) {
                    var q = sell.poll();
                    int x = q[0], y = q[1];
                    if (/* TODO 2 · a、y 如何比较？注意等号归哪一侧 */) {
                        a -= y;
                    } else {
                        /* TODO 3 · 向 sell 放入下一个候选，考虑 x、y、a */;
                        a = 0;
                    }
                }
                if (/* TODO 4 · a 如何比较？注意等号归哪一侧 */) {
                    buy.offer(new int[] {p, a});
                }
            } else {
                while (/* TODO 5 · a、buy、p 满足什么条件时还有元素可处理？ */) {
                    var q = buy.poll();
                    int x = q[0], y = q[1];
                    if (a >= y) {
                        a -= y;
                    } else {
                        buy.offer(new int[] {x, y - a});
                        a = 0;
                    }
                }
                if (a > 0) {
                    sell.offer(new int[] {p, a});
                }
            }
        }
        long ans = 0;
        final int mod = (int) 1e9 + 7;
        while (!buy.isEmpty()) {
            ans += /* TODO 6 · 从 buy 获取候选，判断是否同时移除 */;
        }
        while (!sell.isEmpty()) {
            ans += /* TODO 7 · 从 sell 获取候选，判断是否同时移除 */;
        }
        return /* TODO 8 · 用 ans、mod 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（大小根堆） + 模拟</summary>

```java
class Solution {
    public int getNumberOfBacklogOrders(int[][] orders) {
        PriorityQueue<int[]> buy = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        PriorityQueue<int[]> sell = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (var e : orders) {
            int p = e[0], a = e[1], t = e[2];
            if (t == 0) {
                while (a > 0 && !sell.isEmpty() && sell.peek()[0] <= p) {
                    var q = sell.poll();
                    int x = q[0], y = q[1];
                    if (a >= y) {
                        a -= y;
                    } else {
                        sell.offer(new int[] {x, y - a});
                        a = 0;
                    }
                }
                if (a > 0) {
                    buy.offer(new int[] {p, a});
                }
            } else {
                while (a > 0 && !buy.isEmpty() && buy.peek()[0] >= p) {
                    var q = buy.poll();
                    int x = q[0], y = q[1];
                    if (a >= y) {
                        a -= y;
                    } else {
                        buy.offer(new int[] {x, y - a});
                        a = 0;
                    }
                }
                if (a > 0) {
                    sell.offer(new int[] {p, a});
                }
            }
        }
        long ans = 0;
        final int mod = (int) 1e9 + 7;
        while (!buy.isEmpty()) {
            ans += buy.poll()[1];
        }
        while (!sell.isEmpty()) {
            ans += sell.poll()[1];
        }
        return (int) (ans % mod);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1801NumberOfOrdersInTheBacklog`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `getNumberOfBacklogOrders`。各语言的实现编号见第 11 节。

`python3 run.py --id 1801 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1801 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `t == 0`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　需要资金 10 的高收益项目在本金只有 3 时还不能选。不要让尚未满足条件的候选挡住当前可执行的选择。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大小根堆） + 模拟 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是 orders 的长度。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>优先队列（大小根堆） + 模拟 · 补充实现</summary>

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

</details>

## 13 · 面试追问

**用堆快速找到局部最优，能证明最终全局最优吗？**

<details>
<summary>展开参考思路</summary>

堆只实现取候选的规则。还要说明局部选择可以替代某个最优解的选择，并保持剩余部分可行。

</details>

## 14 · 英文回答

> I’ll walk through one step of `getNumberOfBacklogOrders` using the Python version. With `t=0, orders=[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]`, the condition `t == 0` evaluates to `True`.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2974 最小数字游戏](<LT_2974_堆与TopK_最小数字游戏.md>) | 同一专题。比较「最小数字游戏」的模拟 + 优先队列（小根堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 同一专题。比较「IPO」的贪心 + 优先队列（双堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 同一专题。比较「可以到达的最远建筑」的贪心 + 优先队列（小根堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [2542 最大子序列的分数](<LT_2542_堆与TopK_最大子序列的分数.md>) | 同一专题。比较「最大子序列的分数」的排序 + 优先队列（小根堆）与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |
| [2163 删除元素后和的最小差值](<LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 同一专题。比较「删除元素后和的最小差值」的优先队列（大小根堆）+ 前后缀和 + 枚举分割点与本题的优先队列（大小根堆） + 模拟各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/number-of-orders-in-the-backlog/) · [美国站](https://leetcode.com/problems/number-of-orders-in-the-backlog/) · [中文官方正文](https://leetcode.cn/problems/number-of-orders-in-the-backlog/solutions/ji-ya-ding-dan-zhong-de-ding-dan-zong-sh-6g22/)

官方正文列出 方法一：优先队列模拟。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md)

公司样本命中 Google、Amazon。F 频率 2.91，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>
