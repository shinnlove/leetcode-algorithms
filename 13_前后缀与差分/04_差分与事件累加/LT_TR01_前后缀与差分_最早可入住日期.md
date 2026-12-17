# LT_TR01_前后缀与差分_最早可入住日期

[Java](<java/LTTR01EarliestCheckIn.java>) · [Python](<python/lt_tr01_earliest_check_in.py>) · [C++](<cpp/LTTR01EarliestCheckIn.cpp>)

**TR01** · Traveloka 模拟题 · 建议 30 分钟 · 13_前后缀与差分 / 04_差分与事件累加

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> A hotel has a fixed number of interchangeable rooms. You are given its existing bookings in no particular order. A new guest needs several rooms for a number of consecutive nights. Within the given calendar, what is the earliest day the guest can check in? Return -1 if no stay fits.

假设你在做酒店的「灵活日期」功能。客人知道要订几间房、连住几晚，愿意调整出发日期。酒店给你现有的预订记录，你要找出**每天都有足够房间、且能连续住完的最早入住日**。

```java
public static int earliestCheckIn(int[][] bookings, int capacity, int totalDays, int roomsNeeded, int nights)
```

| 参数 | 含义与取值 |
|---|---|
| `capacity` | 同一房型每晚可卖的总房间数，`1 ≤ capacity ≤ 100000` |
| `totalDays` | 可供预订的晚数，`1 ≤ totalDays ≤ 100000`，夜晚编号为 `0` 到 `totalDays - 1` |
| `bookings` | 已有订单，顺序任意，`0 ≤ bookings.length ≤ 100000`。每行为 `[rooms, checkIn, checkOut]`，其中 `1 ≤ rooms ≤ capacity` 且 `0 ≤ checkIn < checkOut ≤ totalDays` |
| `roomsNeeded` | 新客人每晚需要的房间数，`1 ≤ roomsNeeded ≤ capacity` |
| `nights` | 新客人要连续入住的晚数，`1 ≤ nights ≤ totalDays` |

先跟面试官确认两个约定。

- **退房日不占当晚的库存。** 订单 `[2,0,3]` 占用第 0、1、2 晚各两间。第 3 天可以接待新客人。同一天退房、入住可以衔接。
- **同房型的房间可互换。** 已有订单合法，任何一晚都没有超卖。只要每晚余房足够就满足要求，无需为客人分配固定的房间号。

## 02 · 样例拆解

```text
bookings    = [[2,0,3], [1,1,5], [2,4,6], [1,6,8]]
capacity    = 4
totalDays   = 8
roomsNeeded = 2
nights      = 3
输出         = 5
```

第 5、6、7 晚分别剩 2、3、3 间，足够连住三晚，第 8 天退房。为什么不能第 3 天入住？虽然第 3 晚还剩 3 间，第 4 晚却只剩 1 间。

下面各行沿用同一组订单、4 间房和 8 晚日历，只改变客人的需求。可以先遮住输出列，口算一下。

| roomsNeeded | nights | 输出 | 说明 |
|---:|---:|---:|---|
| 2 | 1 | 0 | 第 0 晚恰好够住 |
| 3 | 2 | 6 | 第 6、7 晚各剩 3 间 |
| 3 | 3 | -1 | 最长只连续满足 2 晚 |
| 1 | 8 | 0 | 每晚至少还有 1 间 |
| 4 | 1 | -1 | 没有任何一晚完全空闲 |

再试一个空订单输入，`earliestCheckIn([], 10, 30, 5, 7)` 的输出为 `0`，因为从第一晚起就可以入住。

## 03 · 先想一个直接做法

开一个每日占用表。每读一笔订单，从入住日一直到退房日前一天，逐晚累加房间数。全部登记完，再从头扫描连续满足需求的晚数。

例如，已有一笔 `[2,0,3]` 和一笔 `[1,1,5]`。先把第 0 至 2 晚各加 2，再把第 1 至 4 晚各加 1，得到前五晚的占用量 `[2,3,3,1,1]`。

## 04 · 找到瓶颈

若有 10 万笔订单，每笔订一间、都住满 10 万晚，即使容量足够，光登记也要做 100 亿次加法。一笔订单在整个入住区间贡献相同的房数，真正变化的日期只有入住日和退房日。

## 05 · 推导算法

<details>
<summary>查看推导 · 差分数组与连续计数</summary>

给日历记一份「今天比昨天多占了几间」的变动表，这就是差分数组。以 `[2,0,3]` 为例，只需写两笔。

```text
diff[0] += 2     从第 0 晚起，多占用 2 间
diff[3] -= 2     从第 3 晚起，少占用 2 间
```

同一天的入住和退房都累积在同一格。比如第 6 天有两间退房、一间入住，净变化就是 `-2 + 1 = -1`。把每天的净变化累加起来，就能恢复当晚实际占用量。这个累加过程也叫求前缀和。

再维护 `streak`，表示截至当晚连续有足够余房的晚数。若余房不足就清零，足够就加一。首次达到 `nights` 时立刻返回这一段的起点。若扫完日历仍未找到，返回 `-1`。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

用第一组输入，客人要 2 间房，连住 3 晚。把四张订单的变动记完之后，得到 `diff = [2,1,0,-2,2,-1,-1,0,-1]`。最末尾第 8 格用来登记最后一次退房，第 8 天已经超出可住的夜晚范围。

| 第几晚 | 当日占用净变化 | 累计占用 | 余房 | 连续够住几晚 |
|---:|---:|---:|---:|---:|
| 0 | +2 | 2 | 2 | 1 |
| 1 | +1 | 3 | 1 | 0 |
| 2 | 0 | 3 | 1 | 0 |
| 3 | -2 | 1 | 3 | 1 |
| 4 | +2 | 3 | 1 | 0 |
| 5 | -1 | 2 | 2 | 1 |
| 6 | -1 | 1 | 3 | 2 |
| 7 | 0 | 1 | 3 | **3** |

扫到第 7 晚时，第一次连续满足 3 晚。最后一晚也算在内，所以入住日是 `7 - 3 + 1 = 5`。

**为什么能保证最早？** 累加到第 `d` 晚时，已入住且尚未退房的订单恰好各贡献一次房间数。连续计数只保留以第 `d` 晚结尾的、每天都够住的那一段。入住晚数固定为 `k`，越早入住就越早住完。因此从左到右第一次找到能住完的区间，也就找到了最早入住日。

</details>

## 07 · 分级提示

<details>
<summary>提示 1 · 如果已经知道每晚余房数，会怎么做？</summary>

把每晚标为「够」或「不够」。从左往右扫，维护到今日为止**连续够住**的晚数。遇到「不够」就归零。如果第 7 晚第一次连续够住 3 晚，倒推入住日是什么？

</details>

<details>
<summary>提示 2 · 住 100 晚的订单要逐晚登记吗？</summary>

一笔预订只会在两个时间点改变已占用房间总数。入住那天增加，退房那天减少。中间没有变动的日子可以沿用前一天的占用量。

</details>

<details>
<summary>提示 3 · 串起两步计算</summary>

开一个长度为 `totalDays + 1` 的差分数组 `diff`。每笔订单在入住日加 `rooms`，退房日减 `rooms`。按日累加 `diff` 得到占用量。如果当晚 `capacity - occupied >= roomsNeeded`，连续计数加一，否则清零。当计数第一次达到 `nights`，返回 `day - nights + 1`。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将此片段放入类中，按 TODO 补齐方法体。

```java
public static int earliestCheckIn(int[][] bookings, int capacity, int totalDays,
                                  int roomsNeeded, int nights) {
    int[] diff = new int[totalDays + 1];
    for (int[] b : bookings) {
        // TODO 按 [房间数, 入住日, 退房日] 记录两个端点的变化。
    }
    int occupied = 0, streak = 0;
    for (int day = 0; day < totalDays; day++) {
        // TODO 算出当晚余量，判断连续可住晚数应增加还是清零。
        // TODO 第一次凑够 nights 时，由末晚反推入住日并返回。
    }
    return -1;
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
public class LTTR01EarliestCheckIn {
    public static int earliestCheckIn(int[][] bookings, int capacity, int totalDays, int roomsNeeded, int nights) {
        // 1. diff[d] 表示第 d 晚相对前一晚的占用变化。
        //    最晚可以在第 totalDays 天退房，因此额外留一格。
        int[] diff = new int[totalDays + 1];
        for (int[] booking : bookings) {
            int rooms = booking[0], checkIn = booking[1], checkOut = booking[2];
            diff[checkIn] += rooms;
            diff[checkOut] -= rooms; // 退房当天的晚上已经可以再卖。
        }

        int occupied = 0;
        int streak = 0;
        for (int day = 0; day < totalDays; day++) {
            // 2. 对净变化求前缀和，得到当晚占用量。无需另存一份每日库存。
            occupied += diff[day];

            // 3. 当晚房间不足就断开，之前够住的晚数不能继续累计。
            if (capacity - occupied < roomsNeeded) {
                streak = 0;
                continue;
            }
            streak++;

            // 4. day 指向最后一晚，向前数 nights - 1 晚就是最早入住日。
            if (streak == nights) {
                return day - nights + 1;
            }
        }
        return -1;
    }

    private static void check(int[][] bookings, int capacity, int totalDays,
                              int roomsNeeded, int nights, int expected) {
        int actual = earliestCheckIn(bookings, capacity, totalDays, roomsNeeded, nights);
        if (actual != expected) {
            throw new AssertionError("期望 " + expected + "，实际 " + actual);
        }
    }

    public static void main(String[] args) {
        int[][] sample = {{2, 0, 3}, {1, 1, 5}, {2, 4, 6}, {1, 6, 8}};
        check(sample, 4, 8, 2, 3, 5);
        check(sample, 4, 8, 2, 1, 0);
        check(sample, 4, 8, 3, 2, 6);
        check(sample, 4, 8, 3, 3, -1);
        check(sample, 4, 8, 1, 8, 0);
        check(sample, 4, 8, 4, 1, -1);
        check(new int[0][3], 10, 30, 5, 7, 0);
        check(new int[][]{{1, 2, 4}, {2, 0, 2}}, 2, 4, 1, 2, 2);
        check(new int[][]{{1, 0, 1}, {1, 0, 1}}, 2, 1, 1, 1, -1);
        System.out.println("全部测试通过，示例结果为 " + earliestCheckIn(sample, 4, 8, 2, 3));
    }
}
```

</details>

## 10 · 易错点与反例

- **退房下标。** 在 `diff[checkOut]` 减少占用量。退房日可以恰好是 `totalDays`，数组要多留一个位置。
- **同日有多个变动。** 用 `+=` 和 `-=` 累加。直接赋值会覆盖其他订单。
- **恰好够住也算。** 判断条件用 `>=`。只要某一晚不够，连续计数就要归零。
- **答案是入住日。** 第一次满足要求时，当前下标指向最后一晚。记得往前数 `nights - 1` 天。

**反例。** 容量为 2，已有 `[[1,2,4],[2,0,2]]`。客人要一间房、住两晚。第 2 天先前的两间都已退房，当晚只占一间，正确答案为 `2`。如果同日事件相互覆盖，结果就会受输入顺序影响。

## 11 · 复杂度分析

设 `m` 为订单数，`D` 为日历晚数。

| 方法 | 时间复杂度 | 额外空间 |
|---|---|---|
| 逐笔逐晚登记，再扫描 | 最坏 `O(m × D + D)` | `O(D)` |
| 差分数组加连续计数 | `O(m + D)` | `O(D)` |

## 12 · 解法与取舍

本题的日历最多 10 万晚，数组可以直接用日期作下标，连续计数只需一个整数。若日历跨度扩大到十亿晚且订单稀少，可改用有序事件表，补齐第 0 天和日历末尾两个边界。

每对相邻日期 `a、b` 之间的占用量恒定。若满足要求，连续晚数应增加 `b - a`，即使中间没有事件，这些夜晚也要计入。若该段不满足要求就清零。记录当前连续段的起点，一旦长度达到要求即可返回该起点。

## 13 · 面试追问

**问／Question**　如果客人必须从头到尾住同一个房间，只看每日余房数还够吗？

> What if each guest must stay in the same physical room for the entire stay? Would daily availability still be enough?

**答**　假设客人要连住两晚。第一晚只空 101，第二晚只空 102，且原有住客的房间分配不可调整。两晚都剩一间，仍然无法安排同一个房间。此时需要每个房间的占用日历，对候选的连续区间，计算全程可用的房间数量，达到 `roomsNeeded` 才能接受预订。只有原题提供的汇总数据无法判断具体房号的可用性。

## 14 · 英文回答

> I record the change in occupancy on each check-in and check-out day. Then I scan the calendar once, tracking how many rooms are occupied and how many consecutive nights have enough rooms left. The first time the streak reaches the requested length, I return its start date.

**What if guests cannot switch rooms?**

> No. Room 101 could be the only room free on the first night and room 102 the only one free on the second. With fixed room assignments, I’d need room-level calendars to count how many rooms are free for the entire stay.

## 15 · 关联练习

每晚余量足够才延长连续计数，一旦中断就从头开始。

[1094 拼车](<LT_1094_前后缀与差分_拼车.md>) · [1229 安排会议日程](<../../12_区间与扫描线/02_调度与资源占用/LT_1229_区间与扫描线_安排会议日程.md>) · [TR05 实时预订与取消订单](<../../12_区间与扫描线/03_日程与动态区间/LT_TR05_区间与扫描线_实时预订与取消订单.md>)
