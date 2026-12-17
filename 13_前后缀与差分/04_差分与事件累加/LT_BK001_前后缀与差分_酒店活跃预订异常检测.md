# LT_BK001_前后缀与差分_酒店活跃预订异常检测

[Java](<java/LTBK001ReservationAnomaly.java>) · [Python](<python/lt_bk001_reservation_anomaly.py>) · [C++](<cpp/LTBK001ReservationAnomaly.cpp>)

**BK001** · Booking 面试复盘 · 建议 35 分钟 · 13_前后缀与差分 / 04_差分与事件累加

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> Each reservation is active from check-in up to, but not including, check-out. Return the days when the active reservation count is strictly below 80% of the average for the preceding seven days.

判断酒店某一天的**活跃预订数**是否异常偏低。给的是一批订单，每条记录贡献 1 笔，和房费、入住人数无关。日期从 0 编号。按升序返回所有异常日。

```java
public static List<Integer> detectAnomalyDays(
        List<Integer> reservationIds, List<Integer> checkins, List<Integer> checkouts)
```

- 三个列表相同下标对应同一笔订单。假设输入有效、订单无需去重、日期非负、入住早于退房。订单号仅用于标识，不用于计算。空输入或列表长度不一致时返回空列表。
- 当天活跃需要满足 `checkIn <= day && day < checkOut`。退房当天不再占房，但当天仍然可以被判为异常。
- **本题样例采用的日期范围**为第 0 天到最后退房日，包含两端。历史不足 7 天先跳过。无预订的日期照样计入平均数，分母始终为 7。原描述没有另给观察终点，正式答题时应先确认。
- 假定最大日期加一可以放入数组，日期跨度适合按天建表。若日期是相距极远的时间戳，应先明确观察范围、是否逐日输出以及缺失日期的含义。

## 02 · 样例拆解

| 订单 ID | 入住日 | 退房日 | 活跃日 |
|---:|---:|---:|---|
| 123 | 0 | 6 | 0～5 |
| 435 | 3 | 7 | 3～6 |
| 444 | 2 | 13 | 2～12 |
| 532 | 5 | 9 | 5～8 |
| 232 | 9 | 12 | 9～11 |
| 221 | 10 | 12 | 10～11 |

**输出**　`[8, 9, 12, 13]`。先想一个问题，第 7、8 天都只有 2 笔预订，为什么只报第 8 天？

## 03 · 先想一个直接做法

先找最大退房日，数组多开一格。逐笔展开 `[checkIn, checkOut)`，算出每天活跃数。再用独立循环回看过去 7 天，保留每天阈值，最后统一筛选。Java 入口为 `detectAnomalyDays`。

例如，订单 435 在第 3 天入住，第 7 天退房。它对应的内层循环只给第 3、4、5、6 天加一。完成所有订单后，才能计算每天的历史均值。

## 04 · 找到瓶颈

一张住 100 晚的订单要执行 100 次增量。若大量订单都很长，相同日期就会被反复更新。其实这张订单只在入住时开始贡献 1，在退房时结束贡献。记录这两个变化就能恢复中间所有日期的数量。

另一个难点是阈值的精度。第 8 天的历史合计是 18，直接乘 80% 得到 14.4，漏掉了除以 7。即使除以 7 得到约 2.057，再调用 `intValue()` 也会变成 2，错过当天的预警。这里采用 `double[]` 保存阈值，用 `long` 累加，保证在做除法时已进入浮点运算。

| 样例复盘 | 返回日期 |
|---|---|
| 用总和乘 0.8 后截断 | `[7, 8, 9, 10, 11, 12, 13]` |
| 补上除以 7，但仍然把阈值截为整数 | `[12, 13]` |
| 同时修正平均值和精度 | `[8, 9, 12, 13]` |

## 05 · 推导算法

1. 对每笔订单执行 `daily[in]++` 和 `daily[out]--`。一笔订单从入住日开始贡献 1，到退房日抵消，恰好覆盖所需日期。
2. 计算前缀和。Java 复用同一数组，读到的值从净变化变成实际在住数。Python 和 C++ 分开保留两张表便于对照。
3. 初始化前 7 天的总和。判断第 i 天时，窗口恰好为 `[i-7, i)`。先判断，再减去 `daily[i-7]`，加上 `daily[i]`，下一轮仍然满足定义。
4. 设今天有 C 笔，历史和为 S。由 `C < S / 7 × 4 / 5` 得 `35 × C < 4 × S`。在 Java 中使用 `35L * daily[i] < 4L * windowSum`。相等不算异常。

**为什么前缀和正确？** 对任意订单，观察日期早于入住日时，两个端点都没有进入前缀和，贡献为零。入住后、退房前仅有加一进入前缀和。退房日及以后，加一和减一相抵。将所有订单的贡献相加，恰好得到当天活跃数。

## 06 · 手动推演

沿用第 02 节的六笔订单。先看哪一天发生了变化，再看累计结果。

| 日期 | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13 |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| 当天净变化 | +1 | 0 | +1 | +1 | 0 | +1 | −1 | −1 | 0 | 0 | +1 | 0 | −2 | −1 |
| 活跃数 | 1 | 1 | 2 | 3 | 3 | 4 | 3 | 2 | 2 | 2 | 3 | 3 | 1 | 0 |

第 9 天有一笔退房，同时有一笔入住。净变化为零，仍有两笔活跃预订。

| 检测日 | 历史范围 | 前七天合计 S | 阈值 4S/35（近似） | 当天 | 异常 |
|---:|---|---:|---:|---:|---|
| 7 | 0～6 | 17 | 1.943 | 2 | 否 |
| 8 | 1～7 | 18 | 2.057 | 2 | 是 |
| 9 | 2～8 | 19 | 2.171 | 2 | 是 |
| 10 | 3～9 | 19 | 2.171 | 3 | 否 |
| 11 | 4～10 | 19 | 2.171 | 3 | 否 |
| 12 | 5～11 | 19 | 2.171 | 1 | 是 |
| 13 | 6～12 | 16 | 1.829 | 0 | 是 |

第 7 天，`35 × 2 = 70`，而 `4 × 17 = 68`，所以当天正常。滑动时移走第 0 天的 1，补进第 7 天的 2。第 8 天的比较变为 `70 < 72`，于是报告异常。

## 07 · 分级提示

<details>
<summary>提示 1 · 怎样判断一笔订单给哪几天贡献了 1？</summary>

先直接写双层循环。外层取订单，内层从入住日走到退房日之前。再想想，住 100 天的订单是不是每天都发生了变化？

</details>

<details>
<summary>提示 2 · 订单很多且入住很久时，怎样只改两个位置？</summary>

入住日记 +1，退房日记 −1。对这个数组做前缀和，累积的变化量正好是当天仍然有效的订单数。

</details>

<details>
<summary>提示 3 · 第 8 天与第 7 天的历史有什么区别？</summary>

移走第 0 天的 1，加入第 7 天的 2，总和从 17 变成 18。判断第 8 天前不要加入第 8 天自己。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将方法片段放入练习类，导入 `java.util.*`，按 TODO 补齐。先试一笔第 0 天入住、第 7 天退房的订单，结果应为 `[7]`。

```java
public static List<Integer> detectAnomalyDays(
        List<Integer> reservationIds, List<Integer> checkins, List<Integer> checkouts) {
    List<Integer> result = new ArrayList<>();
    int n = reservationIds.size();
    // TODO 1：空输入或三个列表长度不一致时，直接返回空结果。
    int last = Collections.max(checkouts);
    if (last < 7) return result;

    int[] daily = new int[last + 1];
    for (int i = 0; i < n; i++) {
        // TODO 2：在入住日与退房日分别记录变化，同一天的事件要累加。
    }
    // TODO 3：用前缀和把 daily 原地还原成每日在住数。
    long windowSum = 0;
    // TODO 4：初始化第 0～6 天的总数，包括没有预订的日期。
    for (int day = 7; day <= last; day++) {
        // TODO 5：比较当天与前七天平均数的 80%，严格偏低才加入结果。
        // TODO 6：判断完再滑动窗口，移出最早的一天，加入今天。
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
import java.util.Collections;
import java.util.List;

public class LTBK001ReservationAnomaly {
    // 解法一 · 保留逐日计数、逐日求阈值、最后单独筛选的写法。

    public static List<Integer> detectAnomalyDays(
            List<Integer> reservationIds,
            List<Integer> checkins,
            List<Integer> checkouts) {

        // 1. 检查三组数据是否一一对应。
        int reservationSize = reservationIds.size();
        int checkinsSize = checkins.size();
        int checkoutSize = checkouts.size();

        if (reservationSize != checkinsSize || reservationSize != checkoutSize
                || reservationSize == 0) {
            return Collections.emptyList();
        }

        // 2. 原题样例包含最后一个退房日，因此为它多留一个位置。
        int maxDay = 0;
        for (int i = 0; i < checkouts.size(); i++) {
            if (checkouts.get(i) > maxDay) {
                maxDay = checkouts.get(i);
            }
        }

        int dayLength = maxDay + 1;
        int[] dailyReservedRooms = new int[dayLength];

        // 3. 逐笔遍历订单。入住日计入，退房日不计入。
        for (int i = 0; i < checkins.size(); i++) {
            int oneCheckinDay = checkins.get(i);
            int oneCheckoutDay = checkouts.get(i);

            for (int k = oneCheckinDay; k < oneCheckoutDay; k++) {
                dailyReservedRooms[k] += 1;
            }
        }

        // 4. 保存每天的异常阈值。用 double 保留小数，避免截断后漏报。
        double[] daysAverage = new double[dayLength];

        for (int i = 7; i < dayLength; i++) {
            long day7TotalCount = 0;

            // 统计第 i-7 天到第 i-1 天，不包括当天。
            for (int k = i - 1; k >= i - 7; k--) {
                day7TotalCount += dailyReservedRooms[k];
            }

            // 先用 7.0 做浮点除法求平均，再取平均值的 80%。
            daysAverage[i] = (day7TotalCount / 7.0) * 0.8;
        }

        // 5. 严格小于阈值才算异常，恰好相等时不加入结果。
        List<Integer> daysLessThanDay7AvgList = new ArrayList<>();
        for (int i = 7; i < dayLength; i++) {
            if (dailyReservedRooms[i] < daysAverage[i]) {
                daysLessThanDay7AvgList.add(i);
            }
        }

        return daysLessThanDay7AvgList;
    }

    // 解法二 · 数组先存事件的净变化，再原地还原成每日在住数。
    public static List<Integer> detectAnomalyDaysV2(
            List<Integer> reservationIds,
            List<Integer> checkins,
            List<Integer> checkouts) {
        int n = reservationIds.size();
        if (n == 0 || checkins.size() != n || checkouts.size() != n) {
            return Collections.emptyList();
        }

        int last = Collections.max(checkouts);
        if (last < 7) return Collections.emptyList();

        // 1. 一张订单在入住日生效，在退房日失效。同一天的变化要累加。
        int[] daily = new int[last + 1];
        for (int i = 0; i < n; i++) {
            daily[checkins.get(i)]++;
            daily[checkouts.get(i)]--;
        }

        // 2. 累加到今天，即为今天仍然有效的订单总数。
        for (int i = 1; i <= last; i++) {
            daily[i] += daily[i - 1];
        }

        // 3. 判断第 7 天之前，先把第 0～6 天加进窗口。
        long windowSum = 0;
        for (int i = 0; i < 7; i++) windowSum += daily[i];

        List<Integer> result = new ArrayList<>();
        for (int i = 7; i <= last; i++) {
            // 4. 窗口恰好为 [i-7, i)。交叉相乘比较，保留严格小于。
            if (35L * daily[i] < 4L * windowSum) result.add(i);

            // 5. 判断后才能加入今天，保证今天不参与自己的基准。
            windowSum -= daily[i - 7];
            windowSum += daily[i];
        }
        return result;
    }

    private static void check(List<Integer> ids, List<Integer> in, List<Integer> out,
                              List<Integer> expected) {
        var a = detectAnomalyDays(ids, in, out);
        var b = detectAnomalyDaysV2(ids, in, out);
        if (!a.equals(expected) || !b.equals(expected)) {
            throw new AssertionError("Expected " + expected + ", got " + a + " and " + b);
        }
    }

    public static void main(String[] args) {
        var ids = List.of(123, 435, 444, 532, 232, 221);
        var in = List.of(0, 3, 2, 5, 9, 10);
        var out = List.of(6, 7, 13, 9, 12, 12);
        check(ids, in, out, List.of(8, 9, 12, 13));
        check(List.of(), List.of(), List.of(), List.of());
        check(List.of(1), List.of(0), List.of(6), List.of());
        check(List.of(1), List.of(0), List.of(7), List.of(7));
        check(List.of(1, 2, 3), List.of(0, 0, 0), List.of(9, 1, 1), List.of(7, 9));
        check(List.of(1, 2, 3, 4, 5), List.of(0, 0, 0, 0, 0), List.of(8, 8, 8, 8, 7), List.of(8));
        check(List.of(1), List.of(1), List.of(), List.of());
        System.out.println("BK001 OK " + detectAnomalyDaysV2(ids, in, out));
    }
}
```

</details>

## 10 · 易错点与反例

| 订单区间 | 预期输出 | 检查重点 |
|---|---|---|
| 空，或只有 `[0,6)` | `[]` | 不足 7 天历史 |
| `[0,7)` | `[7]` | 第一天可以检测，正好也是最后退房日 |
| 4 笔 `[0,8)` 加 1 笔 `[0,7)` | `[8]` | 第 7 天有 4 笔，恰好为前七天均值 5 的 80% |
| `[0,9)` 加 2 笔 `[0,1)` | `[7,9]` | 第 7 天阈值大于 1，第 8 天阈值下降 |

- 订单区间不含退房日，检测区间却包含最后退房日。数组长度应为 `last + 1`。
- 当天的活跃数必须在做完本次判断后才能进入历史窗口。即使某一天没有预订，它也占据一天历史。
- 保留严格小于。使用整数交叉相乘时，在乘法执行前就提升为 `long`，避免先以 `int` 计算再赋值。

## 11 · 复杂度分析

设订单数为 N，日期表长度为 D，所有订单的入住天数之和为 T。假设 Java 使用支持常数时间下标访问的列表。下表不计返回列表。

| 方法 | 时间 | 辅助空间 | 优化的对象 |
|---|---|---|---|
| 逐笔逐晚计数，再逐日回看 | O(N + T + 7D)，最坏 O(ND) | O(D) | 易于手算与核对 |
| 差分还原 + 7 天滑动窗口 | O(N + D) | O(D) | 每张订单只更新两个端点 |

## 12 · 解法与取舍

直接法 `detectAnomalyDays` 适合先验证区间和阈值。差分法 `detectAnomalyDaysV2` 适合长订单密集且日期跨度适中的场景，整数交叉相乘也能准确处理恰好等于阈值的边界。

固定回看 7 天仍是线性扫描。若窗口可变为 K 天，逐日回看需要 O(KD)，维护滚动和只需 O(D)。本题主要加速来自减少每笔长订单的重复更新。

## 13 · 面试追问

**如果输入已经是逐日活跃数呢？** 省去差分和前缀和，直接维护历史窗口。若按日期逐条读取，可以用容量为 7 的循环队列记录即将移出的值。

**日期跨度很大且只有少数订单怎么办？** 先确认缺失日期是否算零、是否要求逐日输出，以及检测的截止日期。可按日期对事件排序，在变化点之间利用活跃数恒定的性质。进入恒定区间连续满 7 天后，接下来当天值与历史均值相同，直到下一个变化点都不再异常。仍要检查每个变化点起的前 7 天和最后退房日。

## 14 · 英文回答

**How would you explain the optimization?**

> I only record two changes for each stay. I add one at check-in and subtract one at check-out. A running sum gives me the active count for each day. I compare it with the previous seven days before I slide the window.

**How do you avoid rounding errors at the threshold?**

> Let S be the total for the previous seven days and C be today's count. I compare 35 times C with 4 times S using 64-bit integers. I flag the day only if the first value is strictly smaller. Equality is normal.

## 15 · 关联练习

先把订单区间还原为每日预订量，再判断当天是否低于此前 7 天平均值的 80%。

[1094 拼车](<LT_1094_前后缀与差分_拼车.md>) · [1109 航班预订统计](<LT_1109_前后缀与差分_航班预订统计.md>) · [TR07 酒店价格异常检测](<../../03_滑动窗口/02_定长窗口/LT_TR07_滑动窗口_酒店价格异常检测.md>)
