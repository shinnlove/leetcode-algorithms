package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;
import java.util.Arrays;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 975 · 奇偶跳 / Odd Even Jump · Hard
 * 配套笔记  ../LT_0975_高级查询数据结构_奇偶跳.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,13,12,14,15]] → 2
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1141
 * https://leetcode.cn/problems/odd-even-jump/
 * 有序集合 + 记忆化搜索、有序集合 + 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
 */
public class LT0975OddEvenJump {
    public int oddEvenJumps(int[] arr) {
        return new Method1.Solution().oddEvenJumps(arr);
    }

    public int oddEvenJumpsV2(int[] arr) {
        return new Method2.Solution().oddEvenJumps(arr);
    }

    /**
     * 解法 1 · 有序集合 + 记忆化搜索
     * 以 dfs(i, 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 奇数跳去右侧不小于当前值的最小者，偶数跳去不大于当前值的最大者，问有多少起点能到终点。从每个位置模拟跳跃会重复经过同一状态。从右往左用有序集合记下已出现的值与下标，即可 $O(log n)$ 求出下一步 $g[i][0/1]$。能否到达只取决于 $(i,\text{奇偶})$，记忆化搜索即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private Integer[][] f;
            private int[][] g;

            public int oddEvenJumps(int[] arr) {
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                n = arr.length;
                f = new Integer[n][2];
                g = new int[n][2];
                for (int i = n - 1; i >= 0; --i) {
                    var hi = tm.ceilingEntry(arr[i]);
                    g[i][1] = hi == null ? -1 : hi.getValue();
                    var lo = tm.floorEntry(arr[i]);
                    g[i][0] = lo == null ? -1 : lo.getValue();
                    // 样例 1 中，观察本行执行后 tm 的变化（节选）  {15:4} → {14:3,15:4} → {12:2,14:3,15:4} → {12:2,13:1,14:3,15:4}。
                    tm.put(arr[i], i);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    ans += dfs(i, 1);
                }
                return ans;
            }

            private int dfs(int i, int k) {
                if (i == n - 1) {
                    return 1;
                }
                if (g[i][k] == -1) {
                    return 0;
                }
                if (f[i][k] != null) {
                    return f[i][k];
                }
                return f[i][k] = dfs(g[i][k], k ^ 1);
            }
        }
    }

    /**
     * 解法 2 · 有序集合 + 动态规划
     * 奇数跳去右侧不小于当前值的最小者，偶数跳去不大于当前值的最大者，问有多少起点能到终点。 $n$ 可以到 $2 × 10^4$。全部元素相等时，每一步都落到紧邻的下一个下标，调用链长度就是 $n$，会超出默认递归上限。 从右往左扫描时，有序集合里只有更靠右的下标，所以下一步 $g[i][0/1]$ 要么是更大的下标，要么是 $-1$。 能否到达只取决于 $(i,\text{奇偶})$，并且只依赖更靠右的位置。令 $f[i][k]$ 表示从 $i$ 出发、下一次按奇偶 $k$ 跳能否到终点。 $f[n-1]$ 的两格都为真， $i$ 从 $n-2$ 递减到 $0$，有后继就把 $f[i][k]$ 设成后继上相反奇偶的结果。起点统计 $f[i][1]$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int oddEvenJumps(int[] arr) {
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                int n = arr.length;
                int[][] g = new int[n][2];
                for (int i = n - 1; i >= 0; --i) {
                    var hi = tm.ceilingEntry(arr[i]);
                    g[i][1] = hi == null ? -1 : hi.getValue();
                    var lo = tm.floorEntry(arr[i]);
                    g[i][0] = lo == null ? -1 : lo.getValue();
                    // 样例 1 中，观察本行执行后 tm 的变化（节选）  {15:4} → {14:3,15:4} → {12:2,14:3,15:4} → {12:2,13:1,14:3,15:4}。
                    tm.put(arr[i], i);
                }
                boolean[][] f = new boolean[n][2];
                f[n - 1][0] = f[n - 1][1] = true;
                for (int i = n - 2; i >= 0; --i) {
                    for (int k = 0; k < 2; ++k) {
                        int j = g[i][k];
                        if (j != -1) {
                            f[i][k] = f[j][k ^ 1];
                        }
                    }
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (f[i][1]) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 省去二维状态表、数位或集合异或、有序索引的实现
     * 与首解相比，省去二维状态表、数位或集合异或、有序索引。 完整实现位于本题的 Java 文件。返回处 `return -1` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0975_odd_even_jump/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int[] valToPos;

            public int oddEvenJumps(int[] arr) {
                int size = arr.length;
                boolean[] odd = new boolean[size];
                boolean[] even = new boolean[size];
                valToPos = new int[100001];
                Arrays.fill(valToPos, -1);
                valToPos[arr[size - 1]] = size - 1;
                odd[size - 1] = even[size - 1] = true;
                int count = 1;
                for (int i = size - 2; i >= 0; i--) {
                    // 样例 1 中，观察本行执行后 curVal 的变化（节选）  14 → 12 → 13 → 10。
                    int curVal = arr[i];
                    int maxS = findMaxS(curVal);
                    int minL = findMinL(curVal);
                    if (minL != -1 && even[minL]) {
                        // System.out.println("find minL is true at: "+minL+" start from "+i);
                        odd[i] = even[minL];
                        count++;
                    }
                    if (maxS != -1) {
                        even[i] = odd[maxS];
                    }
                    valToPos[arr[i]] = i;
                }
                return count;
            }

            private int findMaxS(int val) {
                for (int i = val; i >= 0; i--) {
                    if (valToPos[i] != -1) {
                        return valToPos[i];
                    }
                }
                return -1;
            }

            private int findMinL(int val) {
                for (int i = val; i < 100001; i++) {
                    if (valToPos[i] != -1) {
                        return valToPos[i];
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(975, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":975,\"name\":\"oddEvenJumps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,13,12,14,15]],\"expected\":2},{\"inputs\":[[2,3,1,1,4]],\"expected\":3},{\"inputs\":[[5,1,3,4,2]],\"expected\":3}]}";
}
