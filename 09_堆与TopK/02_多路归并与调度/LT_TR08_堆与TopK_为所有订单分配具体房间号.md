# LT_TR08_堆与TopK_为所有订单分配具体房间号

[Java](<java/LTTR08AssignHotelRooms.java>) · [Python](<python/lt_tr08_assign_hotel_rooms.py>) · [C++](<cpp/LTTR08AssignHotelRooms.cpp>)

**TR08** · Traveloka 模拟题 · 建议 40 分钟 · 09_堆与TopK / 02_多路归并与调度

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> You’re building a room assignment tool for a hotel. Each booking needs one room from check-in until check-out. A room can be reused on the day a guest checks out. Process bookings in order of arrival. If two guests arrive on the same day, serve the one listed first. Give each guest the lowest available room number, starting at 1. Open a new room only when all existing rooms are occupied. Can you return the room numbers in the original input order?

前台拿到一批**打乱顺序**的订单。现在要给每张订单写上具体房号。即使算出高峰需要 3 间房，也还得知道哪位客人住 1 号房。

```java
public static int[] assignRooms(int[][] bookings)
```

- `0 <= bookings.length <= 100000`。每行代表一张订单，每张订单恰好占用一间房，全程不换房。
- 日期为整数，`0 <= checkIn < checkOut <= 1_000_000_000`。区间左闭右开，住 `[1, 3)` 的客人住第 1、2 晚，第 3 天退房，当天可接下一位客人。
- 按入住日升序办理。同日入住时，原数组下标小的先办理。即便两张订单日期完全一样，也要分别分房。
- 房号从 1 连续递增，房间数量没有预设上限。有空房就给最小的空房号，没空房才启用下一个新房号。
- 返回 `answer[i]` 表示输入中第 `i` 张订单的房号，订单下标从 0 开始。空输入返回空数组。

## 02 · 样例拆解

```text
bookings = [[5, 7], [1, 5], [1, 3], [5, 6], [2, 8]]
answer   = [1, 1, 2, 2, 3]
```

先看第 5 天。2 号房早在第 3 天就空了，1 号房今天才退。新客人应该先拿哪一间？题目按**房号**选，所以先给 1 号。这也是整道题最容易写错的地方。

| 输入 bookings | 返回的房号 | 观察重点 |
|---|---|---|
| `[]` | `[]` | 没有订单 |
| `[[1,2],[2,3],[3,4]]` | `[1,1,1]` | 同一间房当天退、当天住 |
| `[[7,10],[7,8],[7,9]]` | `[1,2,3]` | 同日入住按原下标办理 |
| `[[3,5],[1,4],[1,4],[4,6]]` | `[3,1,2,1]` | 日期相同的两张订单各占一间 |

## 03 · 先想一个直接做法

排好订单，记录每间房下次可用的日期。有人入住时从 1 号房开始找，第一个可用日期不晚于入住日的房间就是答案。如果没有找到可用的房间，就在末尾新增一个房号。

## 04 · 找到瓶颈

若所有人同时入住，第 1 位检查 0 间，第 2 位检查 1 间，最后一位检查 `n - 1` 间。累计最坏时间为 `O(n²)`，空间为 `O(n)`。这个方法适合小样例，也适合拿来验证优化后的算法。

前台反复查询两件事。第一，哪些房间到今天为止已经退房？第二，在所有可用房间里，哪一间编号最小？如果只按退房日排序，最早退房的 2 号房就会排在今天刚退的 1 号房之前。

## 05 · 推导算法

**分别找最早退房日和最小空房号。** 只有入住顺序在开始时就确定。随着客人入住和退房，在住房间与空房的集合一直在变。

| 变量 | 存什么 | 每次要知道什么 |
| --- | --- | --- |
| `order` | 按入住日、原下标排序的订单下标 | 接下来给谁办入住 |
| `busy` | 按退房日排列的小顶堆，元素为 `{退房日, 房号}` | 有没有可以归还的房 |
| `free` | 按房号排列的小顶堆 | 最小的空房号是多少 |
| `nextId` | 从 1 开始的整数 | 全满时新房用几号 |

Java 中，`busy.peek()[0]` 只看最早退房日。`busy.poll()` 才会把这条记录取走。每取走一条，就把它的房号交给 `free`。即使几位客人同日退房，全部归还后才选房，谁先出 `busy` 都不影响结果。

1. 用 `while` 检查 `busy.peek()[0] <= checkIn`，每次把 `busy.poll()[1]` 放进 `free`。先判断堆非空。
2. 如果 `free` 还有房号，取出最小的一个。否则使用 `nextId`，然后让它加一。
3. 写入 `answer[i]`，把这次的 `{checkOut, room}` 压入 `busy`。

**房号符合要求。** 每次选房前，循环已将退房日小于或等于入住日的房间全部移入 `free`。此时每个已启用的房号恰好出现一次，要么在 `busy` 中仍被占用，要么在 `free` 中可以分配。若 `free` 非空，堆顶就是可用的最小房号，且小于所有未启用的房号。若为空，最小可用编号就是 `nextId`。分配后将新入住记录放回 `busy`，这间房在退房前无法再分配。

**房间总数也最少。** 假设第一次开第 `k` 间房时，前 `k - 1` 间都有人住，加上新客人，当晚至少有 `k` 位客人同时入住。任何合法方案都需要至少 `k` 间。每次开新房都能找到这个下界，所以最终启用的房间数恰好等于入住高峰。

## 06 · 手动推演

输入为 `[[5,7],[1,5],[1,3],[5,6],[2,8]]`。按入住日、原下标排序后的处理顺序为 `[1,2,4,0,3]`。比较第 4、5 次办理时 `free` 的变化。

| 办理顺序 | 原下标 | 住宿区间 | 本次办理前归还的房号 | 选房前的空房号 | 写入答案 |
| --- | --- | --- | --- | --- | --- |
| 1 | 1 | `[1, 5)` | 无 | 无 | `answer[1] = 1` |
| 2 | 2 | `[1, 3)` | 无 | 无 | `answer[2] = 2` |
| 3 | 4 | `[2, 8)` | 无 | 无 | `answer[4] = 3` |
| 4 | 0 | `[5, 7)` | 先归还 2，再归还 1 | 1、2 | `answer[0] = 1` |
| 5 | 3 | `[5, 6)` | 无 | 2 | `answer[3] = 2` |

第 3 天无人入住，可以等到第 5 天有人到店时，再一次性处理积累的退房。按办理顺序读出来是 `[1, 2, 3, 1, 2]`，按原下标读才是 `[1, 1, 2, 2, 3]`。

## 07 · 分级提示

先遮住后面的解答。每次只打开一条提示，试着写出对应的几行代码。

<details>
<summary>提示 1 · 排完序后，我怎么知道这是谁的订单？</summary>

保留原来的 `bookings`。另建一个下标数组 `order = [0, 1, 2, 3, 4]`，按入住日、原下标依次比较。样例排序后是 `[1, 2, 4, 0, 3]`。处理到 `i` 时读 `bookings[i]`，写 `answer[i]`。

</details>

<details>
<summary>提示 2 · 日期可能到十亿，有必要每天查一次退房吗？</summary>

只在客人入住前检查。把每位在住客人的退房日和房号绑在一起。若最早的退房日都晚于今天，就没有别的房间需要释放。哪种数据结构能让你随时看到最早的退房日？

</details>

<details>
<summary>提示 3 · 最早退的房，房号也一定最小吗？</summary>

回想样例第 5 天。按退房日找到的第一间房是 2 号，但正确选择是 1 号。把所有已退房的房号放进另一个按房号排序的小顶堆，再取堆顶。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将此片段放入类中，按 TODO 补齐方法体。文件顶部可加 `import java.util.*;`。

```java
public static int[] assignRooms(int[][] bookings) {
    int n = bookings.length;
    int[] answer = new int[n];
    Integer[] order = new Integer[n];
    // TODO 填入原下标，按入住日和原下标排序。
    // TODO 分别维护最早退房的记录和可用的最小房号。
    int nextId = 1;
    for (int i : order) {
        int checkIn = bookings[i][0], checkOut = bookings[i][1];
        // TODO 释放截至入住日已经退房的全部房间。
        // TODO 选择房号，更新退房记录，按原下标填写答案。
    }
    return answer;
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
import java.util.Arrays;
import java.util.PriorityQueue;

public class LTTR08AssignHotelRooms {
    public static int[] assignRooms(int[][] bookings) {
        int n = bookings.length;
        int[] answer = new int[n];

        // 1. 只排序原下标。同一天到店的订单，原下标小的先选房。
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (i, j) -> {
            int byDate = Integer.compare(bookings[i][0], bookings[j][0]);
            return byDate != 0 ? byDate : Integer.compare(i, j);
        });

        // 2. 两个堆分别回答“谁最早退房”和“哪间空房的编号最小”。
        // busy 的每个元素是 {退房日, 房号}。同日退房的先后顺序不影响结果。
        PriorityQueue<int[]> busy = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> free = new PriorityQueue<>();
        int nextId = 1;

        for (int i : order) {
            int checkIn = bookings[i][0];
            int checkOut = bookings[i][1];

            // 3. 退房当天即可复用。把已退的房间全部归还，再比较房号。
            while (!busy.isEmpty() && busy.peek()[0] <= checkIn) {
                int[] finished = busy.poll();
                free.offer(finished[1]);
            }

            // 4. 旧房号都小于 nextId，只有旧房全满时才开新房。
            int room = free.isEmpty() ? nextId++ : free.poll();

            // 5. 按原下标写答案，并记住这间房下一次何时可用。
            answer[i] = room;
            busy.offer(new int[]{checkOut, room});
        }
        return answer;
    }

    private static void check(int[][] bookings, int[] expected) {
        int[] actual = assignRooms(bookings);
        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError("Expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }
    }

    public static void main(String[] args) {
        // 示例覆盖乱序、同日到店，以及最早退房的房号未必最小。
        int[][] sample = {{5, 7}, {1, 5}, {1, 3}, {5, 6}, {2, 8}};
        check(sample, new int[]{1, 1, 2, 2, 3});
        System.out.println("Sample: " + Arrays.toString(assignRooms(sample)));

        check(new int[0][2], new int[0]);
        check(new int[][]{{42, 43}}, new int[]{1});
        check(new int[][]{{1, 2}, {2, 3}, {3, 4}}, new int[]{1, 1, 1});
        check(new int[][]{{7, 10}, {7, 8}, {7, 9}}, new int[]{1, 2, 3});
        check(new int[][]{{1, 3}, {1, 2}, {3, 7}, {4, 5}}, new int[]{1, 2, 1, 2});
        check(new int[][]{{3, 5}, {1, 4}, {1, 4}, {4, 6}}, new int[]{3, 1, 2, 1});
        check(new int[][]{{999_999_999, 1_000_000_000}, {1, 2}}, new int[]{1, 1});
        System.out.println("All 8 tests passed.");
    }
}
```

</details>

## 10 · 易错点与反例

| 写法 | 能暴露问题的例子 | 应该怎么改 |
| --- | --- | --- |
| 退房条件写成 `<` | `[[1, 2], [2, 3]]` 应返回 `[1, 1]` | 当天退房可以当天入住，用 `<=` |
| 归还房间只用一次 `if` | 样例第 5 天先归还 2 号，漏掉 1 号 | 用 `while` 释放所有到期房间，再取最小房号 |
| 同日入住时让早退房的人先选 | `[[7, 10], [7, 8]]` 应返回 `[1, 2]` | 第二排序条件用原下标 |
| 按办理顺序追加答案 | `[[3, 5], [1, 4]]` 应返回 `[2, 1]` | 保留下标，直接写 `answer[i]` |
| 只用差分数组求入住人数 | 第 5 天有两间房可用，人数无法告诉你它们的编号 | 保留房号与退房日的对应关系 |

## 11 · 复杂度分析

设 `n` 为订单数。逐间检查的最坏时间为 `O(n²)`，辅助空间为 `O(n)`。使用两个小顶堆时，排序耗时 `O(n log n)`。每张订单进入 `busy` 一次，至多退出一次，对应的房号至多归还一次。内层 `while` 累计执行不超过 `n` 次。设高峰同时使用 `r` 间房，两个堆的操作共耗时 `O(n log(r + 1))`。总时间 `O(n log n)`，两个堆合计空间 `O(r)`，加上下标数组和排序使用的空间，总辅助空间 `O(n)`。

## 12 · 解法与取舍

如果面试官只问高峰时需要多少间房，差分扫描或一个退房日小顶堆就能解决。要求输出所有订单的具体房号时，还需要记录谁用了哪间房，并维护当前最小可用房号。

| 要求 | 合适的数据结构 | 关键区别 |
|---|---|---|
| 只求最少房间数 | 退房日小顶堆 | 记录同时在住人数的峰值 |
| 给每单分配最小房号 | 退房日堆与空房号堆 | 每次分配前先归还全部到期房号 |
| 房间固定且允许延后入住 | 空房号堆与按退房日、房号排序的在住堆 | 满房时要确定最早可复用的房间，退房日相同再比较编号 |

与 LC 1942 同样需要最小可用编号。本题还规定了同日入住的顺序，房号从 1 开始，要求按原顺序返回全部房号。

## 13 · 面试追问

**Q1. Why do you need two heaps?** 为什么要用两个堆？

> One heap tells me which rooms have become available. The other tells me which available room has the lowest number. The first room to become free may have a higher number.

一个按退房时间找可用房，另一个按房号选房。可以用样例第 5 天解释这两个顺序为什么不同。

**Q2. How do you know you’re using the minimum number of rooms?** 怎么证明房间总数最少？

> I only open a new room when all the existing rooms are occupied. At that moment, the new guest needs one more room, no matter how we assigned the earlier bookings.

每次新增房间时，当晚同时在住的人数就证明必须加一间。

**Q3. What if we only need the number of rooms?** 如果只问最少需要多少间房呢？

> I’d keep just a min-heap of check-out dates. Before each arrival, I’d remove all guests who have checked out. Then I’d add the new check-out date and track the largest heap size.

只求数量时，按入住日处理，清理已退房的记录后加入当前订单，记下堆大小的历史最大值。

## 14 · 英文回答

> I sort the booking indices by check-in date, breaking ties by their original positions. Before each arrival, I release every room whose check-out date is today or earlier. A second min-heap gives me the smallest available room number. If it’s empty, I open the next room. I store the result at the booking’s original index. Sorting and heap operations take O(n log n) time overall.

## 15 · 关联练习

1942 只问一个人的座位。这里要处理同日到店，分配最小空房号，按输入顺序返回全部结果。

[253 会议室 II](<../../12_区间与扫描线/02_调度与资源占用/LT_0253_区间与扫描线_会议室_II.md>) · [1942 最小未被占据椅子的编号](<../01_TopK与选择/LT_1942_堆与TopK_最小未被占据椅子的编号.md>) · [2402 会议室 III](<LT_2402_堆与TopK_会议室_III.md>)
