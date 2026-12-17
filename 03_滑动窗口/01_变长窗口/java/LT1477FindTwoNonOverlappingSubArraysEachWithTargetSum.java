package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1477 · 找两个和为目标值且不重叠的子数组 / Find Two Non-overlapping Sub-arrays Each With Target Sum · Medium
 * 配套笔记  ../LT_1477_滑动窗口_找两个和为目标值且不重叠的子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,2,4,3],3] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #777
 * https://leetcode.cn/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/
 * 哈希表 + 前缀和 + 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1477.Find%20Two%20Non-overlapping%20Sub-arrays%20Each%20With%20Target%20Sum/README.md
 */
public class LT1477FindTwoNonOverlappingSubArraysEachWithTargetSum {
    public int minSumOfLengths(int[] arr, int target) {
        return new Method1.Solution().minSumOfLengths(arr, target);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和 + 动态规划
     * 最直接的做法是枚举所有和为 $target$ 的子数组，再两两检查是否重叠并取长度和的最小值。 $n ≤ 10^5$，子数组数量达到平方级，无法通过。 选定右段之后，左段必须完全落在它左侧的前缀里，而且我们只关心那段前缀中最短的合法子数组。这要求我们在扫描过程中随时能回答「前缀里的最短合法段」。 数组元素均为正整数，前缀和严格递增，每个前缀和只对应一个位置。因此用哈希表记下前缀和出现的下标后，就能在常数时间定位以当前位置结尾、和为 $target$ 的区间 $[j+1,i]$。 于是从左到右维护 $f[i]$：前 $i$ 个元素中和为 $target$ 的最短子数组长度。每当找到 $[j+1,i]$，就用 $f[j]$ 与当前长度相加更新答案，再令 $f[i]=min(f[i-1], i-j)$。左段始终取自当前段之前，两段自然不重叠。 我们用哈希表 $d$ 记录每个前缀和出现的位置，初始时 $d[0]=0$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1477.Find%20Two%20Non-overlapping%20Sub-arrays%20Each%20With%20Target%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSumOfLengths(int[] arr, int target) {
                // 最直接的做法是枚举所有和为 target 的子数组，再两两检查是否重叠并取长度和的最小值。 n \le 10^5，子数组数量达到平方级，无法通过。 选定右段之后，左段必须完全落在它左侧的前缀里，而且我们只关心那段前缀中最短的合法子数组。这要求我们在扫描过程中随时能回答「前缀里的最短合法段」。 数组元素均为正整数，前缀和严格递增，每个前缀和只对应一个位置。因此用哈希表记下前缀和出现的下标后，就能在常数时间定位以当前位置结尾、和为 target 的区间 [j+1,i]。 于是从左到右维护 f[i]：前 i 个元素中和为 target 的最短子数组长度。
                Map<Integer, Integer> d = new HashMap<>();
                d.put(0, 0);
                int n = arr.length;
                int[] f = new int[n + 1];
                final int inf = 1 << 30;
                f[0] = inf;
                int s = 0, ans = inf;
                for (int i = 1; i <= n; ++i) {
                    int v = arr[i - 1];
                    // 1. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += v;
                    f[i] = f[i - 1];
                    if (d.containsKey(s - target)) {
                        int j = d.get(s - target);
                        // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i] = Math.min(f[i], i - j);
                        ans = Math.min(ans, f[j] + i - j);
                    }
                    // 3. 样例 1 中，观察本行执行后 d 的变化（节选）  {0:0,3:1} → {0:0,3:1,5:2} → {0:0,3:1,5:2,7:3}。
                    d.put(s, i);
                }
                return ans > n ? -1 : ans;
            }
        }
    }


    /**
     * 解法 2 · 前后缀分解
     * 枚举第一个子数组的右端点 $r$，用 滑动窗口 求出哪些 $r$ 可以让子数组和恰好等于 $target$。然后我们需要知道： - 当第二个子数组的左端点 $≥ r+1$ 时，第二个子数组的最短长度 $sufMin[r+1]$。 这个问题同样可以用滑动窗口解决（预处理）。枚举第二个子数组的左端点 $\ell$，从右到左滑窗，把发现的和为 $target$ 的子数组的最短长度记录到 $minLen$ 中。对于每个 $\ell$，记录此时的 $sufMin[\ell] = minLen$。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/28/c/1477.md
     */
    public static class Method2 {
        public static class Solution {
            public int minSumOfLengths(int[] arr, int target) {
                int n = arr.length;
                // sufMin[i] 表示左端点 >= i 的和为 target 的最短子数组长度
                // 不存在子数组时，长度设为 n+1
                int[] sufMin = new int[n];
                int minLen = n + 1;
                int sum = 0;
                int r = n - 1;
                for (int l = n - 1; l > 0; l--) {
                    // 1. 本轮对 sum 的贡献是 arr[l]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += arr[l];
                    while (sum > target) {
                        // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  4 → 0 → 2。
                        sum -= arr[r];
                        r--;
                    }
                    if (sum == target) {
                        // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                        minLen = Math.min(minLen, r - l + 1); // 维护遍历过的和为 target 的子数组的最短长度
                    }
                    sufMin[l] = minLen; // 保存此时此刻的 minLen
                }

                int ans = n + 1;
                sum = 0;
                int l = 0;
                for (r = 0; r < n - 1; r++) {
                    // 4. 本轮对 sum 的贡献是 arr[r]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += arr[r];
                    while (sum > target) {
                        sum -= arr[l];
                        l++;
                    }
                    if (sum == target) {
                        ans = Math.min(ans, r - l + 1 + sufMin[r + 1]);
                    }
                }

                return ans > n ? -1 : ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1477, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1477,\"name\":\"minSumOfLengths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,2,4,3],3],\"expected\":2},{\"inputs\":[[7,3,4,7],7],\"expected\":2},{\"inputs\":[[4,3,2,6,2,3,4],6],\"expected\":-1}]}";
}
