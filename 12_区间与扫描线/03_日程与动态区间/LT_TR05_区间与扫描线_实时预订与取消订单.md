# LT_TR05_区间与扫描线_实时预订与取消订单

[Java](<java/LTTR05DynamicRoomBooking.java>) · [Python](<python/lt_tr05_dynamic_room_booking.py>) · [C++](<cpp/LTTR05DynamicRoomBooking.cpp>)

**TR05** · Traveloka 模拟题 · 建议 40 分钟 · 12_区间与扫描线 / 03_日程与动态区间

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> **Interviewer**
> A hotel has a fixed number of rooms of one type. Requests arrive one at a time. Each request either books several rooms for consecutive nights or cancels an existing booking. Can you implement a calendar that accepts a booking only if every night fits? A rejected request must leave the calendar unchanged. Guests may check in on the day someone else checks out.

同一房型每天最多卖 `capacity` 间。第 20 天入住、第 23 天退房，实际占用第 20、21、22 晚。如果一张订单要两间房，必须每天都能安排两间才能接受。每次调用都要立即给出结果，后续调用沿用当前日历。

| API | 约定 |
|---|---|
| `HotelCalendar(int capacity)` | 创建空日历，容量固定，允许容量为 0 |
| `boolean book(int id, int rooms, int checkIn, int checkOut)` | 新增一笔预订。成功返回 `true`。参数无效、编号已被有效订单使用或任意一晚超出容量，返回 `false`，不保留任何修改 |
| `boolean cancel(int id)` | 取消当前有效订单并释放其全部房晚。找不到有效订单时返回 `false`。取消成功后编号可复用 |

- 至多 2,000 次预订与取消操作，调用串行执行。无须读标准输入。
- `id > 0`，`rooms > 0`，`0 <= checkIn < checkOut <= 10^9`。参数均为 32 位有符号整数。
- 日期是整数序号，入住区间为 `[checkIn, checkOut)`。房间可互换，只检查每晚总量，不要求连续多晚住在同一房号。
- 订单没有自动过期机制。只有成功取消才会移除一笔有效订单。失败预订不占用编号。

## 02 · 样例拆解

在同一个 `HotelCalendar(3)` 上从上到下调用。先遮住后两列，试着推算第 3、4、8、9 步。表中数字表示每晚**已占用**的间数。

| 步骤 | 调用输入 | 返回值 | 第 20、21、22、23、24 晚的占用量 |
|---|---|---|---|
| 1 | `book(101, 2, 20, 23)` | `true` | 2，2，2，0，0 |
| 2 | `book(102, 1, 21, 22)` | `true` | 2，3，2，0，0 |
| 3 | `book(103, 1, 20, 22)` | `false` | 2，3，2，0，0 |
| 4 | `book(103, 1, 20, 21)` | `true` | 3，3，2，0，0 |
| 5 | `book(104, 3, 23, 25)` | `true` | 3，3，2，3，3 |
| 6 | `book(102, 1, 25, 26)` | `false` | 3，3，2，3，3 |
| 7 | `cancel(102)` | `true` | 3，2，2，3，3 |
| 8 | `cancel(102)` | `false` | 3，2，2，3，3 |
| 9 | `book(102, 1, 21, 23)` | `true` | 3，3，3，3，3 |
| 10 | `book(105, 1, 21, 22)` | `false` | 3，3，3，3，3 |
| 11 | `cancel(104)` | `true` | 3，3，3，0，0 |
| 12 | `book(106, 3, 23, 1000000000)` | `true` | 3，3，3，3，3 |

**第 3 步**的第一晚还有空房，第二晚已经满房，所以整单失败。**第 4 步**沿用刚才的编号，只订第一晚就能成功，可检验上一笔是否留下了占用或订单记录。**第 5 步**中，101 在第 23 天退房，104 可以在同一天订走三间。**第 6 步**虽有房，102 却仍在使用。**第 7 至 9 步**先取消旧单，再复用编号创建新单。**第 12 步**跨越近十亿天，提醒你检查算法是否依赖区间长度。

## 03 · 先想一个直接做法

按晚保存占用量，另用一张表按订单编号保存房间数和起止日期。预订时先检查整段入住区间，全部满足再逐晚登记。取消时查出原订单，逐晚释放对应数量，最后移除订单。

## 04 · 找到瓶颈

一次预订或取消都可能遍历整个入住区间。第 12 步跨越近十亿天，即使只设一张按日期存储的哈希表，仍要逐晚访问近十亿次。相比之下，2,000 次操作至多引入 4,000 个不同日期端点。

## 05 · 推导算法

<details>
<summary>查看推导 · 稀疏差分与订单回滚</summary>

采用稀疏差分和有序扫描，分别维护两份信息。

- `active[id]` 保存这笔有效订单的间数和日期，用于判断重复编号及取消。
- `delta[day]` 保存当天入住总间数减去当天退房总间数。净变化为零时删掉该键。哪怕某个日期在差分表里消失，原订单仍可通过 `active` 单独撤销。

预订时先检查编号和参数，再临时写入两个端点。按日期从早到晚求占用量，发现超量就撤销两处改动。只有所有日期都通过检查，才把订单加入 `active`。取消时从 `active` 取出原订单，把两处改动反向执行即可。

**为什么扫描端点足够？** 一笔预订 `r` 间房的订单覆盖 `[s, e)`。在第 `d` 天的前缀和中，这笔订单只在 `s <= d < e` 时贡献 `r`，其余日期贡献为 0。所有订单的贡献相加，恰好等于当晚占用总量。相邻事件之间占用不变，扫描每个非零端点就能发现所有超量区段。

**为什么多次调用后仍然正确？** 初始日历为空。预订成功时，差分表和订单表都增加同一笔合法订单。失败时，两个端点的改动被精确抵消，订单表保持不变。取消时只允许移除一笔实际存在的订单，其贡献在所有日期都非负，因此移除后各晚占用不会增加，也不会低于零。由此每次操作完成后，两张表始终对应同一批有效订单。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

第 2 步完成后，已有 101 和 102。第 3 步试订一间 `[20, 22)`，先在 20 日加 1、22 日减 1。表中用“净变化 → 当晚占用”表示从左到右的累加结果。

| 状态 | 20 日 | 21 日 | 22 日 | 23 日 |
|---|---|---|---|---|
| 原先 | +2 → 2 | +1 → 3 | −1 → 2 | −2 → 0 |
| 暂时加入 103 | +3 → 3 | +1 → **4** | −2 → 2 | −2 → 0 |
| 撤销 103 | +2 → 2 | +1 → 3 | −1 → 2 | −2 → 0 |

扫描到 21 日就能断定失败。虽然尚未扫描 22 日，但它的变化已经写进了表，所以回滚时要对 20 日减 1、22 日加 1。第 4 步改订 `[20, 21)`，21 日先前的 +1 恰好与本次退房的 −1 抵消，删掉该日期后占用量继续保持为 3。

第 9 步完成后，日历只剩 `{20: +3, 25: -3}` 两个非零端点，尽管还有 101、103、104 和新 102 共四张订单。第 11 步取消 104 后，`23` 重新成为有效端点，日历变为 `{20: +3, 23: -3}`。

</details>

## 07 · 分级提示

<details>
<summary>提示 1 · 已知订单编号，如何还原要释放的房晚？</summary>

取消只提供编号。用订单表把编号映射到当初的间数、入住日和退房日，表中只保留有效订单。想一想，若两个订单的房晚恰好相同，只取消其中一个会发生什么？

</details>

<details>
<summary>提示 2 · 一笔跨十亿天的订单让占用量改变几次？</summary>

两间房从第 20 天住到第 23 天，只需在第 20 天记 +2，在第 23 天记 −2。日期之间没有新事件时，占用量保持不变。把所有订单在同一天的变化相加。

</details>

<details>
<summary>提示 3 · 怎样避免失败请求污染下一次预订？</summary>

把新订单暂时写入两个日期，按日期升序计算累计占用。发现超量就对两个日期做反向修改，即使扫描还没有走到退房日。只有全部通过后才登记订单。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将此片段放入外层类，按 TODO 补齐并替换占位异常。文件顶部可加 `import java.util.*;`。

```java
public static class HotelCalendar {
    private record Stay(int rooms, int checkIn, int checkOut) {}
    private final int capacity;
    private final TreeMap<Integer, Long> delta = new TreeMap<>();
    private final Map<Integer, Stay> active = new HashMap<>();

    public HotelCalendar(int capacity) {
        this.capacity = capacity;
    }

    private void add(int day, long change) {
        // TODO 合并同一天的变化，清理净变化为零的日期。
    }

    private void apply(Stay stay, int sign) {
        // TODO 用 sign 区分预订和撤销，成对更新两个端点。
    }

    public boolean book(int id, int rooms, int checkIn, int checkOut) {
        // TODO 校验参数和订单编号，再试放本单。
        // TODO 按日期检查占用量。超量时完整回滚，通过后才登记订单。
        throw new UnsupportedOperationException();
    }

    public boolean cancel(int id) {
        // TODO 找到原订单并只释放一次，考虑重复取消和编号复用。
        throw new UnsupportedOperationException();
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class LTTR05DynamicRoomBooking {
    public static class HotelCalendar {
        private record Stay(int rooms, int checkIn, int checkOut) {}

        private final int capacity;
        private final TreeMap<Integer, Long> delta = new TreeMap<>();
        private final Map<Integer, Stay> active = new HashMap<>();

        public HotelCalendar(int capacity) {
            this.capacity = capacity;
        }

        // 同一天的退房和入住先合并。净变化为 0 时，无需保留这个日期。
        private void add(int day, long change) {
            long value = delta.getOrDefault(day, 0L) + change;
            if (value == 0) delta.remove(day);
            else delta.put(day, value);
        }

        // sign = +1 预订，sign = -1 撤销。两端总是成对修改。
        private void apply(Stay stay, int sign) {
            long rooms = (long) sign * stay.rooms();
            add(stay.checkIn(), rooms);
            add(stay.checkOut(), -rooms);
        }

        public boolean book(int id, int rooms, int checkIn, int checkOut) {
            if (id <= 0 || active.containsKey(id) || rooms <= 0
                    || checkIn < 0 || checkIn >= checkOut || checkOut > 1_000_000_000) {
                return false;
            }

            // 1. 暂时加入两个端点，先不登记订单。
            Stay candidate = new Stay(rooms, checkIn, checkOut);
            apply(candidate, 1);

            // 2. 前缀和是该日晚上已经占用的房间数。试订时可能超过 int 上限。
            long occupied = 0;
            boolean fits = true;
            for (long change : delta.values()) {
                occupied += change;
                if (occupied > capacity) {
                    fits = false;
                    break;
                }
            }

            // 3. 结束遍历后再修改 TreeMap。超量则撤销，否则登记。
            if (!fits) {
                apply(candidate, -1);
                return false;
            }
            active.put(id, candidate);
            return true;
        }

        public boolean cancel(int id) {
            // 删除并取回原订单。第二次取消时已经取不到了。
            Stay stay = active.remove(id);
            if (stay == null) return false;
            apply(stay, -1);
            return true;
        }
    }

    private static void check(int step, boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError("step " + step + ": expected " + expected + ", got " + actual);
        }
        System.out.println(step + " " + actual);
    }

    public static void main(String[] args) {
        // 前 12 步全在同一个日历上运行，后续操作能发现之前漏掉的回滚。
        HotelCalendar c = new HotelCalendar(3);
        check(1, c.book(101, 2, 20, 23), true);
        check(2, c.book(102, 1, 21, 22), true);
        check(3, c.book(103, 1, 20, 22), false);
        check(4, c.book(103, 1, 20, 21), true);
        check(5, c.book(104, 3, 23, 25), true);
        check(6, c.book(102, 1, 25, 26), false);
        check(7, c.cancel(102), true);
        check(8, c.cancel(102), false);
        check(9, c.book(102, 1, 21, 23), true);
        check(10, c.book(105, 1, 21, 22), false);
        check(11, c.cancel(104), true);
        check(12, c.book(106, 3, 23, 1_000_000_000), true);
        check(13, c.book(0, 1, 25, 26), false);
        check(14, c.book(107, 0, 25, 26), false);
        check(15, c.book(107, 1, 25, 25), false);

        // 极端容量下，试订产生的临时前缀和可能为 2^31。
        HotelCalendar large = new HotelCalendar(Integer.MAX_VALUE);
        check(16, large.book(1, Integer.MAX_VALUE, 0, 2), true);
        check(17, large.book(2, 1, 1, 2), false);
        check(18, large.cancel(1), true);
        check(19, large.book(2, Integer.MAX_VALUE, 1, 2), true);
    }
}
```

</details>

## 10 · 易错点与反例

- **容量刚好用满仍合法。** 拒绝条件是 `occupied > capacity`。同一天要先合并退房和入住事件，再判断容量。
- **时间复杂度取决于端点数。** 日期最大到十亿，既不要开十亿长度的数组，也不要逐晚遍历长区间。
- **暂存结果可能溢出。** 即使容量符合 32 位整数范围，满房时试订一间也可能得到 2³¹。Java 用 `long`，C++ 用 `long long`。
- **避免重复释放。** 取消成功后移除订单记录。再次取消返回 `false`，不能多释放一间。若允许编号复用，后续取消针对该编号当前的有效订单。
- **迭代中不要改树结构。** Java 先结束扫描，再执行回滚，避免修改迭代器正在遍历的集合。

**反例。** 两笔订单订了相同的房晚。取消其中一笔只能减去这一笔的贡献。若直接删除这两个端点，就会把另一笔订单的占用量也清掉。

## 11 · 复杂度分析

设 A 为有效订单数，K 为非零日期端点数，试订时最多新增两个端点，故 K 至多为 2A + 2。令 Q 为操作总数。

| 实现 | 预订 | 取消 | 长期存储 |
|---|---|---|---|
| Java，TreeMap 与 HashMap | O(K + 1)，订单表按平均时间计 | 平均 O(log(K + 2)) | O(A + K) |
| Python，字典与日期排序 | O((K + 1) log(K + 2)) | 平均 O(1) | O(A + K)，另需 O(K) 排序空间 |
| C++，两个 map | O(K + log(A + 2)) | O(log(A + 2)) | O(A + K) |

这里用 K 表示本次操作中出现的最大端点数。Java 和 C++ 的全序列扫描最坏可达 O(Q²)，Python 每次排序的总时间上界为 O(Q² log Q)。在 2,000 次操作的限制下，端点扫描足够直接，也便于验证。

## 12 · 解法与取舍

当日期范围很大而操作次数较少时，有序差分表容易实现和核对。取消一笔有效订单只会减少占用量，因此无需重新扫描。

若预订请求显著增多，每次重新扫描日期就会成为瓶颈。此时可考虑支持区间最大值和区间加法的动态开点线段树。与有序扫描相比，单次检查更快，代价是节点管理和延迟标记更复杂。

## 13 · 面试追问

**What if we had millions of requests?**
如果请求量达到百万级，如何避免每次都扫描所有日期？

> I’d use a dynamic segment tree with lazy propagation. I can query the peak occupancy over the requested nights, then add the room count only if the booking fits. Cancellation is a range subtraction.

动态开点线段树维护区间最大值和区间加法。先查入住区间的最大占用，确认加上申请间数后不超过容量，再做区间更新。日期上界为 U 时，每次树操作为 O(log U)。若树使用闭区间，更新范围应为 `[checkIn, checkOut - 1]`。

**What changes if two channels try to book the last room at the same time?**
如果两个渠道同时预订最后一间房呢？

> In this exercise, calls are sequential. In production, both channels must obtain a hold from the same authoritative inventory service before confirming a shared room. A separate availability check can go stale immediately.

本题保证单线程调用。多渠道共享库存时，检查和占用必须作为一个原子操作完成。各自运行一份独立日历，即使每份都通过所有单元测试，也可能对同一间房给出两次成功确认。

## 14 · 英文回答

**How would you explain your approach in thirty seconds?**
怎样在半分钟内说清解法？

> I record how many rooms enter or leave the calendar on each date. To try a booking, I update its two endpoints and scan the dates in order. The running total tells me how many rooms are occupied that night. If it exceeds capacity, I undo both changes. Otherwise, I store the booking by ID so I can cancel it later.

## 15 · 关联练习

先把订单写到两个日期端点，容量不足就回滚。只能撤销仍然有效的订单。

[729 我的日程安排表 I](<LT_0729_区间与扫描线_我的日程安排表_I.md>) · [731 我的日程安排表 II](<LT_0731_区间与扫描线_我的日程安排表_II.md>) · [732 我的日程安排表 III](<../../14_数据结构设计/02_容器与交互设计/LT_0732_数据结构设计_我的日程安排表_III.md>) · [TR01 最早可入住日期](<../../13_前后缀与差分/04_差分与事件累加/LT_TR01_前后缀与差分_最早可入住日期.md>)
