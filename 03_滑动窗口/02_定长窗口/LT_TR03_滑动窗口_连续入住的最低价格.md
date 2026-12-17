# LT_TR03_滑动窗口_连续入住的最低价格

[Java](<java/LTTR03CheapestStay.java>) · [Python](<python/lt_tr03_cheapest_stay.py>) · [C++](<cpp/LTTR03CheapestStay.cpp>)

**TR03** · Traveloka 模拟题 · 建议 25 分钟 · 03_滑动窗口 / 02_定长窗口

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> A guest can choose any check-in day but needs to stay for a fixed number of consecutive nights. Given the nightly prices in cents, find the cheapest stay. Return the check-in day and the total price. If several stays cost the same, choose the earliest one.

你有一张按日期排列的酒店房价日历。客人想住 `nights` 晚，可以自由选择入住日期。假设每天都有房，价格已含税。你要找出**总价最低的连续一段**。如果有多段同价，优先选入住日期最早的那段。

```java
public static long[] cheapestStay(int[] prices, int nights)
```

- `prices` 非空引用，长度 `n` 满足 `0 ≤ n ≤ 100000`。每天的价格为整数，单位为分，范围是 `0 ≤ prices[i] ≤ 10^9`。价格为零表示免费。
- 从第 0 天开始编号。若第 `s` 天入住，住 `k` 晚，第 `s + k` 天退房，要支付第 `s` 天到第 `s + k - 1` 天的费用。
- 返回 `[最早的最低价入住日, 最低总价（分）]`。当 `nights <= 0` 或 `nights > n` 时返回 `[-1, -1]`。输入数组允许长度为 0。

## 02 · 样例拆解

| prices（分） | nights | 输出 | 为什么 |
|---|---:|---|---|
| `[15000,11000,9000,13000,9000,9000,18000]` | 3 | `[2,31000]` | 第 2 天和第 3 天入住都是 31000 分，取第 2 天 |
| `[100,800,100]` | 2 | `[0,900]` | 两个 100 分的夜晚隔了一天，不能拼成一次连住 |
| `[800,0,0,400]` | 1 | `[1,0]` | 第 1 天最早免费 |
| `[400,300,200]` | 3 | `[0,900]` | 只有一个完整的入住区间 |
| `[700,800]` | 3 | `[-1,-1]` | 日历长度不足 |
| `[]` | 1 | `[-1,-1]` | 没有可选的日期 |

先试着把第一行的五个候选总价都写下来。第二个总价中有哪两笔钱，刚刚在第一个总价里加过了？

## 03 · 先想一个直接做法

从第 0 天开始，枚举所有可以住满 `k = nights` 晚的入住日。每次重新累加这 `k` 笔价格，保存总价最低的一组入住日和价格。同价时保留较早的入住日。

以 `[100,800,100]` 为例，住两晚只能比较前两晚和后两晚。两组都是 900 分，因此返回 `[0,900]`。

## 04 · 找到瓶颈

若客人住 30 晚，入住日往后挪一天，共同的 29 晚又要加一遍。假设一共 10 万晚，要连续住 5 万晚，逐段重算约需 25 亿次加法。两个相邻区间只有首尾两笔价格发生了变化。

## 05 · 推导算法

<details>
<summary>查看推导 · 定长滑动窗口</summary>

用 `window` 保存当前连续 `k` 晚的总价。先算第一个区间 `[0, k)`。之后令 `right` 表示新加入的那一晚，每次只改动两笔钱。

```text
移出的夜晚 = right - k
新的总价   = 原来的总价 - prices[right - k] + prices[right]
新的入住日 = right - k + 1
```

一个常见疑问是，为什么移出时不加 1，算入住日时却要加 1？被移出的那一晚原本是第一晚，它的下一天才是新客人入住的日期。

把第一个完整窗口作为当前最佳方案。每次移动后，仅当新总价严格更低时同时更新 `bestDay` 和 `minCost`。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

沿用第一组输入，住 3 晚。表里的区间均包含入住日、排除退房日，金额单位为分。

| 入住区间 | 移出 | 加入 | 当前总价 | 目前最优的 [日期, 总价] |
|---|---:|---:|---:|---|
| `[0,3)` | — | 前三晚 | 35000 | `[0,35000]` |
| `[1,4)` | 15000 | 13000 | 33000 | `[1,33000]` |
| `[2,5)` | 11000 | 9000 | 31000 | `[2,31000]` |
| `[3,6)` | 9000 | 9000 | 31000 | `[2,31000]`，同价保留原日期 |
| `[4,7)` | 13000 | 18000 | 36000 | `[2,31000]` |

第 2 天入住、第 5 天退房，支付第 2、3、4 晚的费用，恰好为 `9000 + 13000 + 9000 = 31000` 分。

**为什么不会漏解？** 第一次已经比较了从第 0 天开始的区间。每次移动都恰好去掉最左一晚、补上最右一晚，因此 `window` 始终是当前连续三晚的准确总价。最后一次涵盖从第 `n - k` 天开始的区间。所有合法入住日都比较了一次，遇到同价保留旧答案，最终得到最早的最低价入住日。

</details>

## 07 · 分级提示

<details>
<summary>提示 1 · 从哪些日期可以入住？</summary>

一共 `n` 晚，客人要住 `k` 晚，最晚的入住日是 `n - k`。因此一共有 `n - k + 1` 个候选区间，包括从第 0 天开始的那个。

</details>

<details>
<summary>提示 2 · 入住日推迟一天，总价怎样变化？</summary>

从第 0 天入住改到第 1 天入住，原来的第一晚被去掉，末尾增加一晚。以三晚为例，先从旧总价里减掉 `prices[0]`，再加上 `prices[3]`，中间两晚都保留。

</details>

<details>
<summary>提示 3 · 如何自然保留最早日期？</summary>

按入住日从早到晚遍历。先用第一个完整区间初始化答案。之后只有新总价严格小于历史最低价时，才同时更新日期和总价。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将此片段放入类中，按 TODO 补齐方法体。

```java
public static long[] cheapestStay(int[] prices, int nights) {
    // TODO 先处理无法组成完整窗口的输入。
    long window = 0L;
    // TODO 计算第一个窗口的总价。
    int bestDay = 0;
    long minCost = window;
    for (int right = nights; right < prices.length; right++) {
        // TODO 移出一晚、加入一晚，保持窗口长度不变。
        // TODO 比较总价并更新最优记录，同价时保留较早的日期。
    }
    return new long[]{bestDay, minCost};
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
import java.util.Arrays;

public class LTTR03CheapestStay {
    public static long[] cheapestStay(int[] prices, int nights) {
        // 1. 先排除无法形成完整入住区间的请求，避免初始化时越界。
        if (nights <= 0 || nights > prices.length) {
            return new long[]{-1, -1};
        }

        // 2. 第一个窗口覆盖 [0, nights)。总价可能达到 10^14 分。
        long window = 0L;
        for (int day = 0; day < nights; day++) {
            window += prices[day];
        }
        int bestDay = 0;
        long minCost = window;

        // 3. right 是新加入的一晚，移出旧窗口的第一晚，保留重叠部分。
        for (int right = nights; right < prices.length; right++) {
            window -= prices[right - nights];
            window += prices[right];

            // 4. 从早到晚枚举，只在严格更便宜时更新，同价就能保留最早日期。
            if (window < minCost) {
                minCost = window;
                bestDay = right - nights + 1;
            }
        }
        return new long[]{bestDay, minCost};
    }

    private static void check(int[] prices, int nights, long day, long cost) {
        long[] actual = cheapestStay(prices, nights);
        long[] expected = {day, cost};
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError("期望 " + Arrays.toString(expected)
                    + "，实际 " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        int[] sample = {15000, 11000, 9000, 13000, 9000, 9000, 18000};
        check(sample, 3, 2, 31000);
        check(new int[]{100, 800, 100}, 2, 0, 900);
        check(new int[]{800, 0, 0, 400}, 1, 1, 0);
        check(new int[]{400, 300, 200}, 3, 0, 900);
        check(new int[]{400, 300, 200}, 2, 1, 500);
        check(new int[]{700, 800}, 3, -1, -1);
        check(new int[]{}, 1, -1, -1);
        check(sample, 0, -1, -1);
        check(sample, -1, -1, -1);
        int[] large = new int[100_000];
        Arrays.fill(large, 1_000_000_000);
        check(large, 100_000, 0, 100_000_000_000_000L);
        System.out.println("全部测试通过，示例结果为 " + Arrays.toString(cheapestStay(sample, 3)));
    }
}
```

</details>

## 10 · 易错点与反例

- **总价会超出 int 范围。** 最多可能累加到 `10^5 × 10^9 = 10^14` 分。Java 从第一笔开始就用 `long` 累加，C++ 使用 `long long`。
- **不要按价格排序。** 排序会破坏时间顺序，相邻的低价未必对应连续日期。
- **先检查晚数，再构造窗口。** 当 `k == n` 时，初始窗口就是唯一答案。若只在循环内记录结果，这种输入就会出错。
- **同价时不能覆盖。** 把 `<` 写成 `<=` 会选中最晚的最低价入住日。

**反例。** 输入 `[400,300,200]`，住 2 晚，正确答案为 `[1,500]`。只要漏掉最后一个合法窗口，就会误答 `[0,700]`。

## 11 · 复杂度分析

设 `n` 为日历长度，`k` 为合法的入住晚数。

| 方法 | 时间复杂度 | 额外空间 |
|---|---|---|
| 逐段重算 | `O((n - k + 1) × k)` | `O(1)` |
| 固定长度滑动窗口 | `O(n)` | `O(1)` |

## 12 · 解法与取舍

如果只找一种入住长度的最低总价，固定窗口只要保存当前总价和历史最优结果。若常常需要回答“从第 `l` 天住到第 `r` 天多少钱”，可先构建前缀和 `prefix`，令 `prefix[i]` 表示前 `i` 晚的总价。

单次指定区间 `[l,r)` 的总价可用 `prefix[r] - prefix[l]` 在 `O(1)` 时间内得到，代价是 `O(n)` 的预处理时间和额外空间。若仍需在所有入住日中找最便宜的一段，前缀和方案也要遍历所有候选。

## 13 · 面试追问

**问／Question**　如果酒店还提供每日余房量，只有每天至少剩一间房的区间才可以选，怎样继续做到线性时间？

> What if some nights are sold out? Can you still find the cheapest available stay in linear time?

**答**　除了总价，再维护当前窗口里售罄的晚数。移出一个售罄日就减一，加入一个售罄日就加一。只有这个计数为零时，才把当前区间纳入比较。初始窗口也要检查，所有窗口都不可用时返回 `[-1,-1]`。时间仍为 `O(n)`，额外空间为 `O(1)`。

## 14 · 英文回答

> I compute the cost of the first valid stay. As I move the check-in date forward by one day, I subtract the price of the night that just left the window and add the price of the new night. I update the best date only when the cost strictly decreases, so ties go to the earliest date. This takes linear time and constant extra space.

**How would you handle sold-out nights?**

> I’d keep a count of sold-out nights alongside the running total. I’d update both as the window moves and compare prices only when that count is zero. If no window is valid, I’d return the failure pair.

## 15 · 关联练习

643 求最大均值。这里用 64 位累计最低总价，并保留同价时最早的入住日。

[643 子数组最大平均数 I](<LT_0643_滑动窗口_子数组最大平均数_I.md>) · [TR07 酒店价格异常检测](<LT_TR07_滑动窗口_酒店价格异常检测.md>)
