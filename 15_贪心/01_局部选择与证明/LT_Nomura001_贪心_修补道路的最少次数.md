# LT_Nomura001_贪心_修补道路的最少次数

[Java](<java/LTNomura001RepairRoad.java>) · [Python](<python/lt_nomura001_repair_road.py>) · [C++](<cpp/LTNomura001RepairRoad.cpp>)

**Nomura001** · Nomura 笔试复盘 · 建议 15 分钟 · 15_贪心 / 01_局部选择与证明

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> A road is represented by a string of dots and Xs. An X marks a pothole. Each repair covers exactly three consecutive positions within the road. Repairs may overlap, and covering a good section does no harm. What is the minimum number of repairs needed to fix every pothole?

用 `X` 表示坑洼，`.` 表示完好路面。每块补丁必须覆盖路面内**恰好连续三格**，可以与已有补丁重叠。覆盖好路不会损坏它。求修完所有坑洼所需的最少补丁数，无需返回补丁的位置。

- 输入有效，`3 ≤ s.length() ≤ 100000`，只包含 `X` 和 `.`。
- 下标从 0 开始。长度为 n 的路，合法补丁起点为 0 到 n−3，含两端。
- 没有坑时返回 0。即使只有最后一格是坑，也要用一块完整的三格补丁。

```java
public static int solutionByPainting(String s)
public static int solution(String s)
```

## 02 · 样例拆解

**例 1**　输入 `.X..X`，输出 `2`。坑在下标 1 和 4，相距三格，无法被同一块长度为三的补丁覆盖。

**例 2**　输入 `X.XXXXX.X.`，输出 `3`。依次遇到的未修坑在 0、3、6。三块补丁覆盖 0–2、3–5、6–8，最后一格 9 是好路。

**例 3**　输入 `XX.XXX..`，输出 `2`。第一块覆盖 0–2，第二块覆盖 3–5，余下两格都是好路。

**例 4**　输入 `XXXX`，输出 `2`。先覆盖 0–2，再覆盖 1–3。最后一格不能单独铺一块长度为一的补丁。

## 03 · 先想一个直接做法

**原思路为什么能得到正确答案？** 每次遇到坑，就将从当前位置 i 到 `min(i+3, n)` 之前的字符改成点。后续扫描会跳过已经修好的位置，因而每次真正处理的都是最左边尚未修好的坑。

看起来有个疑问，若 i 已经是最后一格，只改一格是否违反题意？此时真正的补丁可以铺在最后三格。它额外覆盖的左侧位置都已经处理过，再铺一次也不会改变结果。所以这段截断更新能正确模拟最后一次维修。

## 04 · 找到瓶颈

**原写法慢在哪里？** `toCharArray()` 和 `new String(chars)` 每次都要复制长度为 n 的内容。即使一块补丁只改三格，整条路全是坑时也要铺约 n/3 块，反复复制使最坏时间达到 O(n²)。这些临时对象还增加了垃圾回收压力。

## 05 · 推导算法

**方案一 · 修正原模拟写法 `solutionByPainting`**　开始时把路面复制到可修改的字符数组、列表或字符串副本中。每次遇到坑，取起点 `start = min(i, n-3)`，把从 start 到 start+2 的三格都改成点。以 `XXXX` 为例，第一次改下标 0、1、2，得到 `...X`。第二次走到下标 3，起点取 1，改下标 1、2、3，得到 `....`。复制一次花 O(n) 时间，之后每格至多触发三次写入，合计 O(n) 时间、O(n) 额外空间。

**方案二 · 跳过已修路段 `solution`**　令 i 指向下一格待检查的路面。好路让 `i += 1`。遇到坑则计数加一，直接 `i += 3`。i 只是扫描位置，允许越过字符串末尾，循环条件会在下一次读字符前终止。两种方案铺的补丁相同，跳过已修路段省去了路面副本，额外空间降为 O(1)。

**正确性证明 · 移动最优方案的第一块补丁**

设 i 是最左边尚未修好的坑。任何能修完剩余坑的最优方案，都有一块补丁覆盖 i。设这块补丁的起点是 a。它既要覆盖 i 又不能越过路尾，因此 `a ≤ i` 且 `a ≤ n-3`。

贪心选择起点 `g = min(i, n-3)`。把上述补丁从 a 向右移动到 g，仍会覆盖 i，右端也不会比原来更靠左。唯一可能失去覆盖的位置都在 i 左边，而那里已经没有待修的坑。因此替换后仍能修完所有剩余坑，补丁数不变。总有一个最优方案与这一步贪心选择一致。

如果 `i ≤ n-3`，这一步覆盖 i 到 i+2，下一次从 i+3 继续。若 `i > n-3`，这一步覆盖直到路尾的所有剩余位置，扫描可以结束。对每个剩余问题重复上述替换，最终得到的补丁总数就是最小值。

## 06 · 手动推演

再看例 1 的 `.X..X`。每一轮开始时，下标 i 左侧的坑都已修好。

| 当前下标 | 读到的字符 | 操作 | 下一步 |
|---:|---|---|---|
| 0 | . | 好路，向右走一格 | 检查 1 |
| 1 | X | 铺第一块，覆盖 1、2、3 | 跳到 4 |
| 4 | X | 到了末尾，第二块向左靠，覆盖 2、3、4 | 扫描结束 |

最后一块与第一块重叠了两格，仍然符合要求。

用模拟法核对，铺完第一块路面变成 `....X`，第二块覆盖下标 2～4，得到 `.....`。用跳步法核对，扫描位置依次为 0、1、4、7。最后的 7 是循环终止位置，算法不会读取这个下标。

## 07 · 分级提示

<details>
<summary>提示 1 · 最左边还没修的坑，能留到最后再管吗？</summary>

不管以什么顺序修路，最终都必须有一块补丁覆盖这个坑。先考虑这一块能放在哪些位置。

</details>

<details>
<summary>提示 2 · 左边都修好了，补丁往哪边放更划算？</summary>

在仍能覆盖当前坑的前提下，尽量向右放。这样它还能顺手覆盖更多尚未检查的位置。若右侧空间不足，就让补丁的右端恰好抵住路尾。

</details>

<details>
<summary>提示 3 · 必须把修过的位置都改成点吗？</summary>

不必。读到点就走一格，读到坑就计数并跳三格。若剩余不足三格，跳完直接退出，效果等同于最后一块贴着路尾铺。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将方法片段放入练习类，按 TODO 补齐并替换占位异常。用 `"XXXX"` 检查最后一格，预期需要 2 块补丁。

```java
public static int solution(String s) {
    int patches = 0;
    int i = 0;
    while (i < s.length()) {
        // 循环开始时，i 左边已经没有待修的坑。
        if (s.charAt(i) == '.') {
            // TODO 1：遇到好路，把 i 移到下一格，再开始下一轮。
            throw new UnsupportedOperationException("TODO 1");
        }
        // TODO 2：遇到最左侧未修的坑，更新补丁数并跳过覆盖的格子。
        // 若右边不足三格，想一想把完整补丁靠右边界铺，扫描应在哪里结束。
        throw new UnsupportedOperationException("TODO 2");
    }
    return patches;
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
public class LTNomura001RepairRoad {
    // 方案一，沿用模拟修路的思路。只复制一次，时间 O(n)，额外空间 O(n)。
    public static int solutionByPainting(String s) {
        char[] road = s.toCharArray();
        int n = road.length;
        int patches = 0;
        for (int i = 0; i < n; i++) {
            if (road[i] != 'X') {
                continue;
            }

            // 起点最晚是 n - 3，保证每次实际改写路面内连续三格。
            int start = Math.min(i, n - 3);
            for (int j = start; j < start + 3; j++) {
                road[j] = '.';
            }
            patches++;
        }
        return patches;
    }

    // 方案二，直接跳过修好的路段。时间 O(n)，额外空间 O(1)。
    public static int solution(String s) {
        int n = s.length();
        int patches = 0;
        int i = 0;

        // 每轮开始时，下标 i 左边的所有坑都已修好。
        while (i < n) {
            if (s.charAt(i) == '.') {
                // 好路不需要补丁，继续检查下一格。
                i++;
            } else {
                // 当前是最左边未修的坑。补丁向右尽量多覆盖两格。
                patches++;
                // 若不足三格，实际补丁贴着路尾铺。跳出范围即可结束扫描。
                i += 3;
            }
        }
        return patches;
    }

    private static void check(String road, int expected) {
        int painted = solutionByPainting(road);
        int actual = solution(road);
        if (painted != expected || actual != expected) {
            throw new AssertionError("length " + road.length()
                    + ", expected " + expected
                    + ", painting " + painted + ", jump " + actual);
        }
    }

    public static void main(String[] args) {
        check(".X..X", 2);
        check("X.XXXXX.X.", 3);
        check("XX.XXX..", 2);
        check("XXXX", 2);
        check("...", 0);
        check("..X", 1);
        check("X.X", 1);
        check("...XX", 1);
        check("XXX", 1);

        // 十万格全是坑，前 33333 块覆盖 99999 格，还剩一格。
        char[] road = new char[100000];
        java.util.Arrays.fill(road, 'X');
        check(new String(road), 33334);
        System.out.println("Nomura001 OK | .X..X -> painting " + solutionByPainting(".X..X")
                + ", jump " + solution(".X..X"));
    }
}
```

</details>

<details>
<summary>对照 Java 初稿（正确，但最坏时间为 O(n²)）</summary>

保留写题时的原始分支与自测。上面的版本用于练习和运行。

```java
public class RepairRoadSolution {

    public int repairRoadSolution(String s) {

        if (s == null) {
            return 0;
        }

        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            // if start with 'X'
            if (s.charAt(i) == 'X') {
                // handle consequent three characters within the right bound of array..
                for (int j = i; j < Math.min(i + 3, n); j++) {

                    // change character from X to .
                    char[] chars = s.toCharArray();
                    chars[j] = '.';
                    s = new String(chars);
                }

                // update repair count
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        RepairRoadSolution rrs = new RepairRoadSolution();

        String s1 = ".X..X";
        int count1 = rrs.repairRoadSolution(s1);
        System.out.println("repair " + s1 + "road, the count is=" + count1);

        String s2 = "X.XXXXX.X.";
        int count2 = rrs.repairRoadSolution(s2);
        System.out.println("repair " + s2 + "road, the count is=" + count2);

        String s3 = "XX.XXX..";
        int count3 = rrs.repairRoadSolution(s3);
        System.out.println("repair " + s3 + "road, the count is=" + count3);

        String s4 = "XXXX";
        int count4 = rrs.repairRoadSolution(s4);
        System.out.println("repair " + s4 + "road, the count is=" + count4);

    }

}
```

</details>

## 10 · 易错点与反例

- `ceil(坑数 / 3)` 只给出下界。例 1 虽然只有两个坑，但隔得太远，一块补丁不够。
- 用 `for` 循环时留意末尾的自动自增。遇到坑总共只前进三格，走四格会漏掉 `XXXX` 的最后一个坑。
- 检查条件用 `i < n`。写成 `i <= n - 3` 会漏掉只在最后两格出现的坑。

## 11 · 复杂度分析

设路面长度为 n。整条路都是坑时，补丁数等于 `ceil(n/3)`。

| 方法 | 最坏时间 | 峰值辅助空间 | 关键差异 |
|---|---|---|---|
| 反复把字符串转成数组再重建 | O(n²) | O(n) | 反复复制整条路 |
| 只在开始时复制一次字符数组 | O(n) | O(n) | 改写数组模拟维修 |
| 遇到坑直接跳三格 | O(n) | O(1) | 只维护下标和补丁数 |

## 12 · 解法与取舍

需要展示维修过程时，可以用 `solutionByPainting` 逐次观察路面。若题目只要求次数，`solution` 利用扫描位置表示进度，省去了整条路的副本。两者都能处理只剩一两格的结尾。

也可以用二者交叉验证。先枚举长度为 3～8 的短路面，比较两种结果，再检查十万格全为坑的输入，应返回 33334。

## 13 · 面试追问

**如果需要输出每一块补丁的真实起点，怎么改？** 遇到坑时，在跳步之前记录 `min(i, n-3)`。例如 `XXXX` 的起点序列为 `[0, 1]`。记录结果需要与补丁数量成正比的输出空间。

**如果每块补丁覆盖连续 k 格呢？**

当 `1 ≤ k ≤ n` 时，遇到坑计数并跳 k 格。真实铺设起点取 `min(i, n-k)`，保证整块补丁都在路面内。时间仍为 O(n)，辅助空间仍为 O(1)。

## 14 · 英文回答

**Why can you skip three cells after finding a pothole?**

> I start with the leftmost pothole that still needs repair. Every valid plan must cover it. Sliding that patch as far right as possible keeps this hole covered and can only improve coverage to its right. If fewer than three cells remain, I align the patch with the end of the road. This gives a linear scan with constant extra space.

**What if every patch must cover exactly k consecutive positions instead of three?**

> Yes, provided that k is between 1 and the road length. At the first uncovered pothole, I count one patch and skip k positions. Near the end, I place the patch flush with the right edge. The scan still takes linear time and constant extra space.

## 15 · 关联练习

遇到最左边的坑就覆盖三格。思路与 LeetCode 2027 相同，路尾要把补丁左移。

[2027 Minimum Moves to Convert String](https://leetcode.com/problems/minimum-moves-to-convert-string/) · [45 跳跃游戏 II](<LT_0045_贪心_跳跃游戏_II.md>) · [452 用最少数量的箭引爆气球](<../../12_区间与扫描线/02_调度与资源占用/LT_0452_区间与扫描线_用最少数量的箭引爆气球.md>)
