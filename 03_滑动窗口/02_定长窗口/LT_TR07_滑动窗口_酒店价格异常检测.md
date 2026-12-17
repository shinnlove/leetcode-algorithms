# LT_TR07_滑动窗口_酒店价格异常检测

[Java](<java/LTTR07PriceAnomalies.java>) · [Python](<python/lt_tr07_price_anomalies.py>) · [C++](<cpp/LTTR07PriceAnomalies.cpp>)

**TR07** · Traveloka 模拟题 · 建议 35 分钟 · 03_滑动窗口 / 02_定长窗口

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> You’re monitoring the daily price of a hotel room. For each day with at least k previous days of history, compare that day’s price with the average over the previous k days. Flag the day if its price is more than 20% above or below that average. Return the zero-based indices of all flagged days in ascending order.

给你同一家酒店、同一房型按日期排列的价格数组 `prices`，单位为分。对每个下标 `i`，只用它**之前的 k 天**作比较基准。若今天价格低于基准的 80%，或高于基准的 120%，记录这个下标。最终返回按时间升序排列的下标列表。

```java
public static List<Integer> detectPriceAnomalies(int[] prices, int k)
```

- `0 ≤ n = prices.length ≤ 100000`，`1 ≤ prices[i] ≤ 1000000000`，`k ≥ 1`。
- 第一个可判断的下标是 `k`。若 `n ≤ k`，返回空列表。
- 当前价格不参与自己的基准。即使今天被标记异常，明天计算历史平均值时仍要保留它。
- 恰好低 20% 或高 20% 都算正常。比如历史均价为 1000 分，800 和 1200 都正常，799 和 1201 异常。

## 02 · 样例拆解

```text
prices = [1000, 1000, 1000, 1200, 800, 700, 1100, 1040]
k = 3
输出 [4, 5, 6]
```

下标 0、1、2 用于建立第一段历史。到下标 3 才第一次判断价格。

| 输入 prices | k | 异常日下标 | 观察重点 |
|---|---:|---|---|
| `[1000,800]` | 1 | `[]` | 低 20% 正好在下界 |
| `[1000,1200]` | 1 | `[]` | 高 20% 正好在上界 |
| `[1000,799,959,1000]` | 1 | `[1,2]` | 第二次判断用 799 作基准，959 大于 958.8 |
| `[500,600]` | 2 | `[]` | 有两天历史，却没有第三天可供检测 |

## 03 · 先想一个直接做法

对每个 `i ≥ k`，循环累加之前 k 天的价格，再判断当天是否异常。这样做简单，适合当作小样本的核对方法。先把计算基准和判断阈值写成两个步骤，这样即使日后更换阈值，也能沿用求和部分。

## 04 · 找到瓶颈

若有 100000 天，窗口为 50000 天，就要做约 25 亿次加法。

比较主样例下标 3 和 4 用到的历史。两段分别覆盖 `[0,3)` 与 `[1,4)`，中间两天的价格一分没变。窗口每向右移动一天，只需删除最早的一笔，再加上新的一笔。

## 05 · 推导算法

设前 k 天的价格总和为 `S`，当前价格为 `p`，平均值为 `S / k`。先解决怎样准确比较，再解决怎样更新 S。

| 条件 | 直接按定义比较 | 两边同乘 5k 后，在 Java 中精确比较 |
| --- | --- | --- |
| 价格过低 | p < (4 / 5) × (S / k) | `5L * k * p < 4L * S` |
| 价格过高 | p > (6 / 5) × (S / k) | `5L * k * p > 6L * S` |

因为 `k ≥ 1`，乘上 `5k` 不改变不等号方向。两条判断用逻辑或连接。以历史价格 2、3 分为例，均价为 2.5 分，今天若为 3 分，恰好达到上界。若先做整数除法，会得到错误的均价 2 分，进而误报。用整数乘法则能看出 `5 × 2 × 3 = 6 × 5 = 30`，没有越界。

1. 将 `prices[0]` 到 `prices[k - 1]` 加入 `sum`，得到第一次比较用的历史总和。
2. 从 `i = k` 起，判断 `5L * k * prices[i]` 是否在闭区间 `[4L * sum, 6L * sum]` 之外。若越界，记录 `i`。
3. 从 `sum` 减去 `prices[i - k]`，加上 `prices[i]`。继续判断下一天。

**每次开始判断下标 i 时，sum 恰好等于区间 [i − k, i) 内的价格总和。** 首次判断时，下标为 k，初始化已把前 k 个值加好。若今天的总和正确，移除下标 `i - k` 并加入下标 `i` 后，剩下的就是 `[i + 1 - k, i + 1)`，恰好供下一轮使用。所有拥有完整历史的日期都被检查一次，使用严格不等号可以排除两个边界，按下标递增遍历即可保证结果有序。

## 06 · 手动推演

主样例使用 `k = 3`。下表中的正常区间包含两端，带省略号的数仅用于展示，判断时不做取整。

| 下标 i | 之前 3 天的价格 | 历史总和 | 正常价格区间 | 今天价格 | 判断 |
| ---: | --- | ---: | --- | ---: | --- |
| 3 | 1000、1000、1000 | 3000 | [800, 1200] | 1200 | 恰好高 20%，正常 |
| 4 | 1000、1000、1200 | 3200 | [853.33…, 1280] | 800 | 过低 |
| 5 | 1000、1200、800 | 3000 | [800, 1200] | 700 | 过低 |
| 6 | 1200、800、700 | 2700 | [720, 1080] | 1100 | 过高 |
| 7 | 800、700、1100 | 2600 | [693.33…, 1040] | 1040 | 恰好高 20%，正常 |

注意下标 4。虽然 800 在前一天恰好属于正常值，今天的基准已经改变。历史总和从 3000 变成了 `3000 - 1000 + 1200 = 3200`，此时 800 已经低于新的下界。

## 07 · 分级提示

<details>
<summary>提示 1 · 哪一天可以开始判断？</summary>

假设 `k = 3`，先数出三天历史，分别是下标 0、1、2。第一个能拿来比较的下标是 3。推广到下标 i，应当取从 `i - k` 到 `i - 1` 的 k 个价格。

</details>

<details>
<summary>提示 2 · 日期前进一天，什么时候更新历史？</summary>

比较 `[1000, 1000, 1000]` 和下一组 `[1000, 1000, 1200]`。两个窗口共享中间的两天。只需要从总和中减去离开的价格，加上新进入的价格。

先判断今天，随后移除 `prices[i - k]` 并加入 `prices[i]`。如果先加入今天，异常值就会改变用来判断它的基准。

</details>

<details>
<summary>提示 3 · 如何避免小数和四舍五入？</summary>

将 80% 和 120% 分别写为 4/5 和 6/5。设历史总和为 S，把不等式两边同时乘以正数 5k，便能直接比较三个整数。Java 中记得在第一个乘数后加 L。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将此片段放入类中，按 TODO 补齐方法体。文件顶部可加 `import java.util.*;`。

```java
public static List<Integer> detectPriceAnomalies(int[] prices, int k) {
    List<Integer> result = new ArrayList<>();
    // TODO 处理历史不足的情况，初始化前 k 天的总价。
    long sum = 0L;
    for (int i = k; i < prices.length; i++) {
        // TODO 仅用 [i-k, i) 判断今天是否严格越界，避免整数除法截断。
        // TODO 记录异常下标，再更新明天的历史窗口，异常日也要纳入。
    }
    return result;
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
import java.util.ArrayList;
import java.util.List;

public class LTTR07PriceAnomalies {
    public static List<Integer> detectPriceAnomalies(int[] prices, int k) {
        List<Integer> result = new ArrayList<>();
        // 今天之前要有完整的 k 天，长度恰好为 k 时也无法判断。
        if (prices.length <= k) {
            return result;
        }

        // 第一个可以判断的下标是 k，历史窗口是 [0, k)。
        long sum = 0L;
        for (int i = 0; i < k; i++) {
            sum += prices[i];
        }

        for (int i = k; i < prices.length; i++) {
            // 此刻 sum 只含下标 [i-k, i) 的价格。先比较，避免今天影响基准。
            // 两边乘以 5k 去掉分母。从第一个乘数起就用 long，防止 int 溢出。
            long scaledPrice = 5L * k * prices[i];
            if (scaledPrice < 4L * sum || scaledPrice > 6L * sum) {
                result.add(i);  // 只收严格越界的下标，恰好相差 20% 不计。
            }

            // 先移出最早一天，再加入今天。即使今天异常，明天仍要用它。
            sum -= prices[i - k];
            sum += prices[i];
        }
        return result;
    }

    private static void check(int[] prices, int k, List<Integer> expected) {
        List<Integer> actual = detectPriceAnomalies(prices, k);
        if (!expected.equals(actual)) {
            throw new AssertionError("expected=" + expected + ", actual=" + actual);
        }
    }

    public static void main(String[] args) {
        int[] sample = {1000, 1000, 1000, 1200, 800, 700, 1100, 1040};
        check(sample, 3, List.of(4, 5, 6));
        check(new int[]{1000, 800}, 1, List.of());
        check(new int[]{1000, 1200}, 1, List.of());
        check(new int[]{1000, 799, 959, 1000}, 1, List.of(1, 2));
        check(new int[]{2, 3, 2, 3, 4}, 2, List.of(4));
        check(new int[]{500, 600}, 2, List.of());
        check(new int[]{500}, 3, List.of());
        check(new int[]{}, 1, List.of());
        check(new int[]{1_000_000_000, 1_000_000_000, 800_000_000, 700_000_000},
                2, List.of(3));
        int[] large = new int[100_000];
        java.util.Arrays.fill(large, 1_000_000_000);
        large[99_999] = 799_999_999;
        check(large, 99_999, List.of(99_999));
        System.out.println("Sample: " + detectPriceAnomalies(sample, 3));
        System.out.println("TR07: 10 tests passed.");
    }
}
```

</details>

## 10 · 易错点与反例

- 不能用 `<=` 或 `>=`。上界与下界都是正常价格，尤其要试一组恰好低 20% 的输入。
- 处理异常日也要更新窗口。若记录异常后直接 `continue`，下一轮就会拿到过期的历史价格。
- `long x = 5 * k * prices[i]` 仍可能先发生整数溢出。应写成 `5L * k * prices[i]`。历史总和最多约 10¹⁴，比较中的乘积最多约 6 × 10¹⁴，64 位有符号整数足够。
- 返回的是下标。样例中的 800、700、1100 三个价格对应的答案为 `[4, 5, 6]`。
- 检测之前就加入当天价格会漏报。例如 `prices=[1000,1500]`、`k=1`，正确结果为 `[1]`。若先更新窗口，1500 和它自己比较，永远不会异常。

## 11 · 复杂度分析

设 `n` 为价格数组长度，`k` 为历史窗口长度。

| 方法 | 时间复杂度，n > k | 额外空间，不计输出 |
| --- | --- | --- |
| 每天重新求和 | O((n − k) × k) | O(1) |
| 滑动窗口 | O(n) | O(1) |

若 `n ≤ k` 可直接返回。若检测出 r 个异常日，结果列表占 O(r) 空间。能用常数额外空间的前提是输入数组可回看。

## 12 · 解法与取舍

价格按天顺序处理时，滚动总和只需一个变量。如果同一份日历还要支持很多任意区间的均价查询，可以额外建立前缀和数组。令 `prefix[t]` 表示前 `t` 天总价，那么第 `i` 天的基准总和就是 `prefix[i] - prefix[i - k]`。预处理占用 `O(n)` 时间和空间，每次区间查询耗时 `O(1)`。

**与预订量异常检测的区别**

| 项目 | 本题 TR07 | 预订量预警 BK001 |
| --- | --- | --- |
| 原始输入 | 已有每天的价格 | 预订区间 `[checkIn, checkOut)` |
| 比较对象 | 当天价格 | 当天有效预订量，需先从区间计算出来 |
| 历史窗口 | 之前 k 天 | 之前 7 天 |
| 标记条件 | 严格低于 80% 或严格高于 120% | 仅严格低于 80% |
| 检查范围 | 下标 k 至 n − 1 | 第 7 天至最大退房日，含最后一天 |

两题都需要维护历史总和。本题的数组已经是每日数据，可以直接在价格上滑动窗口。

## 13 · 面试追问

**价格从实时数据流送来，无法访问旧数组，应该如何更新窗口？**

> What if we receive one price at a time and can’t look back at the input?
>
> I’d keep the last k prices in a queue and maintain their sum. Once the queue is full, I’d check the new price, remove the oldest price, and add the new one. Each update takes constant time and the queue uses O(k) space.

用队列记住将来需要移除的价格。队列装满前只积累历史，装满后先判断再更新。每次更新耗时 O(1)，队列空间 O(k)。

**为什么不直接计算平均值？**

> Why don’t you calculate the average directly?
>
> The average can be fractional, even when every price is in cents. Multiplying both sides by five times k lets me compare integers exactly, including at the two thresholds.

金额以分计，均价依然可能带小数。消去分母能精确处理阈值相等的情况。

## 14 · 英文回答

> I keep the sum of the previous k prices. Before adding today’s price, I check whether it differs from the historical average by more than twenty percent. To avoid rounding, I multiply both sides of each inequality by five times k. Then I slide the window, keeping today’s price even if I flagged it. Each price enters and leaves the window at most once, so the scan takes linear time.

## 15 · 关联练习

用过去 k 天的价格计算上下限。现在的价格恰好偏离 20% 时不报警。

[BK001 酒店活跃预订异常检测](<../../13_前后缀与差分/04_差分与事件累加/LT_BK001_前后缀与差分_酒店活跃预订异常检测.md>) · [1343 大小为 K 且平均值大于等于阈值的子数组数目](<../01_变长窗口/LT_1343_滑动窗口_大小为_K_且平均值大于等于阈值的子数组数目.md>) · [TR03 连续入住的最低价格](<LT_TR03_滑动窗口_连续入住的最低价格.md>)
