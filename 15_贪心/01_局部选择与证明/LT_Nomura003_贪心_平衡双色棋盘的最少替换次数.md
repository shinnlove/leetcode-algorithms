# LT_Nomura003_贪心_平衡双色棋盘的最少替换次数

[Java](<java/LTNomura003BalanceBoard.java>) · [Python](<python/lt_nomura003_balance_board.py>) · [C++](<cpp/LTNomura003BalanceBoard.cpp>)

**Nomura003** · Nomura 笔试复盘 · 建议 35 分钟 · 15_贪心 / 01_局部选择与证明

题意为练习整理。想先独立完成，读完样例后跳到第 07 节，逐层打开提示和练习骨架。

## 01 · 读懂题目

> You’re given a board with two rows of equal length. Each cell is red, white, or empty. In one move, you can paint an empty cell red or white. You may leave some cells empty. What’s the fewest moves needed to make every row and every column contain as many red cells as white cells? Return -1 if it’s impossible.

两行字符串组成一块棋盘。`R` 表示红格，`W` 表示白格，`?` 表示空格。一次操作可以把**一个**空格涂成红色或白色。要让每一行、每一列都分别满足红格数等于白格数，并使操作次数最少。

```java
public static int solution(String row1, String row2)
```

- 两个字符串等长，长度 `1 <= n <= 100000`，都只含 `R`、`W`、`?`。下标相同的两个字符组成一列。
- 已有颜色不能改动。空格允许保留，不计入红格数或白格数。
- 允许红白各有 0 格。例如，一列上下都是 `?`，它已经平衡。
- 返回最少涂色次数。无法满足所有条件时返回 `-1`。无需返回涂色后的棋盘。

先试一列。上面是 `R`，下面是 `W`，这一列平衡。但两行各只有一个有颜色的格子，每行都不平衡。棋盘只有这一列时，没有空格再调整，所以答案是 `-1`。

## 02 · 样例拆解

| 第一行 | 第二行 | 最少次数 | 为什么 |
| --- | --- | --- | --- |
| `W?WR?` | `R??W?` | `3` | 第 3 列补一格，再启用一个空列补两格 |
| `R?R??` | `??W??` | `5` | 第 1 列补一格，第一行多出两个红格，需要再启用两个空列 |
| `RR?` | `?R?` | `-1` | 第 2 列上下都是固定的红格 |
| `WWW??` | `RRR??` | `-1` | 第一行多出三个白格，只有两个空列可用 |
| `?RW?WR` | `?WR?RW` | `0` | 每行红白各两个，两个空列原样保留 |

## 03 · 先想一个直接做法

**先用小棋盘验证直觉。** 如果棋盘里有 `q` 个问号，每个问号都有保留、填红、填白三种选择。对每种结果检查所有行列，取合法结果中的最小改动数。直接做的时间复杂度为 `O(n · 3^q)`。这个方法适合在小棋盘上核对答案。

**逐行计数** `solutionByCounts`

可以倒过来算。每行原有几个问号，最后能保留几个问号？两者之差就是这一行要涂色的格数。

1. **涂色前**分别统计两行的原始问号数 `initialQuestionsTop`、`initialQuestionsBottom`。即使这个问号接下来必须填色，也要先计入原始数量。
2. **补完单问号列后**，分别统计两行各有多少红格和白格，记作 `topRed`、`topWhite`、`bottomRed`、`bottomWhite`。此时两行各剩 `free` 个空格，它们都来自双问号列。
3. 每行要补的颜色数量等于该行红白数量之差的绝对值。用 `free` 减去这个数，就得到这一行最多可以保留的问号数量。任何一行的结果为负数时都返回 `-1`。

把第一组样例代进去，单问号列补完时两行的颜色分别是 `W?WR?` 和 `R?RW?`。

| 行 | 原始问号 | 补完单问号列后的红、白格数 | 可用空格 | 仍需补色 | 最终保留问号 | 本行总操作 |
| --- | --- | --- | --- | --- | --- | --- |
| 上行 | 2 | 1 红、2 白 | 2 | 1 红 | 1 | 2 − 1 = 1 |
| 下行 | 3 | 2 红、1 白 | 2 | 1 白 | 1 | 3 − 1 = 2 |

合计涂色 `1 + 2 = 3` 次。下行原来有 3 个问号，补完单问号列后才剩下 2 个。若把这两个阶段的问号数混用，就会漏算第 3 列的操作。

## 04 · 找到瓶颈

当问号数量增加时，穷举增长很快。仅 20 个问号就有 3,486,784,401 种填法。先利用每列只有两格这一条件，就能大幅减少分支。

逐行计数已经可以在线性时间内求解。接下来还有两个容易混淆的地方。第一，计算代价时要区分最初的问号和补完单问号列后剩余的问号。第二，能否确定两行选中的空格总能落在同一批列上？观察非空列上下颜色的对应关系即可回答。

## 05 · 推导算法

**两种写法都先保证每列平衡。** 逐列读入时，直接推断单问号列中缺失的颜色，无需复制棋盘。这张表覆盖所有九种上下组合。

| 列的输入 | 列的处理 | 增加的必填次数 | 第一行差值变化 |
| --- | --- | --- | --- |
| `RR`、`WW` | 固定同色，立即返回 `-1` | — | — |
| `RW`、`R?`、`?W` | 都会成为 `RW` | 原本有问号就加 1 | `+1` |
| `WR`、`W?`、`?R` | 都会成为 `WR` | 原本有问号就加 1 | `-1` |
| `??` | 暂时保留，将 `free` 加一 | 0 | 0 |

逐行计数之后，可以观察到两条恒等关系。

- 每个已确定的列恰好有一红一白，所以 `topRed == bottomWhite`、`topWhite == bottomRed` 必然成立。两行需要补的格数相同，颜色相反，可以选择同一批空列。无需再写跨行判断。
- 单问号列各贡献一个问号，空列各贡献两个问号。因此两行初始问号总数为 `forced + 2 * free`。

只记录第一行的 `diff = topRed - topWhite` 即可。两行最终保留的问号总数为 `2 * (free - abs(diff))`。从原始问号总数中减去它，正好得到 `forced + 2 * abs(diff)`。

扫完后，令 `need = abs(diff)`。若 `need > free`，就没有足够的空列，返回 `-1`。否则答案为 `forced + 2 * need`。

**最少操作数的证明**

1. **必填部分没有选择。** 每个单问号列都必须补一格，否则该列永远无法平衡。于是任何可行方案都至少要做 `forced` 次操作。做完这些操作，所有非空列的上下颜色已经确定。
2. **剩余操作有下界。** 每个双问号列要么保留，要么同时涂两格。涂满一列只能让第一行的差值增加或减少 1。要把差值从 `diff` 变为 0，至少要启用 `abs(diff)` 个空列，每列花两次操作。若空列数不足，无法完成。
3. **这个下界可以达到。** 当 `diff > 0`，就在所需数量的空列中填上白下红。当 `diff < 0`，就填上红下白。其余空列原样保留。这样每列都合法，第一行的差值变为零，第二行也自动平衡。若一开始 `diff = 0`，自然无需启用空列。

## 06 · 手动推演

先只管每一列。给每个已经确定颜色的上格记分，红色记 `+1`，白色记 `-1`。将第一行的累计分记作 `diff`。正数表示红格多，负数表示白格多，零表示平衡。

下表按从左到右的顺序读列，两字符依次表示上格和下格。最后三列都是**处理到当前列为止的累计值**。

| 第几列 | 原始上下格 | 这一列怎么处理 | 必填格数 | 空列数 | 第一行 diff |
| --- | --- | --- | --- | --- | --- |
| 1 | `WR` | 上白下红，已平衡 | 0 | 0 | -1 |
| 2 | `??` | 暂时保留 | 0 | 1 | -1 |
| 3 | `W?` | 下格只能填 `R` | 1 | 1 | -2 |
| 4 | `RW` | 上红下白，已平衡 | 1 | 1 | -1 |
| 5 | `??` | 暂时保留 | 1 | 2 | -1 |

补完第 3 列后，第一行有 1 红、2 白，第二行有 2 红、1 白。第一行缺红，第二行恰好缺白。在第 2 列填入上红下白就能同时解决，最后一列可以不动。

| 阶段 | 第一行 | 第二行 | 累计操作 |
| --- | --- | --- | --- |
| 原始棋盘 | `W?WR?` | `R??W?` | 0 |
| 补第 3 列的下格 | `W?WR?` | `R?RW?` | 1 |
| 再补第 2 列的上下两格 | `WRWR?` | `RWRW?` | 3 |

为什么不能只涂两格？第 3 列的下格必须涂。再涂一格虽然可以补平某一行，却会让原本空着的那一列变成一格有颜色、一格空白。因此还得在同列补上另一种颜色。

## 07 · 分级提示

<details>
<summary>提示 1 · 最终合法的一列有哪些样子？</summary>

每列只有两格，红白数可以都是 0，也可以都是 1。逐一写出来，合法结果只有 `??`、`RW`、`WR` 三种。再思考哪些输入绝不可能变成这三种形式。

</details>

<details>
<summary>提示 2 · 哪些操作无论怎么做都省不掉？</summary>

如果某列只有一个问号，那一格只能补成与另一个格子相反的颜色。每遇到一列这样的情况，必填操作数 `forced` 加一。双问号列暂时不动，记录有多少列可供调整。

</details>

<details>
<summary>提示 3 · 两行各维护一个差值，有必要吗？</summary>

对一列 `RW`，第一行的红白差加一，第二行的红白差减一。对 `WR` 则刚好反过来。只要各列合法，两行的差值之和就一定是零。维护第一行的差值就足够了。

例如第一行多两个红格，就挑两个空列，都填成上白下红。每列用两次操作，让第一行的差值减少一，第二行的差值增加一。如果空列不足两个，任何填法都无法平衡。把这个结论推广到任意正负差值。

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 Java 练习骨架</summary>

将方法片段放入练习类，按 TODO 补齐并替换占位异常。用上行 `"R?"`、下行 `"W?"` 试算，预期需要涂 2 格。

```java
public static int solution(String row1, String row2) {
    int forced = 0; // 必须填色的单问号格数
    int free = 0;   // 暂时保留的双问号列数
    int diff = 0;   // 补完必填格后，第一行的红格数减白格数
    for (int i = 0; i < row1.length(); i++) {
        char top = row1.charAt(i);
        char bottom = row2.charAt(i);
        // TODO 1：先单独处理双问号列，再判断已固定的同色列能否补救。
        // TODO 2：若只有一个问号，推断这一列的最终颜色，并记录代价。
        // TODO 3：根据第一行的最终颜色更新 diff，想一想第二行的差值。
    }
    // TODO 4：空列能否消除全部差值？若不能则返回 -1。
    // TODO 5：一列上下都空时，要填几格才能既调整行差值又保持列平衡？
    throw new UnsupportedOperationException("TODO 5");
}
```

</details>

## 09 · 完整实现

<details>
<summary>展开完整 Java 实现与自测</summary>

复制到同名文件即可独立运行。仓库内的源码另有对应专题的包声明。

```java
public class LTNomura003BalanceBoard {
    // 推荐写法。用必填次数和第一行的差值直接计算最优解。
    public static int solution(String row1, String row2) {
        int forced = 0; // 只有一个问号的列，每列必须填一格
        int free = 0;   // 两格都是问号的列，可以留空
        int diff = 0;   // 按列补完必填格后，第一行的红格数减白格数

        for (int i = 0; i < row1.length(); i++) {
            char top = row1.charAt(i);
            char bottom = row2.charAt(i);

            // 1. 两格都空时，本列已经平衡，先保留给最后调节行差值。
            if (top == '?' && bottom == '?') {
                free++;
                continue;
            }

            // 2. 排除双问号后，两个字符相等只能是 RR 或 WW，无法修改。
            if (top == bottom) {
                return -1;
            }

            // 3. 单问号必须补成另一种颜色。只需推断上格的最终颜色。
            if (top == '?') {
                top = bottom == 'R' ? 'W' : 'R';
                forced++;
            } else if (bottom == '?') {
                forced++;
            }

            // 4. 此列上下颜色相反，第二行的差值始终是第一行的相反数。
            diff += top == 'R' ? 1 : -1;
        }

        // 5. 启用一个空列必须同时填两格，且最多消除 1 点行差值。
        int need = Math.abs(diff);
        return need > free ? -1 : forced + 2 * need;
    }

    // 保留逐行计数的思路。先数原来的问号，再减掉最后可以留下的问号。
    public static int solutionByCounts(String row1, String row2) {
        int initialQuestionsTop = 0, initialQuestionsBottom = 0;
        int topRed = 0, topWhite = 0, bottomRed = 0, bottomWhite = 0;
        int free = 0;

        for (int i = 0; i < row1.length(); i++) {
            char top = row1.charAt(i);
            char bottom = row2.charAt(i);

            // 1. 先统计原始问号，避免漏掉接下来被强制填色的那一格。
            if (top == '?') {
                initialQuestionsTop++;
            }
            if (bottom == '?') {
                initialQuestionsBottom++;
            }

            // 2. 保留空列，拒绝固定同色列，补出单问号列的唯一合法颜色。
            if (top == '?' && bottom == '?') {
                free++;
                continue;
            }
            if (top == bottom) {
                return -1;
            }
            if (top == '?') {
                top = bottom == 'R' ? 'W' : 'R';
            } else if (bottom == '?') {
                bottom = top == 'R' ? 'W' : 'R';
            }

            // 3. 此时两个格子都有颜色，分别记录两行的红白数量。
            if (top == 'R') {
                topRed++;
            } else {
                topWhite++;
            }
            if (bottom == 'R') {
                bottomRed++;
            } else {
                bottomWhite++;
            }
        }

        // 4. 空列在每行各提供一个空格。补齐红白差值后，其余空格可保留。
        int remainingTop = free - Math.abs(topWhite - topRed);
        int remainingBottom = free - Math.abs(bottomWhite - bottomRed);
        if (remainingTop < 0 || remainingBottom < 0) {
            return -1;
        }

        // 5. 每行填色次数 = 该行原有问号数 - 最终保留问号数。
        return (initialQuestionsTop - remainingTop)
                + (initialQuestionsBottom - remainingBottom);
    }

    private static void check(String row1, String row2, int expected) {
        int actual = solution(row1, row2);
        int byCounts = solutionByCounts(row1, row2);
        if (actual != expected || byCounts != expected) {
            throw new AssertionError(row1 + " / " + row2 + " expected "
                    + expected + ", solution=" + actual + ", solutionByCounts=" + byCounts);
        }
    }

    public static void main(String[] args) {
        // 题目给出的五组样例。
        check("W?WR?", "R??W?", 3);
        check("R?R??", "??W??", 5);
        check("RR?", "?R?", -1);
        check("WWW??", "RRR??", -1);
        check("?RW?WR", "?WR?RW", 0);
        System.out.println("Sample: " + solution("W?WR?", "R??W?"));

        // 单列、全部留空、上下各有一格必填、空列刚好够用、固定同色。
        check("?", "?", 0);
        check("R", "W", -1);
        check("???", "???", 0);
        check("?W", "W?", 2);
        check("R?", "W?", 2);
        check("W?", "R?", 2);
        check("W", "W", -1);
        System.out.println("All 12 tests passed for both solutions.");
    }
}
```

</details>

<details>
<summary>对照 Java 初稿（正确，可删去重复的行间校验）</summary>

保留写题时的原始分支与自测。上面的版本用于练习和运行。

```java
public class ReplaceBalanceCharacterSolution {

    public int replaceBalanceCharacterSolution(String row1, String row2) {

        if (row1 == null || row2 == null || row1.length() != row2.length()) {
            // cannot balanced
            return -1;
        }

        int len = row1.length();

        // statistic indicators:
        int firstRowWCount = 0;
        int firstRowRCount = 0;
        int firstRowQuestionOriginCount = 0;
        int firstRowQuestionRemainCount = 0;

        int secondRowWCount = 0;
        int secondRowRCount = 0;
        int secondRowQuestionOriginCount = 0;
        int secondRowQuestionRemainCount = 0;

        // do statistic and basic change one
        for (int i = 0; i < len; i++) {

            // 三种情况

            if (row1.charAt(i) == 'W') {
                // case 'W'

                firstRowWCount += 1;

                if (row2.charAt(i) == 'W') {
                    // same character on the same column string cannot be balanced.
                    return -1;
                } else if (row2.charAt(i) == 'R') {

                    secondRowRCount += 1;

                    // already balanced this column, continue;
                    continue;
                } else {
                    // there is a ?
                    secondRowQuestionOriginCount += 1;

                    // todo: change the character to R

                    // do statistic
                    secondRowRCount += 1;
                }

            } else if (row1.charAt(i) == 'R') {
                // case 'R'

                firstRowRCount += 1;

                if (row2.charAt(i) == 'R') {
                    // same character on the same column string cannot be balanced.
                    return -1;
                } else if (row2.charAt(i) == 'W') {

                    secondRowWCount += 1;

                    // already balanced this column, continue;
                    continue;
                } else {
                    // there is a ?
                    secondRowQuestionOriginCount += 1;

                    // todo: change the character to W

                    // do statistic
                    secondRowWCount += 1;
                }

            } else {
                // case ?
                firstRowQuestionOriginCount += 1;

                // just count

                if (row2.charAt(i) == 'R') {

                    secondRowRCount += 1;

                    // todo: change first row the character from ? to W

                    firstRowWCount += 1;

                } else if (row2.charAt(i) == 'W') {

                    secondRowWCount += 1;

                    // todo: change first row the character from ? to R

                    firstRowRCount += 1;

                } else {
                    secondRowQuestionOriginCount += 1;

                    // both case ? then both plus
                    firstRowQuestionRemainCount += 1;
                    secondRowQuestionRemainCount += 1;
                }

            }

        }

        // final statistic:

        int W2R1stDiffCount = firstRowWCount - firstRowRCount;
        int W2R2ndDiffCount = secondRowWCount - secondRowRCount;

        if (Math.abs(W2R1stDiffCount) > firstRowQuestionRemainCount
            || Math.abs(W2R2ndDiffCount) > secondRowQuestionRemainCount) {
            // either row characters' diff are so many that cannot balanced
            return -1;
        } else {
            if (W2R1stDiffCount > 0) {
                // first row W more than R

                // do balance
                firstRowRCount = firstRowWCount;
                firstRowQuestionRemainCount = firstRowQuestionRemainCount - W2R1stDiffCount;

            } else if (W2R1stDiffCount < 0) {
                // first row W less than R

                // do balance
                firstRowWCount = firstRowRCount;
                firstRowQuestionRemainCount = firstRowQuestionRemainCount + W2R1stDiffCount;
            }

            if (W2R2ndDiffCount > 0) {
                // second row W more than R

                // do balance
                secondRowRCount = secondRowWCount;
                secondRowQuestionRemainCount = secondRowQuestionRemainCount - W2R2ndDiffCount;

            } else if (W2R2ndDiffCount < 0) {
                // first row W less than R

                // do balance
                secondRowWCount = secondRowRCount;
                secondRowQuestionRemainCount = secondRowQuestionRemainCount + W2R2ndDiffCount;
            }
        }

        // global check:

        int eachRowWDiff = firstRowWCount - secondRowWCount;

        if (eachRowWDiff > 0) {
            // first row has more W

            // second row needs balance such W, also with R
            secondRowQuestionRemainCount = secondRowQuestionRemainCount - eachRowWDiff * 2;

        } else if (eachRowWDiff < 0) {
            // second row has more W

            // first row needs balance such W, also with R
            firstRowQuestionRemainCount = firstRowQuestionRemainCount + eachRowWDiff * 2;

        }

        int eachRowRDiff = firstRowRCount - secondRowRCount;

        if (eachRowRDiff > 0) {
            // first row has more R

            // second row needs balance such R, also with W
            secondRowQuestionRemainCount = secondRowQuestionRemainCount - eachRowRDiff * 2;

        } else if (eachRowRDiff < 0) {
            // second row has more R

            // first row needs balance
            firstRowQuestionRemainCount = firstRowQuestionRemainCount + eachRowRDiff * 2;
        }

        // either row doesn't have so many question marks for such replacements.
        if (firstRowQuestionRemainCount < 0 || secondRowQuestionRemainCount < 0) {
            return -1;
        }

        return firstRowQuestionOriginCount - firstRowQuestionRemainCount
               + secondRowQuestionOriginCount - secondRowQuestionRemainCount;
    }

    public static void main(String[] args) {

        ReplaceBalanceCharacterSolution rbc = new ReplaceBalanceCharacterSolution();

        String row11 = "W?WR?";
        String row12 = "R??W?";

        int result1 = rbc.replaceBalanceCharacterSolution(row11, row12);

        if (result1 == 0) {
            System.out.println("The string character is balanced.");
        } else if (result1 == -1) {
            System.out.println("The string character cannot balanced.");
        } else {
            System.out.println("To balance this string need " + result1 + " times replacements.");
        }

        String row21 = "R?R??";
        String row22 = "??W??";

        int result2 = rbc.replaceBalanceCharacterSolution(row21, row22);

        if (result2 == 0) {
            System.out.println("The string character is balanced.");
        } else if (result2 == -1) {
            System.out.println("The string character cannot balanced.");
        } else {
            System.out.println("To balance this string need " + result2 + " times replacements.");
        }

        String row31 = "?RW?WR";
        String row32 = "?WR?RW";

        int result3 = rbc.replaceBalanceCharacterSolution(row31, row32);

        if (result3 == 0) {
            System.out.println("The string character is already balanced.");
        } else if (result3 == -1) {
            System.out.println("The string character cannot balanced.");
        } else {
            System.out.println("To balance this string need " + result3 + " times replacements.");
        }
    }

}
```

</details>

## 10 · 易错点与反例

| 常见误判 | 检查用例 | 修正方式 |
| --- | --- | --- |
| 先判断上下相同就返回 `-1` | `?` 和 `?` 的答案是 `0` | 先识别双问号，再检查同色 |
| 只统计上行原有的颜色 | `?W` 和 `W?` 的答案是 `2` | 第一列上格被迫填红，应计入第一行差值 |
| 以为每列平衡就够了 | `R` 和 `W` 的答案是 `-1` | 还要检查两行能否平衡 |
| 忘了按格计费 | `R?` 和 `W?` 的答案是 `2` | 每启用一个空列需要涂两格 |
| 认为奇数列一定无解 | 第一组有 5 列，答案是 `3` | 空列可以保留，行内有颜色的格数才需要是偶数 |

## 11 · 复杂度分析

设棋盘有 n 列，初始问号数为 q。穷举每个问号保留、填红或填白，逐个检查棋盘需 O(n · 3^q) 时间，递归深度为 O(q)。

两种解法都只扫描一次，每列做常数次运算，时间复杂度为 `O(n)`，额外空间复杂度为 `O(1)`。逐行计数便于跟踪每个格子的变化，推荐写法只需维护三个计数器。

## 12 · 解法与取舍

`solutionByCounts` 先统计原有的问号，再扣除最终能保留的问号。它便于逐行核对第 03 节的手算。`solution` 则直接累计必填次数，再加空列的涂色代价，适合当场推导。选择红减白或白减红都可以，但推断缺少的颜色时要与符号约定一致。

逐行计数法可以省去最后的跨行检查。若补完单问号后，上行有 a 白、b 红，下行就有 b 白、a 红。只要空列足够，两行分别补足缺少的颜色后，四个计数都等于 `max(a, b)`。

## 13 · 面试追问

**如果所有问号都必须填色，答案会怎样变化？** 仍要排除固定同色列并满足 `free >= need`。这时剩余的 `free - need` 必须是偶数，才能两两配成一个上红下白、一个上白下红。若可行，操作次数等于原始问号总数。

**如果还要输出一个最优棋盘呢？** 第一遍填入每个单问号列的唯一合法颜色。第二遍从左到右取所需的空列，第一行缺红就涂成上红下白，缺白则相反。仍为 O(n) 时间，构造两行结果需要 O(n) 输出空间。

## 14 · 英文回答

**Q1. Why is it enough to track the first row?** 为什么只统计第一行？

> Once every column is balanced, a red cell in the top row always has a white cell below it, and vice versa. So the two row differences cancel each other out. If the top row is balanced, the bottom row is too.

每个有颜色的列对上下两行的差值贡献相反，空列对两行都没有影响。

**Q2. How do you know your answer is minimal?** 如何说明操作次数最少？

> A column with one empty cell forces one move. After those moves, each fully empty column can reduce the imbalance by at most one, at a cost of two moves. I can reach that lower bound by adding the missing color to the top row and the opposite color below it.

先说明哪些操作无法避免，再说明如何达到这个下界。

**Q3. What if every empty cell had to be painted?** 如果所有问号都必须填满，会发生什么？

> After the forced moves, I still need enough empty columns to balance the rows. Any columns left over must come in pairs. I can paint one red on top and the other white on top. If that works, the cost is the total number of empty cells in the original board.

例子可以用上下两行都是 `???` 的棋盘。允许保留空格时答案为 0，必须全部填满时每行有三个有色格，红白数量不可能相等。

## 15 · 关联练习

逐列完成必填格，再算第一行还差几格。允许保留成对的问号。

[678 有效的括号字符串](<LT_0678_贪心_有效的括号字符串.md>) · [1963 使字符串平衡的最小交换次数](<LT_1963_贪心_使字符串平衡的最小交换次数.md>)
